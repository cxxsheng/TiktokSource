package com.byted.cast.sdk.render.video;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.sdk.IRTCEngineEventListener;
import com.byted.cast.sdk.RTCSetting;
import com.byted.cast.sdk.utils.Utils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class VideoPlayer implements VideoJitterBufferCallback {
    public boolean bInited;
    public ContextManager.CastContext mCastContext;
    public RTCSetting.VCODEC_ID mCodecId;
    public long mFrameIndexIn;
    public FrameMap mFrameMap;
    public golomb mGolomb;
    public int mHeight;
    public IRTCEngineEventListener mListener;
    public CastLogger mLogger;
    public MediaCodec mMediaCodec;
    public String mUserId;
    public IVideoFrameListener mVideoFrameListener;
    public boolean mWaitNextIDR;
    public int mWidth;

    public boolean isInit() {
        return this.bInited;
    }

    public void startPlay() {
        this.mLogger.i("VideoPlayer", "startPlay...");
    }

    public void stopPlay() {
        this.mLogger.i("VideoPlayer", "stopPlay...");
        VideoJitterBuffer.getInstance().stop();
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec != null) {
            mediaCodec.release();
            this.mMediaCodec = null;
        }
        this.bInited = false;
    }

    public void setVideoFrameListener(IVideoFrameListener iVideoFrameListener) {
        this.mVideoFrameListener = iVideoFrameListener;
    }

    @Override // com.byted.cast.sdk.render.video.VideoJitterBufferCallback
    public void onOutputFrame(long j) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOutputFrame, pts:");
        sb.append(j);
        castLogger.i("VideoPlayer", StringBuilderCache.release(sb));
        if (this.mVideoFrameListener != null) {
            long jFindOnly = this.mFrameMap.findOnly(j);
            if (jFindOnly < 0) {
                CastLogger castLogger2 = this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onOutputFrame, Ignore output buffer because unknown frameIndex. pts=");
                sb2.append(j);
                castLogger2.e("VideoPlayer", StringBuilderCache.release(sb2));
                return;
            }
            this.mVideoFrameListener.onDecoded(this.mUserId, jFindOnly);
        }
    }

    @Override // com.byted.cast.sdk.render.video.VideoJitterBufferCallback
    public void onRenderFrame(long j) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFrame, pts:");
        sb.append(j);
        castLogger.i("VideoPlayer", StringBuilderCache.release(sb));
        if (this.mVideoFrameListener != null) {
            long jFind = this.mFrameMap.find(j);
            if (jFind < 0) {
                CastLogger castLogger2 = this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onRenderFrame, Ignore output buffer because unknown frameIndex. pts=");
                sb2.append(j);
                castLogger2.e("VideoPlayer", StringBuilderCache.release(sb2));
                return;
            }
            this.mVideoFrameListener.onRendered(this.mUserId, jFind);
        }
    }

    private void pushInputBuffer(long j, long j2) {
        IVideoFrameListener iVideoFrameListener = this.mVideoFrameListener;
        if (iVideoFrameListener != null && j > 0) {
            iVideoFrameListener.onDecodeIn(this.mUserId, j2);
            this.mFrameMap.put(j, j2);
        }
    }

    @Override // com.byted.cast.sdk.render.video.VideoJitterBufferCallback
    public void onVideoSize(int i, int i2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoSize, w=");
        sb.append(i);
        sb.append(" h=");
        sb.append(i2);
        castLogger.i("VideoPlayer", StringBuilderCache.release(sb));
    }

    public void queueBuffer(byte[] bArr, long j) {
        SPS spsParse = this.mGolomb.Parse(bArr, this.mCodecId);
        if (spsParse.bVaild) {
            int i = this.mWidth;
            int i2 = spsParse.width;
            if (i != i2 || this.mHeight != spsParse.height) {
                this.mWidth = i2;
                int i3 = spsParse.height;
                this.mHeight = i3;
                this.mListener.OnVideoSizeChanged(this.mUserId, i2, i3, 0);
            }
        }
        if (this.mMediaCodec == null) {
            this.mLogger.e("VideoPlayer", "dequeueInputBuffer, but mMediaCodec is null");
            return;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoJitterBuffer queueBuffer...dataLen=");
        sb.append(bArr.length);
        sb.append(" pts=");
        sb.append(j);
        sb.append(" sps.bVaild=");
        sb.append(spsParse.bVaild);
        castLogger.v("VideoPlayer", StringBuilderCache.release(sb));
        long j2 = j * 1000;
        VideoJitterBuffer.getInstance().append(bArr, j2, spsParse.bVaild);
        if (this.mVideoFrameListener != null) {
            NAL nal = new NAL(bArr, bArr.length, this.mCodecId);
            NAL.detectNALType(nal);
            int i4 = nal.type;
            if (i4 == 7) {
                this.mWaitNextIDR = false;
                CastLogger castLogger2 = this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Feed codec config. Size=");
                sb2.append(nal.length);
                sb2.append(", last FrameIndex=");
                sb2.append(this.mFrameIndexIn);
                castLogger2.i("VideoPlayer", StringBuilderCache.release(sb2));
                pushInputBuffer(0L, this.mFrameIndexIn);
                return;
            }
            if (i4 == 6) {
                CastLogger castLogger3 = this.mLogger;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Feed SEI data. Size=");
                sb3.append(nal.length);
                sb3.append(", last FrameIndex=");
                sb3.append(this.mFrameIndexIn);
                castLogger3.i("VideoPlayer", StringBuilderCache.release(sb3));
                pushInputBuffer(0L, this.mFrameIndexIn);
                return;
            }
            if (i4 == 5) {
                this.mFrameIndexIn++;
                CastLogger castLogger4 = this.mLogger;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Feed IDR-Frame. Size=");
                sb4.append(nal.length);
                sb4.append(", PresentationTimeUs=");
                sb4.append(j2);
                sb4.append(", frameIndex=");
                sb4.append(this.mFrameIndexIn);
                castLogger4.i("VideoPlayer", StringBuilderCache.release(sb4));
                pushInputBuffer(j2, this.mFrameIndexIn);
                return;
            }
            if (this.mWaitNextIDR) {
                CastLogger castLogger5 = this.mLogger;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Ignoring P-Frame, last frameIndex=");
                sb5.append(this.mFrameIndexIn);
                castLogger5.i("VideoPlayer", StringBuilderCache.release(sb5));
                return;
            }
            this.mFrameIndexIn++;
            CastLogger castLogger6 = this.mLogger;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Feed P-Frame. Size=");
            sb6.append(nal.length);
            sb6.append(", PresentationTimeUs=");
            sb6.append(j2);
            sb6.append(", frameIndex=");
            sb6.append(this.mFrameIndexIn);
            castLogger6.i("VideoPlayer", StringBuilderCache.release(sb6));
            pushInputBuffer(j2, this.mFrameIndexIn);
        }
    }

    public VideoPlayer(String str, ContextManager.CastContext castContext, IRTCEngineEventListener iRTCEngineEventListener) {
        this.mCastContext = castContext;
        CastLogger logger = ContextManager.getLogger(castContext);
        this.mLogger = logger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPlayer ctor:");
        sb.append(str);
        logger.i("VideoPlayer", StringBuilderCache.release(sb));
        this.mUserId = str;
        this.mListener = iRTCEngineEventListener;
        this.mFrameMap = new FrameMap();
        this.mGolomb = new golomb(this.mCastContext);
    }

    public void init(Surface surface, RTCSetting.VCODEC_ID vcodec_id, byte[] bArr) {
        String str;
        this.mLogger.i("VideoPlayer", "init...");
        SPS spsParse = this.mGolomb.Parse(bArr, vcodec_id);
        if (spsParse.bVaild) {
            int i = this.mWidth;
            int i2 = spsParse.width;
            if (i != i2 || this.mHeight != spsParse.height) {
                this.mWidth = i2;
                int i3 = spsParse.height;
                this.mHeight = i3;
                this.mListener.OnVideoSizeChanged(this.mUserId, i2, i3, 0);
            }
        }
        this.mCodecId = vcodec_id;
        if (vcodec_id == RTCSetting.VCODEC_ID.H264) {
            str = "video/avc";
        } else {
            str = "video/hevc";
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init  width=");
        sb.append(this.mWidth);
        sb.append(" height=");
        sb.append(this.mHeight);
        sb.append(" codec is ");
        sb.append(str);
        castLogger.i("VideoPlayer", StringBuilderCache.release(sb));
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, this.mWidth, this.mHeight);
        if (Utils.getProperty("ro.product.name", "", this.mCastContext).equalsIgnoreCase("darwin")) {
            mediaFormatCreateVideoFormat.setFloat("operating-rate", 480.0f);
            mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-dec-picture-order.enable", 1);
            mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-dec-low-latency.enable", 1);
            this.mLogger.i("VideoPlayer", "mMediaCodec.configure, enable darwin lowlatency");
        }
        try {
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(str);
            this.mMediaCodec = mediaCodecCreateDecoderByType;
            mediaCodecCreateDecoderByType.configure(mediaFormatCreateVideoFormat, surface, (MediaCrypto) null, 0);
            this.mMediaCodec.start();
            VideoJitterBuffer videoJitterBuffer = VideoJitterBuffer.getInstance();
            videoJitterBuffer.setMediaCodec(this.mMediaCodec, new MediaCodec.BufferInfo());
            videoJitterBuffer.setJitterCallback(this);
            VideoJitterBuffer.getInstance().start();
            this.bInited = true;
            CastLogger castLogger2 = this.mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init bInited:");
            sb2.append(this.bInited);
            castLogger2.i("VideoPlayer", StringBuilderCache.release(sb2));
        } catch (Exception e) {
            e.printStackTrace();
            this.mMediaCodec = null;
            CastLogger castLogger3 = this.mLogger;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mMediaCodec.configure error");
            sb3.append(e.toString());
            castLogger3.e("VideoPlayer", StringBuilderCache.release(sb3));
        }
    }
}
