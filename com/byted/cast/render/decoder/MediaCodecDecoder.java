package com.byted.cast.render.decoder;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.byted.cast.mediacommon.MediaMonitor;
import com.byted.cast.mediacommon.render.MediaRenderState;
import com.byted.cast.mediacommon.render.parameters.CodecId;
import com.byted.cast.mediacommon.render.parameters.MediaRenderErrorCode;
import com.byted.cast.render.jitterbuffer.VideoJitterBuffer;
import com.byted.cast.render.utils.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class MediaCodecDecoder implements IMediaDecoder {
    public static int instanceNum;
    public String TAG;
    public int mAudioProfile;
    public final CodecId mCodecId;
    public DecodeThread mDecodeThread;
    public String mDecoderName;
    public int mIsADTS;
    public boolean mIsInit;
    public boolean mIsNeedCodec;
    public boolean mIsVideo;
    public IMediaDecoderListener mListener;
    public MediaCodec mMediaCodec;
    public String mMime;
    public RenderThread mRenderThread;
    public Surface mSurface;
    public final String mUserId;
    public VideoJitterBuffer mVideoJitterBuffer;
    public int mWidth = 1920;
    public int mHeight = 1080;
    public int mFps = 30;
    public int mChannels = 2;
    public int mSampleRate = 48000;
    public int mSamplePerFrame = 1024;
    public final Object mRenderLock = new Object();
    public final Object mDecodeLock = new Object();
    public MediaRenderState mState = MediaRenderState.STATE_UNINITIALIZED;
    public final ConcurrentSkipListMap<Long, byte[]> mPacketList = new ConcurrentSkipListMap<>();
    public SortedSet<Long> mPtsSet = new ConcurrentSkipListSet();
    public boolean mIsSendIdr = false;
    public volatile int mFrameInOutGap = 0;

    @Override // com.byted.cast.render.decoder.IMediaDecoder
    public MediaRenderState getState() {
        return this.mState;
    }

    @Override // com.byted.cast.render.decoder.IMediaDecoder
    public boolean stop() {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop, mime: ");
        sb.append(this.mMime);
        Logger.i(str, StringBuilderCache.release(sb));
        if (!this.mIsNeedCodec || this.mState != MediaRenderState.STATE_EXECUTING) {
            return true;
        }
        try {
            DecodeThread decodeThread = this.mDecodeThread;
            if (decodeThread != null) {
                decodeThread.stopThread();
                synchronized (this.mDecodeLock) {
                    this.mDecodeLock.notify();
                }
                ThreadMethodProxy.join(this.mDecodeThread, 500L);
                this.mDecodeThread = null;
            }
            RenderThread renderThread = this.mRenderThread;
            if (renderThread != null) {
                renderThread.stopThread();
                synchronized (this.mRenderLock) {
                    this.mRenderLock.notify();
                }
                ThreadMethodProxy.join(this.mRenderThread, 500L);
                this.mRenderThread = null;
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.mIsSendIdr = false;
        synchronized (this.mDecodeLock) {
            this.mPacketList.clear();
            this.mPtsSet.clear();
        }
        return deInit();
    }

    public class DecodeThread extends TransmitThread {
        public CallbackRunnable _d_p;
        public int errorNumbers;
        public volatile boolean isRunning;
        public int waitTimes;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_byted_cast_render_decoder_MediaCodecDecoder$DecodeThread_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void stopThread() {
            this.isRunning = false;
        }

        public void com_byted_cast_render_decoder_MediaCodecDecoder$DecodeThread_fork_by_async_run() {
            Logger.i(MediaCodecDecoder.this.TAG, "DecodeThread start");
            while (this.isRunning) {
                try {
                    if (MediaCodecDecoder.this.mPacketList.isEmpty()) {
                        synchronized (MediaCodecDecoder.this.mDecodeLock) {
                            MediaCodecDecoder.this.mDecodeLock.wait(500L);
                            int i = this.waitTimes + 1;
                            this.waitTimes = i;
                            if (i > 10) {
                                Logger.w(MediaCodecDecoder.this.TAG, "long time (5 seconds) no input data");
                                this.waitTimes = 0;
                            }
                        }
                    } else {
                        MediaCodecDecoder mediaCodecDecoder = MediaCodecDecoder.this;
                        if (mediaCodecDecoder.mIsInit && mediaCodecDecoder.mMediaCodec != null) {
                            this.waitTimes = 0;
                            mediaCodecDecoder.mFrameInOutGap++;
                            int iDequeueInputBuffer = MediaCodecDecoder.this.mMediaCodec.dequeueInputBuffer(100000L);
                            if (iDequeueInputBuffer >= 0) {
                                ByteBuffer inputBuffer = MediaCodecDecoder.this.mMediaCodec.getInputBuffer(iDequeueInputBuffer);
                                if (inputBuffer != null) {
                                    synchronized (MediaCodecDecoder.this.mDecodeLock) {
                                        Map.Entry<Long, byte[]> entryPollFirstEntry = MediaCodecDecoder.this.mPacketList.pollFirstEntry();
                                        if (entryPollFirstEntry != null) {
                                            long jLongValue = entryPollFirstEntry.getKey().longValue();
                                            byte[] value = entryPollFirstEntry.getValue();
                                            inputBuffer.put(value, 0, value.length);
                                            MediaCodecDecoder.this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, value.length, jLongValue, 0);
                                        }
                                    }
                                    this.errorNumbers = 0;
                                } else {
                                    continue;
                                }
                            } else {
                                int i2 = this.errorNumbers + 1;
                                this.errorNumbers = i2;
                                if (i2 > 100) {
                                    Logger.w(MediaCodecDecoder.this.TAG, "dequeueInputBuffer failure 100 times");
                                    this.errorNumbers = 0;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    MediaCodecDecoder.this.mListener.OnError(MediaRenderErrorCode.MEDIARENDER_DECODE_ERROR, "DecodeThread Exception");
                }
            }
            Logger.i(MediaCodecDecoder.this.TAG, "DecoderThread stop");
        }

        public DecodeThread() {
            this.isRunning = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d A[Catch: Exception -> 0x003d, all -> 0x0065, TRY_LEAVE, TryCatch #1 {Exception -> 0x003d, blocks: (B:11:0x0019, B:13:0x001d), top: B:38:0x0019, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0024 A[Catch: all -> 0x0082, DONT_GENERATE, TryCatch #0 {, blocks: (B:4:0x0002, B:5:0x0004, B:7:0x0008, B:14:0x0020, B:16:0x0024, B:17:0x0027, B:22:0x0048, B:24:0x004c, B:25:0x004f, B:29:0x0066, B:31:0x006a, B:32:0x006d, B:33:0x0081, B:9:0x000d, B:11:0x0019, B:13:0x001d, B:21:0x003e), top: B:37:0x0002, inners: #1, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized boolean deInit() {
        /*
            r6 = this;
            monitor-enter(r6)
            r5 = 0
            r6.mFrameInOutGap = r5     // Catch: java.lang.Throwable -> L82
            android.media.MediaCodec r0 = r6.mMediaCodec     // Catch: java.lang.Exception -> Lc java.lang.Throwable -> L82
            if (r0 == 0) goto L17
            r0.flush()     // Catch: java.lang.Exception -> Lc java.lang.Throwable -> L82
            goto L17
        Lc:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L82
            java.lang.String r1 = r6.TAG     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = "deInit, flush Error"
            com.byted.cast.render.utils.Logger.e(r1, r0)     // Catch: java.lang.Throwable -> L82
        L17:
            r4 = 0
            r3 = 1
            android.media.MediaCodec r0 = r6.mMediaCodec     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L65
            if (r0 == 0) goto L20
            r0.stop()     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L65
        L20:
            android.media.MediaCodec r0 = r6.mMediaCodec     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L27
            r0.release()     // Catch: java.lang.Throwable -> L82
        L27:
            r6.mMediaCodec = r4     // Catch: java.lang.Throwable -> L82
            r6.mIsInit = r5     // Catch: java.lang.Throwable -> L82
            com.byted.cast.mediacommon.render.MediaRenderState r0 = com.byted.cast.mediacommon.render.MediaRenderState.STATE_UNINITIALIZED     // Catch: java.lang.Throwable -> L82
            r6.mState = r0     // Catch: java.lang.Throwable -> L82
            int r0 = com.byted.cast.render.decoder.MediaCodecDecoder.instanceNum     // Catch: java.lang.Throwable -> L82
            int r0 = r0 - r3
            com.byted.cast.render.decoder.MediaCodecDecoder.instanceNum = r0     // Catch: java.lang.Throwable -> L82
            java.lang.String r1 = r6.TAG     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = "deInit: success"
            com.byted.cast.render.utils.Logger.i(r1, r0)     // Catch: java.lang.Throwable -> L82
            monitor-exit(r6)
            return r3
        L3d:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L65
            java.lang.String r1 = r6.TAG     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = "deInit, stop Error"
            com.byted.cast.render.utils.Logger.e(r1, r0)     // Catch: java.lang.Throwable -> L65
            android.media.MediaCodec r0 = r6.mMediaCodec     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L4f
            r0.release()     // Catch: java.lang.Throwable -> L82
        L4f:
            r6.mMediaCodec = r4     // Catch: java.lang.Throwable -> L82
            r6.mIsInit = r5     // Catch: java.lang.Throwable -> L82
            com.byted.cast.mediacommon.render.MediaRenderState r0 = com.byted.cast.mediacommon.render.MediaRenderState.STATE_UNINITIALIZED     // Catch: java.lang.Throwable -> L82
            r6.mState = r0     // Catch: java.lang.Throwable -> L82
            int r0 = com.byted.cast.render.decoder.MediaCodecDecoder.instanceNum     // Catch: java.lang.Throwable -> L82
            int r0 = r0 - r3
            com.byted.cast.render.decoder.MediaCodecDecoder.instanceNum = r0     // Catch: java.lang.Throwable -> L82
            java.lang.String r1 = r6.TAG     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = "deInit: success"
            com.byted.cast.render.utils.Logger.i(r1, r0)     // Catch: java.lang.Throwable -> L82
            monitor-exit(r6)
            return r5
        L65:
            r2 = move-exception
            android.media.MediaCodec r0 = r6.mMediaCodec     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L6d
            r0.release()     // Catch: java.lang.Throwable -> L82
        L6d:
            r6.mMediaCodec = r4     // Catch: java.lang.Throwable -> L82
            r6.mIsInit = r5     // Catch: java.lang.Throwable -> L82
            com.byted.cast.mediacommon.render.MediaRenderState r0 = com.byted.cast.mediacommon.render.MediaRenderState.STATE_UNINITIALIZED     // Catch: java.lang.Throwable -> L82
            r6.mState = r0     // Catch: java.lang.Throwable -> L82
            int r0 = com.byted.cast.render.decoder.MediaCodecDecoder.instanceNum     // Catch: java.lang.Throwable -> L82
            int r0 = r0 - r3
            com.byted.cast.render.decoder.MediaCodecDecoder.instanceNum = r0     // Catch: java.lang.Throwable -> L82
            java.lang.String r1 = r6.TAG     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = "deInit: success"
            com.byted.cast.render.utils.Logger.i(r1, r0)     // Catch: java.lang.Throwable -> L82
            throw r2     // Catch: java.lang.Throwable -> L82
        L82:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.render.decoder.MediaCodecDecoder.deInit():boolean");
    }

    private void switchSoftVideoDecoder() {
        Logger.i(this.TAG, "switchSoftDecoder");
        synchronized (this.mDecodeLock) {
            this.mPacketList.clear();
            this.mPtsSet.clear();
        }
        try {
            stop();
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchSoftDecoder, mime: ");
            sb.append(this.mMime);
            Logger.i(str, StringBuilderCache.release(sb));
            if (this.mRenderThread == null) {
                RenderThread renderThread = new RenderThread();
                this.mRenderThread = renderThread;
                ThreadMethodProxy.setPriority(renderThread, 10);
                ThreadMethodProxy.start(this.mRenderThread);
            }
            if (this.mDecodeThread == null) {
                DecodeThread decodeThread = new DecodeThread();
                this.mDecodeThread = decodeThread;
                ThreadMethodProxy.start(decodeThread);
            }
            this.mState = MediaRenderState.STATE_EXECUTING;
            if (initDecoder(true)) {
                String str2 = this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("switchSoftDecoder, init success, resolution: ");
                sb2.append(this.mWidth);
                sb2.append("x");
                sb2.append(this.mHeight);
                Logger.i(str2, StringBuilderCache.release(sb2));
                this.mIsInit = true;
                return;
            }
            String str3 = this.TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("switchSoftDecoder, init failure, resolution: ");
            sb3.append(this.mWidth);
            sb3.append("x");
            sb3.append(this.mHeight);
            Logger.e(str3, StringBuilderCache.release(sb3));
            this.mIsInit = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.byted.cast.render.decoder.IMediaDecoder
    public boolean start() {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start mime: ");
        sb.append(this.mMime);
        Logger.i(str, StringBuilderCache.release(sb));
        if (!this.mIsNeedCodec) {
            return true;
        }
        MediaRenderState mediaRenderState = this.mState;
        MediaRenderState mediaRenderState2 = MediaRenderState.STATE_EXECUTING;
        if (mediaRenderState == mediaRenderState2) {
            Logger.e(this.TAG, "start failed, reason: isStarted");
            return true;
        }
        if (this.mRenderThread == null) {
            RenderThread renderThread = new RenderThread();
            this.mRenderThread = renderThread;
            ThreadMethodProxy.setPriority(renderThread, 10);
            ThreadMethodProxy.start(this.mRenderThread);
        }
        if (this.mDecodeThread == null) {
            DecodeThread decodeThread = new DecodeThread();
            this.mDecodeThread = decodeThread;
            ThreadMethodProxy.start(decodeThread);
        }
        this.mState = mediaRenderState2;
        if (!this.mIsInit) {
            if (this.mIsVideo) {
                if (initDecoder(false)) {
                    String str2 = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("hw video decoder init success, resolution: ");
                    sb2.append(this.mWidth);
                    sb2.append("x");
                    sb2.append(this.mHeight);
                    Logger.d(str2, StringBuilderCache.release(sb2));
                } else {
                    String str3 = this.TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("hw video decoder init failure, resolution: ");
                    sb3.append(this.mWidth);
                    sb3.append("x");
                    sb3.append(this.mHeight);
                    Logger.e(str3, StringBuilderCache.release(sb3));
                    if (initDecoder(true)) {
                        String str4 = this.TAG;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("sw video decoder init success, resolution: ");
                        sb4.append(this.mWidth);
                        sb4.append("x");
                        sb4.append(this.mHeight);
                        Logger.d(str4, StringBuilderCache.release(sb4));
                        return true;
                    }
                    String str5 = this.TAG;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("sw video decoder init failure, resolution: ");
                    sb5.append(this.mWidth);
                    sb5.append("x");
                    sb5.append(this.mHeight);
                    Logger.e(str5, StringBuilderCache.release(sb5));
                    this.mListener.OnError(MediaRenderErrorCode.MEDIARENDER_INIT_ERROR, "init failed");
                    return false;
                }
            } else {
                if (initDecoder(false)) {
                    Logger.i(this.TAG, "hw audio decoder init success");
                    return true;
                }
                Logger.i(this.TAG, "hw audio decoder init failure");
                return false;
            }
        }
        return true;
    }

    public class RenderThread extends TransmitThread {
        public CallbackRunnable _d_p;
        public volatile boolean isRunning;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_byted_cast_render_decoder_MediaCodecDecoder$RenderThread_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void stopThread() {
            this.isRunning = false;
        }

        public void com_byted_cast_render_decoder_MediaCodecDecoder$RenderThread_fork_by_async_run() {
            long jDoRender;
            int i;
            int i2;
            int integer;
            Logger.i(MediaCodecDecoder.this.TAG, "RenderThread start");
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            while (true) {
                if (!this.isRunning) {
                    break;
                }
                try {
                    MediaCodecDecoder mediaCodecDecoder = MediaCodecDecoder.this;
                    if (!mediaCodecDecoder.mIsInit) {
                        synchronized (mediaCodecDecoder.mRenderLock) {
                            MediaCodecDecoder.this.mRenderLock.wait(100L);
                        }
                    } else {
                        MediaCodec mediaCodec = mediaCodecDecoder.mMediaCodec;
                        if (mediaCodec == null) {
                            Logger.e(mediaCodecDecoder.TAG, "dequeueOutputBuffer failed, mediacodec is null");
                            MediaCodecDecoder.this.mListener.OnError(MediaRenderErrorCode.MEDIARENDER_DECODE_ERROR, "mediacodec is null");
                            break;
                        }
                        int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 1000000 / mediaCodecDecoder.mFps);
                        String str = MediaCodecDecoder.this.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("dequeueOutputBuffer outputBufferId=");
                        sb.append(iDequeueOutputBuffer);
                        sb.append(", info.presentationTimeUs=");
                        sb.append(bufferInfo.presentationTimeUs);
                        Logger.v(str, StringBuilderCache.release(sb));
                        if (iDequeueOutputBuffer >= 0) {
                            MediaCodecDecoder.this.mFrameInOutGap = 0;
                            ByteBuffer outputBuffer = MediaCodecDecoder.this.mMediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                            MediaCodecDecoder mediaCodecDecoder2 = MediaCodecDecoder.this;
                            if (mediaCodecDecoder2.mSurface != null || outputBuffer == null || (i = bufferInfo.size) <= 0) {
                                mediaCodecDecoder2.mListener.OnAVFrameAvailable(null, bufferInfo.presentationTimeUs);
                            } else {
                                byte[] bArr = new byte[i];
                                outputBuffer.get(bArr, 0, i);
                                outputBuffer.clear();
                                MediaCodecDecoder.this.mListener.OnAVFrameAvailable(bArr, bufferInfo.presentationTimeUs);
                            }
                            if (MediaCodecDecoder.this.mVideoJitterBuffer != null && this.isRunning) {
                                jDoRender = MediaCodecDecoder.this.mVideoJitterBuffer.doRender(bufferInfo.presentationTimeUs * 1000);
                            } else {
                                jDoRender = 0;
                            }
                            Surface surface = MediaCodecDecoder.this.mSurface;
                            if (surface != null && !surface.isValid()) {
                                Logger.e(MediaCodecDecoder.this.TAG, "surface is inValid!!!");
                                MediaCodecDecoder.this.mListener.OnError(MediaRenderErrorCode.MEDIARENDER_SURFACE_ERROR, "renderThread surface is inValid");
                            }
                            MediaCodec mediaCodec2 = MediaCodecDecoder.this.mMediaCodec;
                            if (mediaCodec2 != null) {
                                mediaCodec2.releaseOutputBuffer(iDequeueOutputBuffer, jDoRender);
                                IMediaDecoderListener iMediaDecoderListener = MediaCodecDecoder.this.mListener;
                                if (iMediaDecoderListener != null) {
                                    iMediaDecoderListener.OnAVFrameRendered(null, bufferInfo.presentationTimeUs);
                                }
                            }
                        } else if (iDequeueOutputBuffer == -2) {
                            MediaFormat outputFormat = MediaCodecDecoder.this.mMediaCodec.getOutputFormat();
                            if (outputFormat.containsKey("width") && outputFormat.containsKey("height")) {
                                MediaCodecDecoder mediaCodecDecoder3 = MediaCodecDecoder.this;
                                int integer2 = mediaCodecDecoder3.mWidth;
                                int integer3 = mediaCodecDecoder3.mHeight;
                                if (outputFormat.containsKey("stride") && outputFormat.containsKey("slice-height")) {
                                    integer2 = outputFormat.getInteger("stride");
                                    integer3 = outputFormat.getInteger("slice-height");
                                }
                                String str2 = MediaCodecDecoder.this.TAG;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("mediacodec videoSizeChanged format: width: ");
                                sb2.append(outputFormat.getInteger("width"));
                                sb2.append(", height: ");
                                sb2.append(outputFormat.getInteger("height"));
                                sb2.append(", colorFormat: 0x");
                                sb2.append(Integer.toHexString(outputFormat.getInteger("color-format")));
                                sb2.append(", stride: ");
                                sb2.append(integer2);
                                sb2.append(", sliceHeight: ");
                                sb2.append(integer3);
                                Logger.i(str2, StringBuilderCache.release(sb2));
                                if (outputFormat.containsKey("color-format") && ((integer = outputFormat.getInteger("color-format")) == 2135033992 || integer == 17 || integer == 18 || integer == 19 || integer == 20 || integer == 21 || integer == 39)) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                MediaCodecDecoder mediaCodecDecoder4 = MediaCodecDecoder.this;
                                mediaCodecDecoder4.mListener.OnVideoSizeChanged(mediaCodecDecoder4.mWidth, mediaCodecDecoder4.mHeight, integer2, integer3, i2);
                            }
                            if (outputFormat.containsKey("channel-count") && outputFormat.containsKey("sample-rate") && outputFormat.containsKey("bit-width")) {
                                String str3 = MediaCodecDecoder.this.TAG;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("mediacodec audioSizeChanged sampleRate: ");
                                sb3.append(outputFormat.getInteger("sample-rate"));
                                sb3.append(", channels: ");
                                sb3.append(outputFormat.getInteger("channel-count"));
                                sb3.append(", bitwidth: ");
                                sb3.append(outputFormat.getInteger("bit-width"));
                                Logger.i(str3, StringBuilderCache.release(sb3));
                            }
                        } else if (iDequeueOutputBuffer == -1 && MediaCodecDecoder.this.mFrameInOutGap > 100) {
                            String str4 = MediaCodecDecoder.this.TAG;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(MediaCodecDecoder.this.mMime);
                            sb4.append(": No outFrame for ");
                            sb4.append(MediaCodecDecoder.this.mFrameInOutGap);
                            sb4.append(" inputs");
                            Logger.w(str4, StringBuilderCache.release(sb4));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    MediaCodecDecoder.this.mListener.OnError(MediaRenderErrorCode.MEDIARENDER_DECODE_ERROR, "RenderThread Exception");
                }
            }
            Logger.i(MediaCodecDecoder.this.TAG, "RenderThread stop");
        }

        public RenderThread() {
            this.isRunning = true;
        }
    }

    @Override // com.byted.cast.render.decoder.IMediaDecoder
    public void setMediaDecoderListener(IMediaDecoderListener iMediaDecoderListener) {
        this.mListener = iMediaDecoderListener;
    }

    public MediaCodecDecoder setVideoJitterBuffer(VideoJitterBuffer videoJitterBuffer) {
        this.mVideoJitterBuffer = videoJitterBuffer;
        return this;
    }

    public MediaCodecDecoder setSurface(Surface surface) throws JSONException {
        String str;
        if (surface != null && surface.isValid()) {
            this.mSurface = surface;
            str = "succ";
        } else {
            Logger.e(this.TAG, "[setSurface]: surface is unValid");
            str = "failed";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("userId", this.mUserId);
            jSONObject.put("result", str);
            MediaMonitor.onSinkMonitor("MediaRender_SetSurface", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            return this;
        } catch (JSONException e) {
            e.printStackTrace();
            return this;
        }
    }

    private void configAudioFormat(MediaFormat mediaFormat) {
        mediaFormat.setInteger("channel-count", this.mChannels);
        mediaFormat.setInteger("sample-rate", this.mSampleRate);
        mediaFormat.setInteger("is-adts", this.mIsADTS);
        mediaFormat.setInteger("aac-profile", this.mAudioProfile);
        int i = 4;
        byte[] bArr = new byte[4];
        CodecId codecId = this.mCodecId;
        if (codecId == CodecId.AACELD) {
            bArr[0] = -8;
            bArr[1] = -24;
            bArr[2] = 80;
            bArr[3] = 0;
        } else if (codecId == CodecId.AACLC) {
            bArr[0] = 17;
            bArr[1] = -112;
            i = 2;
        }
        mediaFormat.setByteBuffer("csd-0", ByteBuffer.wrap(bArr, 0, i));
    }

    private void configVideoFormat(MediaFormat mediaFormat) {
        mediaFormat.setInteger("width", this.mWidth);
        mediaFormat.setInteger("height", this.mHeight);
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config video width = ");
        sb.append(this.mWidth);
        sb.append(", height = ");
        sb.append(this.mHeight);
        Logger.i(str, StringBuilderCache.release(sb));
        mediaFormat.setInteger("vendor.qti-ext-dec-picture-order.enable", 1);
        mediaFormat.setInteger("vendor.qti-ext-dec-low-latency.enable", 1);
        mediaFormat.setInteger("vendor.low-latency.enable", 1);
        mediaFormat.setInteger("vdec-lowlatency", 1);
        mediaFormat.setInteger("need_hwcomposer", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        if (r6 != 32) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        if (r8 == com.byted.cast.mediacommon.render.parameters.CodecId.H265) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066 A[Catch: all -> 0x0190, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x0010, B:8:0x0014, B:33:0x0062, B:35:0x0066, B:36:0x0078, B:39:0x00a0, B:41:0x00a6, B:48:0x00f6, B:50:0x00fc, B:51:0x011d, B:53:0x0121, B:55:0x0127, B:62:0x015d, B:64:0x0163, B:65:0x0185, B:56:0x0148, B:58:0x0150, B:59:0x0155, B:61:0x0159, B:44:0x00ae, B:47:0x00b8, B:46:0x00b2, B:38:0x009d, B:17:0x002c, B:15:0x0028, B:11:0x001c, B:20:0x0043, B:22:0x004b, B:23:0x0050, B:25:0x0054), top: B:71:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized boolean checkInputData(byte[] r10) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.render.decoder.MediaCodecDecoder.checkInputData(byte[]):boolean");
    }

    private synchronized boolean initDecoder(boolean z) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init: mime: ");
        sb.append(this.mMime);
        Logger.i(str, StringBuilderCache.release(sb));
        if (this.mMime == null) {
            Logger.e(this.TAG, "no mime");
            return false;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = new MediaCodecInfo.CodecCapabilities();
        if (instanceNum >= codecCapabilities.getMaxSupportedInstances()) {
            String str2 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" max support instances is ");
            sb2.append(codecCapabilities.getMaxSupportedInstances());
            Logger.e(str2, StringBuilderCache.release(sb2));
        }
        try {
            if (this.mIsVideo && z) {
                this.mMediaCodec = MediaCodec.createByCodecName("OMX.google.h264.decoder");
            } else {
                this.mMediaCodec = MediaCodec.createDecoderByType(this.mMime);
            }
            MediaFormat mediaFormat = new MediaFormat();
            mediaFormat.setString("mime", this.mMime);
            if (this.mMime.contains(UGCMonitor.TYPE_VIDEO)) {
                configVideoFormat(mediaFormat);
            } else if (this.mMime.contains("audio")) {
                configAudioFormat(mediaFormat);
            }
            Surface surface = this.mSurface;
            if (surface != null && !surface.isValid()) {
                Logger.e(this.TAG, "surface is unValid!");
                this.mListener.OnError(MediaRenderErrorCode.MEDIARENDER_SURFACE_ERROR, "surface is unValid");
                this.mSurface = null;
            }
            if (checkFormat(this.mMime, mediaFormat)) {
                this.mMediaCodec.configure(mediaFormat, this.mSurface, (MediaCrypto) null, 0);
                this.mMediaCodec.start();
                synchronized (this.mRenderLock) {
                    this.mIsInit = true;
                    this.mRenderLock.notifyAll();
                }
                instanceNum++;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("userId", this.mUserId);
                    jSONObject.put("decoderName", this.mDecoderName);
                    MediaMonitor.onSinkMonitor("MediaRender_InitDecoder", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                Logger.i(this.TAG, "init: success!");
                return true;
            }
            Logger.e(this.TAG, "unsupported format, config failed");
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            Logger.e(this.TAG, "mediacodec configure failed");
            return false;
        }
    }

    public MediaCodecDecoder(String str, CodecId codecId) {
        this.TAG = "MediaCodecDecoder";
        this.mAudioProfile = 39;
        this.mIsNeedCodec = true;
        this.mIsVideo = true;
        this.mUserId = str;
        this.mCodecId = codecId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (codecId == CodecId.H264) {
            this.mMime = "video/avc";
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("/video");
            strRelease = StringBuilderCache.release(sb2);
            this.mIsNeedCodec = true;
            this.mIsVideo = true;
        } else if (codecId == CodecId.H265) {
            this.mMime = "video/hevc";
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("/video");
            strRelease = StringBuilderCache.release(sb3);
            this.mIsNeedCodec = true;
            this.mIsVideo = true;
        } else if (codecId == CodecId.AACLC) {
            this.mMime = "audio/mp4a-latm";
            this.mAudioProfile = 2;
            this.mIsADTS = 1;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append("/audio");
            strRelease = StringBuilderCache.release(sb4);
            this.mIsNeedCodec = true;
            this.mIsVideo = false;
        } else if (codecId == CodecId.AACELD) {
            this.mMime = "audio/mp4a-latm";
            this.mAudioProfile = 39;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease);
            sb5.append("/audio");
            strRelease = StringBuilderCache.release(sb5);
            this.mIsNeedCodec = true;
            this.mIsVideo = false;
        } else if (codecId == CodecId.PCM) {
            this.mMime = "";
            this.mIsNeedCodec = false;
            this.mIsVideo = false;
        } else {
            Logger.i(this.TAG, "unsupported CodecId");
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(this.TAG);
        sb6.append(strRelease);
        this.TAG = StringBuilderCache.release(sb6);
    }

    @Override // com.byted.cast.render.decoder.IMediaDecoder
    public boolean sendPacket(byte[] bArr, long j) {
        if (!this.mIsNeedCodec) {
            this.mListener.OnAVFrameAvailable(bArr, j);
            return true;
        }
        if (!checkInputData(bArr)) {
            return false;
        }
        synchronized (this.mDecodeLock) {
            if (!this.mIsVideo) {
                if (!this.mPtsSet.contains(Long.valueOf(j))) {
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("addFrame...New...frame.length=");
                    sb.append(bArr.length);
                    sb.append(" timestamp=");
                    sb.append(j);
                    Logger.v(str, StringBuilderCache.release(sb));
                    this.mPtsSet.add(Long.valueOf(j));
                    if (this.mPtsSet.size() > 20) {
                        int i = 0;
                        do {
                            SortedSet<Long> sortedSet = this.mPtsSet;
                            sortedSet.remove(sortedSet.first());
                            i++;
                        } while (i < 10);
                    }
                } else {
                    String str2 = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("addFrame...Skip...frame.length=");
                    sb2.append(bArr.length);
                    sb2.append(" timestamp=");
                    sb2.append(j);
                    Logger.v(str2, StringBuilderCache.release(sb2));
                    return true;
                }
            } else if (this.mPacketList.containsKey(Long.valueOf(j))) {
                j++;
            }
            if (!this.mIsInit) {
                Logger.w(this.TAG, "decoder is not init");
                return false;
            }
            synchronized (this.mDecodeLock) {
                this.mPacketList.put(Long.valueOf(j), bArr);
                this.mDecodeLock.notify();
            }
            return true;
        }
    }

    public boolean checkFormat(String str, MediaFormat mediaFormat) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
            if (!mediaCodecInfo.isEncoder() && Arrays.binarySearch(mediaCodecInfo.getSupportedTypes(), str) >= 0) {
                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                if (capabilitiesForType.isFormatSupported(mediaFormat)) {
                    String str2 = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("find Codec: ");
                    sb.append(mediaCodecInfo.getName());
                    Logger.i(str2, StringBuilderCache.release(sb));
                    if (this.mIsVideo && (videoCapabilities = capabilitiesForType.getVideoCapabilities()) != null) {
                        String str3 = this.TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Codec: ");
                        sb2.append(mediaCodecInfo.getName());
                        sb2.append(" ,video resolution format -> maxWidth: ");
                        sb2.append(videoCapabilities.getSupportedWidths().getUpper());
                        sb2.append(" ,maxHeight: ");
                        sb2.append(videoCapabilities.getSupportedHeights().getUpper());
                        sb2.append(" ,minWidth: ");
                        sb2.append(videoCapabilities.getSupportedWidths().getLower());
                        sb2.append(" ,minHeight: ");
                        sb2.append(videoCapabilities.getSupportedHeights().getLower());
                        Logger.i(str3, StringBuilderCache.release(sb2));
                    }
                    this.mDecoderName = mediaCodecInfo.getName();
                    return true;
                }
                if (str.contains(UGCMonitor.TYPE_VIDEO)) {
                    String str4 = this.TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Codec: ");
                    sb3.append(mediaCodecInfo.getName());
                    sb3.append(" ,video resolution is not support, setWidth: ");
                    sb3.append(mediaFormat.getInteger("width"));
                    sb3.append(" ,setHeight: ");
                    sb3.append(mediaFormat.getInteger("height"));
                    sb3.append(" -> maxWidth: ");
                    sb3.append(capabilitiesForType.getVideoCapabilities().getSupportedWidths().getUpper());
                    sb3.append(" ,maxHeight: ");
                    sb3.append(capabilitiesForType.getVideoCapabilities().getSupportedHeights().getUpper());
                    sb3.append(" ,minWidth: ");
                    sb3.append(capabilitiesForType.getVideoCapabilities().getSupportedWidths().getLower());
                    sb3.append(" ,minHeight: ");
                    sb3.append(capabilitiesForType.getVideoCapabilities().getSupportedHeights().getLower());
                    Logger.w(str4, StringBuilderCache.release(sb3));
                } else {
                    String str5 = this.TAG;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("audio format is not support, sampleRate: ");
                    sb4.append(mediaFormat.getInteger("sample-rate"));
                    sb4.append(" ,channel: ");
                    sb4.append(mediaFormat.getInteger("channel-count"));
                    sb4.append(" ,supported sampleRate: ");
                    sb4.append(capabilitiesForType.getAudioCapabilities().getSupportedSampleRates().toString());
                    sb4.append(" ,channel: ");
                    sb4.append(capabilitiesForType.getAudioCapabilities().getMaxInputChannelCount());
                    Logger.w(str5, StringBuilderCache.release(sb4));
                }
            }
        }
        return false;
    }

    public MediaCodecDecoder config_video_parameters(int i, int i2, int i3) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[config_video_parameters]: width = ");
        sb.append(i);
        sb.append(", height = ");
        sb.append(i2);
        sb.append(", fps = ");
        sb.append(i3);
        Logger.i(str, StringBuilderCache.release(sb));
        this.mWidth = i;
        this.mHeight = i2;
        if (i3 == 0) {
            i3 = 30;
        }
        this.mFps = i3;
        return this;
    }

    public MediaCodecDecoder config_audio_parameters(int i, int i2, int i3, int i4) {
        this.mSampleRate = i;
        this.mChannels = i2;
        this.mSamplePerFrame = (i4 / i2) / (i3 / 8);
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[config_audio_parameters]: sampleRate = ");
        sb.append(i);
        sb.append(", channels = ");
        sb.append(i2);
        sb.append(", bitwidth = ");
        sb.append(i3);
        sb.append(", frameSize = ");
        sb.append(i4);
        sb.append(", samplePerFrame = ");
        sb.append(this.mSamplePerFrame);
        Logger.i(str, StringBuilderCache.release(sb));
        return this;
    }
}
