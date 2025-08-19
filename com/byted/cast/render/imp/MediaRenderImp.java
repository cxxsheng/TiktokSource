package com.byted.cast.render.imp;

import android.content.Context;
import android.os.Build;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.mediacommon.AudioProfile;
import com.byted.cast.mediacommon.MediaMonitor;
import com.byted.cast.mediacommon.render.IAudioFrameListener;
import com.byted.cast.mediacommon.render.ILatencyListener;
import com.byted.cast.mediacommon.render.IVideoFrameListener;
import com.byted.cast.mediacommon.render.MediaRenderState;
import com.byted.cast.mediacommon.render.parameters.AudioParameter;
import com.byted.cast.mediacommon.render.parameters.CodecId;
import com.byted.cast.mediacommon.render.parameters.MediaParameter;
import com.byted.cast.mediacommon.render.parameters.MediaRenderErrorCode;
import com.byted.cast.mediacommon.render.parameters.VideoParameter;
import com.byted.cast.render.datasource.IDataSourceListener;
import com.byted.cast.render.datasource.UrlDataSource;
import com.byted.cast.render.decoder.IMediaDecoder;
import com.byted.cast.render.decoder.IMediaDecoderListener;
import com.byted.cast.render.decoder.MediaCodecDecoder;
import com.byted.cast.render.jitterbuffer.AudioJitterBuffer;
import com.byted.cast.render.jitterbuffer.JitterBufferListener;
import com.byted.cast.render.jitterbuffer.VideoJitterBuffer;
import com.byted.cast.render.parser.AVParser;
import com.byted.cast.render.render.audio.AudioTrackRender;
import com.byted.cast.render.render.audio.IAudioRender;
import com.byted.cast.render.render.video.IVideoRender;
import com.byted.cast.render.render.video.NativeRender;
import com.byted.cast.render.utils.Dump;
import com.byted.cast.render.utils.LatencyControl;
import com.byted.cast.render.utils.Logger;
import com.byted.cast.render.utils.Utils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class MediaRenderImp {
    public static int instances;
    public String TAG;
    public final LatencyControl audioLatencyControl;
    public AVParser avParser;
    public final String deviceName;
    public boolean isUseVideoRender;
    public String renderDumpPath;
    public final String userId;
    public IMediaDecoder videoDecoder;
    public final LatencyControl videoLatencyControl;
    public VideoParameter videoParameter;
    public final HashMap<Integer, IMediaDecoder> audioDecoders = new HashMap<>();
    public AudioJitterBuffer audioJitterBuffer = null;
    public VideoJitterBuffer videoJitterBuffer = null;
    public IAudioRender audioRender = null;
    public IVideoRender videoRender = null;
    public boolean isAudioDecodeWithoutPlay = false;
    public Surface surface = null;
    public int channels = 2;
    public int sampleRate = 48000;
    public int bitWidth = 16;
    public int bitRate = 64;
    public int frameSize = 4096;
    public CodecId codecId = CodecId.AACLC;
    public int width = 1920;
    public int height = 1080;
    public int stride = 1920;
    public int sliceHeight = 1080;
    public int renderColorFormat = 19;
    public final HashMap<Integer, AudioParameter> audioParameters = new HashMap<>();
    public IVideoFrameListener videoFrameListener = null;
    public IAudioFrameListener audioFrameListener = null;
    public int vaildVideoFramesIndex = 0;
    public int vaildAudioFramesIndex = 0;
    public boolean isPlayAudio = true;
    public float gain = 1.0f;
    public boolean isOpenJitterBuffer = true;
    public int videoJitterBufferDelayMs = 100;
    public int audioJitterBufferDelayMs = 150;
    public VideoJitterBuffer.JITTER_MODE videoJitterBufferMode = VideoJitterBuffer.JITTER_MODE.QUALITY_STATIC_MODE;
    public AudioJitterBuffer.JITTER_MODE audioJitterBufferMode = AudioJitterBuffer.JITTER_MODE.QUALITY_STATIC_MODE;
    public final Dump dumpPacket = new Dump();
    public final Dump dumpFrame = new Dump();
    public final Dump dumpAudio = new Dump();
    public final Dump dumpPcm = new Dump();
    public File dumpEnableFile = null;
    public File ffmpegEnableFile = null;
    public File renderEnableFile = null;
    public File audioEnableFile = null;
    public boolean isOpenDumpFrame = false;
    public boolean isOpenDumpAudio = false;
    public final int MaxDumpFrames = 50;
    public int curDumpFrames = 0;
    public Context mContext = null;
    public CastLogger mCastLogger = null;
    public UrlDataSource urlDataSource = null;
    public boolean useVideoDelay = false;
    public boolean isActionCamera = false;
    public boolean isSoftDecoder = false;

    public void stopUrl() {
        UrlDataSource urlDataSource = this.urlDataSource;
        if (urlDataSource != null) {
            urlDataSource.stop();
        }
        this.urlDataSource = null;
    }

    public void startAudioRender() {
        AudioTrackRender audioTrackRender = new AudioTrackRender(this.userId);
        this.audioRender = audioTrackRender;
        audioTrackRender.config_audio_parameters(this.sampleRate, this.channels, this.bitWidth);
        this.audioRender.start();
    }

    private void initVideoDecoder() throws JSONException {
        VideoParameter videoParameter = this.videoParameter;
        if (videoParameter == null) {
            return;
        }
        MediaCodecDecoder mediaCodecDecoder = new MediaCodecDecoder(this.userId, videoParameter.codecId);
        mediaCodecDecoder.setVideoJitterBuffer(this.videoJitterBuffer);
        VideoParameter videoParameter2 = this.videoParameter;
        mediaCodecDecoder.config_video_parameters(videoParameter2.width, videoParameter2.height, videoParameter2.fps);
        this.videoDecoder = mediaCodecDecoder;
        if (!this.isUseVideoRender) {
            mediaCodecDecoder.setSurface(this.surface);
        }
        this.videoDecoder.setMediaDecoderListener(new IMediaDecoderListener() { // from class: com.byted.cast.render.imp.MediaRenderImp.3
            @Override // com.byted.cast.render.decoder.IMediaDecoderListener
            public void OnAVFrameRendered(byte[] bArr, long j) {
                MediaRenderImp.this.videoLatencyControl.rendered(0, j);
            }

            @Override // com.byted.cast.render.decoder.IMediaDecoderListener
            public void OnError(int i, String str) throws JSONException {
                MediaRenderErrorCode.onError(MediaRenderImp.this.userId, i, str);
                MediaRenderImp mediaRenderImp = MediaRenderImp.this;
                IVideoFrameListener iVideoFrameListener = mediaRenderImp.videoFrameListener;
                if (iVideoFrameListener != null) {
                    iVideoFrameListener.onError(mediaRenderImp.userId, 0, i);
                }
            }

            @Override // com.byted.cast.render.decoder.IMediaDecoderListener
            public void OnAVFrameAvailable(byte[] bArr, long j) throws IOException {
                IVideoRender iVideoRender;
                MediaRenderImp.this.videoLatencyControl.decoded(0, j);
                MediaRenderImp mediaRenderImp = MediaRenderImp.this;
                if (mediaRenderImp.isOpenDumpFrame && mediaRenderImp.dumpFrame.isReady() && bArr != null) {
                    MediaRenderImp mediaRenderImp2 = MediaRenderImp.this;
                    if (mediaRenderImp2.curDumpFrames < 50) {
                        mediaRenderImp2.dumpFrame.writeData(bArr);
                        MediaRenderImp.this.curDumpFrames++;
                    }
                }
                MediaRenderImp mediaRenderImp3 = MediaRenderImp.this;
                if (mediaRenderImp3.isUseVideoRender && (iVideoRender = mediaRenderImp3.videoRender) != null && bArr != null) {
                    iVideoRender.render(bArr, bArr.length);
                }
            }

            @Override // com.byted.cast.render.decoder.IMediaDecoderListener
            public void OnVideoSizeChanged(int i, int i2, int i3, int i4, int i5) throws JSONException {
                MediaRenderImp mediaRenderImp = MediaRenderImp.this;
                mediaRenderImp.width = i;
                mediaRenderImp.height = i2;
                mediaRenderImp.stride = i3;
                mediaRenderImp.sliceHeight = i4;
                String str = mediaRenderImp.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OnVideoSizeChanged: newWidth: ");
                sb.append(i);
                sb.append(", newHeight: ");
                sb.append(i2);
                sb.append(", newStride: ");
                sb.append(i3);
                sb.append(", newSliceHeight: ");
                sb.append(i4);
                sb.append(", colorFormat:");
                sb.append(i5);
                Logger.i(str, StringBuilderCache.release(sb));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("userId", MediaRenderImp.this.userId);
                    jSONObject.put("width", i);
                    jSONObject.put("height", i2);
                    jSONObject.put("stride", i3);
                    jSONObject.put("sliceHeight", i4);
                    jSONObject.put("colorFormat", i5);
                    MediaMonitor.onSinkMonitor("MediaRender_VideoSizeChanged", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                MediaRenderImp mediaRenderImp2 = MediaRenderImp.this;
                mediaRenderImp2.renderColorFormat = i5;
                if (mediaRenderImp2.deviceName.equals("cupid_p2")) {
                    MediaRenderImp mediaRenderImp3 = MediaRenderImp.this;
                    int i6 = mediaRenderImp3.stride;
                    int i7 = mediaRenderImp3.width;
                    if (i6 < i7) {
                        mediaRenderImp3.stride = i7;
                        mediaRenderImp3.sliceHeight = mediaRenderImp3.height;
                    }
                    mediaRenderImp3.renderColorFormat = 1;
                }
                MediaRenderImp mediaRenderImp4 = MediaRenderImp.this;
                IVideoFrameListener iVideoFrameListener = mediaRenderImp4.videoFrameListener;
                if (iVideoFrameListener != null) {
                    iVideoFrameListener.OnVideoSizeChanged(mediaRenderImp4.userId, 0, i, i2, 0);
                }
                MediaRenderImp mediaRenderImp5 = MediaRenderImp.this;
                if (mediaRenderImp5.isUseVideoRender) {
                    IVideoRender iVideoRender = mediaRenderImp5.videoRender;
                    if (iVideoRender != null) {
                        iVideoRender.stop();
                        MediaRenderImp.this.videoRender = null;
                    }
                    MediaRenderImp.this.startVideoRender();
                }
            }
        });
    }

    public void startVideoRender() {
        NativeRender nativeRender = new NativeRender(this.userId, this.deviceName, Build.VERSION.SDK_INT);
        this.videoRender = nativeRender;
        nativeRender.config_video_parameters(this.width, this.height, this.stride, this.sliceHeight, this.renderColorFormat);
        this.videoRender.setSurface(this.surface);
        String str = this.renderDumpPath;
        if (str != null) {
            this.videoRender.setDumpPath(str);
            this.videoRender.isOpenDump(this.isOpenDumpFrame);
        }
        this.videoRender.start();
    }

    private void initAudioJitterBuffer() {
        AudioJitterBuffer audioJitterBuffer = new AudioJitterBuffer();
        this.audioJitterBuffer = audioJitterBuffer;
        audioJitterBuffer.setJitterCallback(new JitterBufferListener() { // from class: com.byted.cast.render.imp.MediaRenderImp.2
            @Override // com.byted.cast.render.jitterbuffer.JitterBufferListener
            public void onAudioReadyToPlay() {
                MediaRenderImp mediaRenderImp = MediaRenderImp.this;
                if (mediaRenderImp.audioRender == null && !mediaRenderImp.isAudioDecodeWithoutPlay) {
                    mediaRenderImp.startAudioRender();
                }
            }

            @Override // com.byted.cast.render.jitterbuffer.JitterBufferListener
            public void onAVSmoothOutput(byte[] bArr, long j) {
                IAudioRender iAudioRender = MediaRenderImp.this.audioRender;
                if (iAudioRender != null) {
                    iAudioRender.render(bArr, bArr.length);
                    MediaRenderImp.this.audioLatencyControl.rendered(0, j);
                }
            }
        });
        audioJitterBuffer.setAudioFormat(this.sampleRate, this.channels, this.bitWidth / 8);
        this.audioJitterBuffer.setJitterMode(this.audioJitterBufferMode);
        this.audioJitterBuffer.setJitterPrefetchSize((((((this.audioJitterBufferDelayMs * this.channels) * (this.bitWidth / 8)) * this.sampleRate) / 1000) / this.frameSize) + 1);
        this.audioJitterBuffer.setVideoJitterBuffer(this.videoJitterBuffer);
        VideoJitterBuffer videoJitterBuffer = this.videoJitterBuffer;
        if (videoJitterBuffer != null) {
            videoJitterBuffer.setAudioJitterBuffer(this.audioJitterBuffer);
        }
    }

    private void initVideoJitterBuffer() {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initVideoJitterBuffer audioJitterBuffer = ");
        sb.append(this.audioJitterBuffer);
        Logger.d(str, StringBuilderCache.release(sb));
        String str2 = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initVideoJitterBuffer videoJitterBufferMode = ");
        sb2.append(this.videoJitterBufferMode);
        Logger.d(str2, StringBuilderCache.release(sb2));
        VideoJitterBuffer videoJitterBuffer = new VideoJitterBuffer();
        this.videoJitterBuffer = videoJitterBuffer;
        videoJitterBuffer.setAudioJitterBuffer(this.audioJitterBuffer);
        this.videoJitterBuffer.setJitterMode(this.videoJitterBufferMode);
        this.videoJitterBuffer.setJitterCallback(new JitterBufferListener() { // from class: com.byted.cast.render.imp.MediaRenderImp.1
            @Override // com.byted.cast.render.jitterbuffer.JitterBufferListener
            public void onAudioReadyToPlay() {
            }

            @Override // com.byted.cast.render.jitterbuffer.JitterBufferListener
            public void onAVSmoothOutput(byte[] bArr, long j) {
                MediaRenderImp mediaRenderImp = MediaRenderImp.this;
                if (mediaRenderImp.videoDecoder != null) {
                    mediaRenderImp.videoLatencyControl.decodeIn(0, j);
                    MediaRenderImp.this.videoDecoder.sendPacket(bArr, j);
                }
            }
        });
        this.videoJitterBuffer.setJitterDelay(this.videoJitterBufferDelayMs);
        AudioJitterBuffer audioJitterBuffer = this.audioJitterBuffer;
        if (audioJitterBuffer != null) {
            audioJitterBuffer.setVideoJitterBuffer(this.videoJitterBuffer);
        }
        boolean z = this.useVideoDelay;
        if (z) {
            this.videoJitterBuffer.setUseVideoDelay(z);
        }
        boolean z2 = this.isActionCamera;
        if (z2) {
            this.videoJitterBuffer.setIsActionCamera(z2);
        }
    }

    public void setAudioFrameListener(IAudioFrameListener iAudioFrameListener) {
        this.audioFrameListener = iAudioFrameListener;
    }

    public void setVideoFrameListener(IVideoFrameListener iVideoFrameListener) {
        this.videoFrameListener = iVideoFrameListener;
    }

    public void sendAVStream(byte[] bArr) {
        AVParser aVParser = this.avParser;
        if (aVParser != null) {
            aVParser.sendStream(bArr);
        }
    }

    public MediaRenderState getVideoState(int i) {
        IMediaDecoder iMediaDecoder = this.videoDecoder;
        if (iMediaDecoder == null) {
            return MediaRenderState.STATE_UNINITIALIZED;
        }
        return iMediaDecoder.getState();
    }

    public MediaRenderState getAudioState(int i) {
        if (!this.audioDecoders.containsKey(Integer.valueOf(i))) {
            return MediaRenderState.STATE_UNINITIALIZED;
        }
        return this.audioDecoders.get(Integer.valueOf(i)).getState();
    }

    private IMediaDecoder createAudioDecoder(final int i) {
        AudioParameter audioParameter;
        if (!this.audioParameters.containsKey(Integer.valueOf(i)) || (audioParameter = this.audioParameters.get(Integer.valueOf(i))) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.userId);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(i);
        MediaCodecDecoder mediaCodecDecoder = new MediaCodecDecoder(StringBuilderCache.release(sb), audioParameter.codecId);
        mediaCodecDecoder.config_audio_parameters(audioParameter.sampleRate, audioParameter.channels, audioParameter.bitWidth, audioParameter.frameSize);
        mediaCodecDecoder.setMediaDecoderListener(new IMediaDecoderListener() { // from class: com.byted.cast.render.imp.MediaRenderImp.4
            @Override // com.byted.cast.render.decoder.IMediaDecoderListener
            public void OnAVFrameRendered(byte[] bArr, long j) {
            }

            @Override // com.byted.cast.render.decoder.IMediaDecoderListener
            public void OnVideoSizeChanged(int i2, int i3, int i4, int i5, int i6) {
            }

            @Override // com.byted.cast.render.decoder.IMediaDecoderListener
            public void OnError(int i2, String str) throws JSONException {
                MediaRenderErrorCode.onError(MediaRenderImp.this.userId, i2, str);
                MediaRenderImp mediaRenderImp = MediaRenderImp.this;
                IAudioFrameListener iAudioFrameListener = mediaRenderImp.audioFrameListener;
                if (iAudioFrameListener != null) {
                    iAudioFrameListener.onError(mediaRenderImp.userId, i, i2);
                }
            }

            @Override // com.byted.cast.render.decoder.IMediaDecoderListener
            public void OnAVFrameAvailable(byte[] bArr, long j) throws IOException {
                MediaRenderImp.this.audioLatencyControl.decoded(i, j);
                MediaRenderImp mediaRenderImp = MediaRenderImp.this;
                if (mediaRenderImp.isOpenDumpAudio && mediaRenderImp.dumpPcm.isReady()) {
                    MediaRenderImp.this.dumpPcm.writeData(bArr);
                }
                MediaRenderImp mediaRenderImp2 = MediaRenderImp.this;
                AudioJitterBuffer audioJitterBuffer = mediaRenderImp2.audioJitterBuffer;
                if (audioJitterBuffer != null) {
                    audioJitterBuffer.append(bArr, j);
                } else {
                    IAudioRender iAudioRender = mediaRenderImp2.audioRender;
                    if (iAudioRender != null) {
                        iAudioRender.render(bArr, bArr.length);
                        MediaRenderImp.this.audioLatencyControl.rendered(i, j);
                    }
                }
                MediaRenderImp mediaRenderImp3 = MediaRenderImp.this;
                IAudioFrameListener iAudioFrameListener = mediaRenderImp3.audioFrameListener;
                if (iAudioFrameListener != null) {
                    iAudioFrameListener.onAudioOutput(mediaRenderImp3.userId, i, bArr, mediaRenderImp3.sampleRate, mediaRenderImp3.channels, mediaRenderImp3.bitWidth, mediaRenderImp3.bitRate, j);
                }
            }
        });
        return mediaCodecDecoder;
    }

    public boolean startAudioPlayer(int i) throws JSONException {
        IMediaDecoder iMediaDecoderCreateAudioDecoder;
        if (!this.audioDecoders.containsKey(Integer.valueOf(i))) {
            iMediaDecoderCreateAudioDecoder = createAudioDecoder(i);
            if (this.audioDecoders.isEmpty()) {
                if (this.isOpenJitterBuffer) {
                    initAudioJitterBuffer();
                }
                if (!this.isAudioDecodeWithoutPlay) {
                    startAudioRender();
                }
            }
            this.audioDecoders.put(Integer.valueOf(i), iMediaDecoderCreateAudioDecoder);
        } else {
            iMediaDecoderCreateAudioDecoder = this.audioDecoders.get(Integer.valueOf(i));
        }
        if (iMediaDecoderCreateAudioDecoder != null) {
            iMediaDecoderCreateAudioDecoder.start();
        }
        AudioJitterBuffer audioJitterBuffer = this.audioJitterBuffer;
        if (audioJitterBuffer != null) {
            audioJitterBuffer.start();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("userId", this.userId);
            jSONObject.put("result", "succ");
            MediaMonitor.onSinkMonitor("MediaRender_StartAudioPlayer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        Logger.i(this.TAG, "audioPlayer start success");
        return true;
    }

    public synchronized boolean startVideoPlayer(int i) {
        if (this.isOpenJitterBuffer && this.videoJitterBuffer == null) {
            initVideoJitterBuffer();
        }
        initVideoDecoder();
        VideoJitterBuffer videoJitterBuffer = this.videoJitterBuffer;
        if (videoJitterBuffer != null) {
            videoJitterBuffer.start();
        }
        IMediaDecoder iMediaDecoder = this.videoDecoder;
        if (iMediaDecoder != null) {
            iMediaDecoder.start();
        }
        instances++;
        Logger.i(this.TAG, "videoPlayer start success");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("userId", this.userId);
            jSONObject.put("result", "succ");
            MediaMonitor.onSinkMonitor("MediaRender_StartVideoPlayer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return true;
    }

    public synchronized boolean stopVideoPlayer(int i) {
        Logger.i(this.TAG, "VideoPlayer stop");
        IVideoRender iVideoRender = this.videoRender;
        if (iVideoRender != null) {
            iVideoRender.stop();
            this.videoRender = null;
        }
        IMediaDecoder iMediaDecoder = this.videoDecoder;
        if (iMediaDecoder != null) {
            iMediaDecoder.stop();
        }
        VideoJitterBuffer videoJitterBuffer = this.videoJitterBuffer;
        if (videoJitterBuffer != null) {
            videoJitterBuffer.stop();
        }
        this.avParser = null;
        this.videoDecoder = null;
        this.videoJitterBuffer = null;
        this.videoParameter = null;
        instances--;
        Logger.i(this.TAG, "VideoPlayer stop success");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("userId", this.userId);
            jSONObject.put("result", "succ");
            MediaMonitor.onSinkMonitor("MediaRender_StopVideoPlayer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return true;
    }

    public Object getParameter(MediaParameter mediaParameter) {
        boolean z;
        if (mediaParameter == MediaParameter.Audio_Render_BitWidth) {
            return Integer.valueOf(this.bitWidth);
        }
        if (mediaParameter == MediaParameter.Audio_Render_SampleRate) {
            return Integer.valueOf(this.sampleRate);
        }
        if (mediaParameter == MediaParameter.Audio_Render_Channel) {
            return Integer.valueOf(this.channels);
        }
        if (mediaParameter == MediaParameter.Audio_Render_SessionId) {
            IAudioRender iAudioRender = this.audioRender;
            if (iAudioRender != null) {
                return ((AudioTrackRender) iAudioRender).getParameter(mediaParameter);
            }
            return null;
        }
        if (mediaParameter == MediaParameter.Audio_IsAutoPlay) {
            return Boolean.valueOf(this.isPlayAudio);
        }
        if (mediaParameter == MediaParameter.Video_Decoder_IsSetSurface) {
            if (this.surface != null) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        if (mediaParameter == MediaParameter.Audio_Render_volume) {
            return Float.valueOf(this.gain);
        }
        if (mediaParameter == MediaParameter.Audio_Render_max_vol) {
            IAudioRender iAudioRender2 = this.audioRender;
            if (iAudioRender2 != null) {
                return Float.valueOf(iAudioRender2.getMaxVol());
            }
            return null;
        }
        if (mediaParameter == MediaParameter.Audio_Render_min_vol) {
            IAudioRender iAudioRender3 = this.audioRender;
            if (iAudioRender3 != null) {
                return Float.valueOf(iAudioRender3.getMinVol());
            }
            return null;
        }
        if (mediaParameter == MediaParameter.Render_IsUseSoftDecoder) {
            return Boolean.valueOf(this.isSoftDecoder);
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setParameter key not found! key: ");
        sb.append(mediaParameter);
        Logger.e(str, StringBuilderCache.release(sb));
        return null;
    }

    public boolean stopAudioPlayer(int i) throws JSONException {
        Logger.i(this.TAG, "AudioPlayer stop");
        if (!this.audioDecoders.containsKey(Integer.valueOf(i))) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioPlayer is not exist, id: ");
            sb.append(i);
            Logger.e(str, StringBuilderCache.release(sb));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("userId", this.userId);
                jSONObject.put("result", "failed");
                MediaMonitor.onSinkMonitor("MediaRender_StopAudioPlayer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return false;
            } catch (JSONException e) {
                e.printStackTrace();
                return false;
            }
        }
        IMediaDecoder iMediaDecoder = this.audioDecoders.get(Integer.valueOf(i));
        if (iMediaDecoder != null) {
            iMediaDecoder.stop();
        }
        this.audioDecoders.remove(Integer.valueOf(i));
        this.audioParameters.remove(Integer.valueOf(i));
        if (this.audioDecoders.isEmpty()) {
            AudioJitterBuffer audioJitterBuffer = this.audioJitterBuffer;
            if (audioJitterBuffer != null) {
                audioJitterBuffer.stop();
                this.audioJitterBuffer = null;
            }
            IAudioRender iAudioRender = this.audioRender;
            if (iAudioRender != null) {
                iAudioRender.stop();
                this.audioRender = null;
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("userId", this.userId);
            jSONObject2.put("result", "succ");
            MediaMonitor.onSinkMonitor("MediaRender_StopAudioPlayer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        Logger.i(this.TAG, "AudioPlayer stop success");
        return true;
    }

    public MediaRenderImp(String str) {
        this.TAG = "MediaRenderImp";
        this.isUseVideoRender = false;
        this.userId = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append("/");
        sb.append(str);
        this.TAG = StringBuilderCache.release(sb);
        this.videoLatencyControl = new LatencyControl(str, UGCMonitor.TYPE_VIDEO);
        this.audioLatencyControl = new LatencyControl(str, "audio");
        String property = Utils.getProperty("ro.product.name", "");
        this.deviceName = property;
        if (instances > 0 && (property.equals("VIDAA_TV") || property.equals("KKHi3751V563") || property.equals("aosp_arbutus") || property.equals("xmen") || property.equals("aosp_pitaya") || property.equals("PD2183"))) {
            this.isUseVideoRender = true;
        }
        String str2 = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Create MediaRenderImp success, userId: ");
        sb2.append(str);
        Logger.i(str2, StringBuilderCache.release(sb2));
    }

    public void setSurface(int i, Surface surface) {
        this.surface = surface;
    }

    public void setVideoParameter(int i, VideoParameter videoParameter) {
        this.videoParameter = videoParameter;
    }

    public void addADTStoPacket(byte[] bArr, int i) {
        int sfi = AudioProfile.getSFI(48000);
        bArr[0] = -1;
        bArr[1] = -7;
        bArr[2] = (byte) (64 + (sfi << 2));
        bArr[3] = (byte) (128 + (i >> 11));
        bArr[4] = (byte) ((i & 2047) >> 3);
        bArr[5] = (byte) (((i & 7) << 5) + 31);
        bArr[6] = -4;
    }

    public void startUrl(final int i, String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("MediaRenderJni");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!str.isEmpty()) {
            UrlDataSource urlDataSource = new UrlDataSource();
            this.urlDataSource = urlDataSource;
            urlDataSource.setDataListener(new IDataSourceListener() { // from class: com.byted.cast.render.imp.MediaRenderImp.5
                @Override // com.byted.cast.render.datasource.IDataSourceListener
                public void onVideoPacketAvailable(byte[] bArr, long j) throws IOException {
                    if (MediaRenderImp.this.getVideoState(i) == MediaRenderState.STATE_EXECUTING) {
                        MediaRenderImp.this.sendVideoPacket(i, bArr, j);
                    }
                }

                @Override // com.byted.cast.render.datasource.IDataSourceListener
                public void onAudioPacketAvailable(byte[] bArr, long j) throws IOException {
                    if (MediaRenderImp.this.getAudioState(i) == MediaRenderState.STATE_EXECUTING) {
                        if (bArr[0] == 255 && bArr[1] == 249) {
                            MediaRenderImp.this.sendAudioPacket(i, bArr, j);
                            return;
                        }
                        int length = bArr.length;
                        int i2 = length + 7;
                        byte[] bArr2 = new byte[i2];
                        MediaRenderImp.this.addADTStoPacket(bArr2, i2);
                        System.arraycopy(bArr, 0, bArr2, 7, length);
                        MediaRenderImp.this.sendAudioPacket(i, bArr2, j);
                    }
                }
            });
            this.urlDataSource.setUrl(str);
            UrlDataSource urlDataSource2 = this.urlDataSource;
            if (urlDataSource2 != null) {
                urlDataSource2.start();
            }
        }
    }

    public void setAudioParameter(int i, AudioParameter audioParameter) {
        if (this.audioParameters.containsKey(Integer.valueOf(i))) {
            this.audioParameters.remove(Integer.valueOf(i));
        }
        this.audioParameters.put(Integer.valueOf(i), audioParameter);
        int i2 = audioParameter.frameSize;
        if (i2 == 0) {
            i2 = 4096;
        }
        this.frameSize = i2;
        this.sampleRate = audioParameter.sampleRate;
        this.channels = audioParameter.channels;
        this.bitWidth = audioParameter.bitWidth;
        this.codecId = audioParameter.codecId;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Audio player sampleRate: ");
        sb.append(this.sampleRate);
        sb.append(",channels: ");
        sb.append(this.channels);
        sb.append(", bitWidth: ");
        sb.append(this.bitWidth);
        sb.append(", codecId=");
        sb.append(this.codecId);
        Logger.i(str, StringBuilderCache.release(sb));
    }

    public void setParameter(MediaParameter mediaParameter, Object obj) {
        if (mediaParameter == MediaParameter.Audio_Render_routingChangedListener) {
            IAudioRender iAudioRender = this.audioRender;
            if (iAudioRender != null) {
                iAudioRender.setParameter(mediaParameter, obj);
                return;
            }
            return;
        }
        if (mediaParameter == MediaParameter.Audio_Render_volume) {
            float fFloatValue = ((Float) obj).floatValue();
            this.gain = fFloatValue;
            IAudioRender iAudioRender2 = this.audioRender;
            if (iAudioRender2 == null) {
                return;
            }
            iAudioRender2.setVolume(fFloatValue);
            return;
        }
        if (mediaParameter == MediaParameter.Audio_IsAutoPlay) {
            this.isPlayAudio = ((Boolean) obj).booleanValue();
            return;
        }
        if (mediaParameter == MediaParameter.Audio_Render_BitWidth) {
            this.bitWidth = ((Integer) obj).intValue();
            return;
        }
        if (mediaParameter == MediaParameter.Audio_Render_SampleRate) {
            this.sampleRate = ((Integer) obj).intValue();
            return;
        }
        if (mediaParameter == MediaParameter.Audio_Render_Channel) {
            this.channels = ((Integer) obj).intValue();
            return;
        }
        if (mediaParameter == MediaParameter.Audio_Render_FrameSize) {
            this.frameSize = ((Integer) obj).intValue();
            return;
        }
        if (mediaParameter == MediaParameter.Audio_Render_BitRate) {
            this.bitRate = ((Integer) obj).intValue();
            return;
        }
        if (mediaParameter == MediaParameter.Video_JitterBuffer_Delay) {
            this.videoJitterBufferDelayMs = ((Integer) obj).intValue();
            return;
        }
        if (mediaParameter == MediaParameter.Audio_JitterBuffer_Delay) {
            this.audioJitterBufferDelayMs = ((Integer) obj).intValue();
            return;
        }
        if (mediaParameter == MediaParameter.Video_JitterBuffer_Mode) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Video_JitterBuffer_Mode ");
            Integer num = (Integer) obj;
            sb.append(num);
            Logger.d(str, StringBuilderCache.release(sb));
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        Logger.e(this.TAG, "UnSupported videoJitterBuffer Mode");
                        return;
                    } else {
                        this.videoJitterBufferMode = VideoJitterBuffer.JITTER_MODE.QUALITY_STATIC_MODE;
                        return;
                    }
                }
                this.videoJitterBufferMode = VideoJitterBuffer.JITTER_MODE.QUALITY_DYNAMIC_MODE;
                return;
            }
            this.videoJitterBufferMode = VideoJitterBuffer.JITTER_MODE.LOW_LATENCY_MODE;
            return;
        }
        if (mediaParameter == MediaParameter.Audio_JitterBuffer_Mode) {
            String str2 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Audio_JitterBuffer_Mode ");
            Integer num2 = (Integer) obj;
            sb2.append(num2);
            Logger.d(str2, StringBuilderCache.release(sb2));
            int iIntValue2 = num2.intValue();
            if (iIntValue2 != 0) {
                if (iIntValue2 != 1) {
                    if (iIntValue2 != 2) {
                        if (iIntValue2 != 3) {
                            Logger.e(this.TAG, "UnSupported audioJitterBuffer Mode");
                            return;
                        } else {
                            this.audioJitterBufferMode = AudioJitterBuffer.JITTER_MODE.BYPASS_QUEUE_MODE;
                            return;
                        }
                    }
                    this.audioJitterBufferMode = AudioJitterBuffer.JITTER_MODE.QUALITY_STATIC_MODE;
                    return;
                }
                this.audioJitterBufferMode = AudioJitterBuffer.JITTER_MODE.QUALITY_DYNAMIC_MODE;
                return;
            }
            this.audioJitterBufferMode = AudioJitterBuffer.JITTER_MODE.LOW_LATENCY_MODE;
            return;
        }
        if (mediaParameter == MediaParameter.Render_IsOpenJitterBuffer) {
            this.isOpenJitterBuffer = ((Boolean) obj).booleanValue();
            return;
        }
        if (mediaParameter == MediaParameter.Render_videoLatencyListener) {
            this.videoLatencyControl.setLatencyListener((ILatencyListener) obj);
            return;
        }
        if (mediaParameter == MediaParameter.Render_audioLatencyListener) {
            this.audioLatencyControl.setLatencyListener((ILatencyListener) obj);
            return;
        }
        if (mediaParameter == MediaParameter.Render_dumpFilePath) {
            Dump dump = this.dumpPacket;
            String str3 = (String) obj;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.userId);
            sb3.append(".h264");
            dump.setFilePath(str3, StringBuilderCache.release(sb3));
            Dump dump2 = this.dumpFrame;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.userId);
            sb4.append(".yuv");
            dump2.setFilePath(str3, StringBuilderCache.release(sb4));
            Dump dump3 = this.dumpAudio;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(this.userId);
            sb5.append(".aac");
            dump3.setFilePath(str3, StringBuilderCache.release(sb5));
            Dump dump4 = this.dumpPcm;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(this.userId);
            sb6.append(".pcm");
            dump4.setFilePath(str3, StringBuilderCache.release(sb6));
            this.renderDumpPath = str3;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(this.renderDumpPath);
            String str4 = File.separator;
            sb7.append(str4);
            sb7.append("dump_enable");
            this.dumpEnableFile = new File(StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(this.renderDumpPath);
            sb8.append(str4);
            sb8.append("ffmpeg_enable");
            this.ffmpegEnableFile = new File(StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(this.renderDumpPath);
            sb9.append(str4);
            sb9.append("audio_dump");
            this.audioEnableFile = new File(StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(this.renderDumpPath);
            sb10.append(str4);
            sb10.append("nativeRender_enable");
            File file = new File(StringBuilderCache.release(sb10));
            this.renderEnableFile = file;
            if (!file.exists() || instances <= 0) {
                return;
            }
            this.isUseVideoRender = true;
            return;
        }
        if (mediaParameter == MediaParameter.Render_context) {
            if (obj instanceof Context) {
                Logger.i(this.TAG, "Render_context: Context");
                Context context = (Context) obj;
                this.mContext = context;
                if (this.dumpEnableFile != null) {
                    return;
                }
                String path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null).getPath();
                String str5 = this.TAG;
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("dumpPath:");
                sb11.append(path);
                Logger.i(str5, StringBuilderCache.release(sb11));
                Dump dump5 = this.dumpPacket;
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append(this.userId);
                sb12.append(".h264");
                dump5.setFilePath(path, StringBuilderCache.release(sb12));
                Dump dump6 = this.dumpFrame;
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append(this.userId);
                sb13.append(".yuv");
                dump6.setFilePath(path, StringBuilderCache.release(sb13));
                Dump dump7 = this.dumpAudio;
                StringBuilder sb14 = StringBuilderCache.get();
                sb14.append(this.userId);
                sb14.append(".aac");
                dump7.setFilePath(path, StringBuilderCache.release(sb14));
                Dump dump8 = this.dumpPcm;
                StringBuilder sb15 = StringBuilderCache.get();
                sb15.append(this.userId);
                sb15.append(".pcm");
                dump8.setFilePath(path, StringBuilderCache.release(sb15));
                this.renderDumpPath = path;
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append(this.renderDumpPath);
                String str6 = File.separator;
                sb16.append(str6);
                sb16.append("dump_enable");
                this.dumpEnableFile = new File(StringBuilderCache.release(sb16));
                StringBuilder sb17 = StringBuilderCache.get();
                sb17.append(this.renderDumpPath);
                sb17.append(str6);
                sb17.append("ffmpeg_enable");
                this.ffmpegEnableFile = new File(StringBuilderCache.release(sb17));
                StringBuilder sb18 = StringBuilderCache.get();
                sb18.append(this.renderDumpPath);
                sb18.append(str6);
                sb18.append("audio_dump");
                this.audioEnableFile = new File(StringBuilderCache.release(sb18));
                StringBuilder sb19 = StringBuilderCache.get();
                sb19.append(this.renderDumpPath);
                sb19.append(str6);
                sb19.append("nativeRender_enable");
                File file2 = new File(StringBuilderCache.release(sb19));
                this.renderEnableFile = file2;
                if (!file2.exists() || instances <= 0) {
                    return;
                }
                this.isUseVideoRender = true;
                return;
            }
            if (!(obj instanceof CastLogger)) {
                return;
            }
            Logger.i(this.TAG, "Render_context: CastLogger");
            CastLogger castLogger = (CastLogger) obj;
            this.mCastLogger = castLogger;
            castLogger.d(this.TAG, "CastLogger Ready!");
            Logger.setCastLogger(this.mCastLogger);
            return;
        }
        if (mediaParameter == MediaParameter.Render_IsUseSoftDecoder) {
            this.isSoftDecoder = ((Boolean) obj).booleanValue();
            return;
        }
        if (mediaParameter == MediaParameter.Render_AudioDecodeWithoutPlay) {
            this.isAudioDecodeWithoutPlay = ((Boolean) obj).booleanValue();
            return;
        }
        if (mediaParameter == MediaParameter.Render_useVideoDelay) {
            this.useVideoDelay = ((Boolean) obj).booleanValue();
            return;
        }
        if (mediaParameter == MediaParameter.Render_isActionCamera) {
            String str7 = this.TAG;
            StringBuilder sb20 = StringBuilderCache.get();
            sb20.append("set isActionCamera:");
            Boolean bool = (Boolean) obj;
            sb20.append(bool.booleanValue());
            Logger.d(str7, StringBuilderCache.release(sb20));
            this.isActionCamera = bool.booleanValue();
            return;
        }
        String str8 = this.TAG;
        StringBuilder sb21 = StringBuilderCache.get();
        sb21.append("setParameter key not found! key: ");
        sb21.append(mediaParameter);
        Logger.e(str8, StringBuilderCache.release(sb21));
    }

    public void sendVideoPacket(int i, byte[] bArr, long j) throws IOException {
        boolean z;
        int i2;
        long j2 = j;
        int i3 = this.vaildVideoFramesIndex + 1;
        this.vaildVideoFramesIndex = i3;
        this.videoLatencyControl.sendDataIn(i, i3, j2);
        File file = this.dumpEnableFile;
        if (file != null && file.exists()) {
            z = true;
        } else {
            z = false;
        }
        this.isOpenDumpFrame = z;
        if (z && this.dumpPacket.isReady()) {
            this.dumpPacket.writeData(bArr);
        }
        IVideoRender iVideoRender = this.videoRender;
        if (iVideoRender != null) {
            iVideoRender.isOpenDump(this.isOpenDumpFrame);
        }
        VideoJitterBuffer videoJitterBuffer = this.videoJitterBuffer;
        if (videoJitterBuffer != null) {
            if (this.videoParameter.codecId == CodecId.H264) {
                i2 = bArr[4] & 31;
            } else {
                i2 = (bArr[4] >> 1) & 63;
            }
            if (i2 == 7) {
                j2 = 0;
            }
            videoJitterBuffer.append(bArr, j2 * 1000);
            return;
        }
        if (this.videoDecoder != null) {
            this.videoLatencyControl.decodeIn(i, j2);
            this.videoDecoder.sendPacket(bArr, j2);
        } else {
            Logger.e(this.TAG, "videoJitterBuffer and videoDecoder is null");
        }
    }

    public void sendAudioPacket(int i, byte[] bArr, long j) throws IOException {
        int i2 = i / 10;
        int i3 = i % 10;
        String strRelease = "";
        boolean z = false;
        for (int i4 = 0; i4 < 4; i4++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(String.format("%02x ", Byte.valueOf(bArr[i4])));
            strRelease = StringBuilderCache.release(sb);
        }
        String str = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sendAudioPacket type=");
        sb2.append(i2);
        sb2.append(", playerId=");
        sb2.append(i3);
        sb2.append("aPacket");
        sb2.append(strRelease);
        Logger.d(str, StringBuilderCache.release(sb2));
        int i5 = this.vaildAudioFramesIndex + 1;
        this.vaildAudioFramesIndex = i5;
        this.audioLatencyControl.sendDataIn(i3, i5, j);
        File file = this.audioEnableFile;
        if (file != null && file.exists()) {
            z = true;
        }
        this.isOpenDumpAudio = z;
        if (z) {
            if (i2 == 0) {
                if (this.dumpAudio.isReady()) {
                    this.dumpAudio.writeData(bArr);
                }
            } else if (i2 == 1 && this.dumpPcm.isReady()) {
                this.dumpPcm.writeData(bArr);
            }
        }
        IMediaDecoder iMediaDecoder = this.audioDecoders.get(Integer.valueOf(i3));
        if (iMediaDecoder != null) {
            this.audioLatencyControl.decodeIn(i3, j);
            if (i2 == 0) {
                iMediaDecoder.sendPacket(bArr, j);
                return;
            }
            this.audioLatencyControl.decoded(i3, j);
            AudioJitterBuffer audioJitterBuffer = this.audioJitterBuffer;
            if (audioJitterBuffer != null) {
                audioJitterBuffer.append(bArr, j);
            } else {
                IAudioRender iAudioRender = this.audioRender;
                if (iAudioRender != null) {
                    iAudioRender.render(bArr, bArr.length);
                    this.audioLatencyControl.rendered(i3, j);
                }
            }
            IAudioFrameListener iAudioFrameListener = this.audioFrameListener;
            if (iAudioFrameListener == null) {
                return;
            }
            iAudioFrameListener.onAudioOutput(this.userId, i3, bArr, this.sampleRate, this.channels, this.bitWidth, this.bitRate, j);
        }
    }
}
