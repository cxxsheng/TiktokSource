package com.byted.cast.vcast.server;

import android.content.Context;
import android.os.Handler;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.mediacommon.render.IAudioFrameListener;
import com.byted.cast.mediacommon.render.ILatencyListener;
import com.byted.cast.mediacommon.render.IMediaRender;
import com.byted.cast.mediacommon.render.IVideoFrameListener;
import com.byted.cast.mediacommon.render.MediaRenderState;
import com.byted.cast.mediacommon.render.parameters.AudioParameter;
import com.byted.cast.mediacommon.render.parameters.CodecId;
import com.byted.cast.mediacommon.render.parameters.MediaParameter;
import com.byted.cast.mediacommon.render.parameters.VideoParameter;
import com.byted.cast.vcast.LocalServer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;

/* loaded from: classes43.dex */
public class NativeServer implements Serializable {
    public static String dump_file_name;
    public boolean bDumpH264File;
    public boolean bIsSink;
    public String mAesKey;
    public AudioParameter mAudioParameter;
    public Context mContext;
    public INativeServerListener mListener;
    public CastLogger mLogger;
    public IMediaRender mMediaRender;
    public final NativeServerThread mNativeServerThread;
    public final Handler mNativeServerThreadHandler;
    public int mPlayerId;
    public VideoParameter mVideoParameter;
    public long myNative;
    public LocalServer.VideoPacketCallback packetCallback;
    public int mVideoJitterBufferDelay = 50;
    public boolean mEnableAudioPlay = true;

    private native long createNativeObject();

    private native void deleteNativeObject(long j);

    private native String nativeGetAppStreamParam(long j);

    private native int nativeGetHttpPort(long j);

    public static native String nativeGetIP();

    private native int nativeGetRtmpPort(long j);

    public static native void nativeInitDir(String str);

    public static native void nativeInitLogger(boolean z, LogLevel logLevel, String str);

    private native void nativeKickOutSource(long j, String str, int i);

    public static native void nativeLogger(LogLevel logLevel, String str, String str2);

    private native void nativeSendData(long j, int i, byte[] bArr, long j2, long j3, long j4, long j5);

    private native void nativeSetAudioProfile(long j, int i, int i2, int i3, int i4, int i5);

    private native void nativeSetAuthorizationState(long j, int i);

    private native void nativeSetContext(long j, Context context);

    private native void nativeSetDefaultPort(long j, long j2);

    private native void nativeSetDeviceSN(long j, String str);

    private native void nativeSetMediaServerStatus(long j, int i);

    public static native void nativeSetNetWorkState(int i);

    private native void nativeSetRecorderStatus(long j, int i);

    private native void nativeSetServerMode(long j, int i);

    private native void nativeSetServerName(long j, String str);

    private native void nativeSetServerType(long j, int i);

    private native void nativeSetVideoProfile(long j, int i, int i2, int i3, int i4, int i5);

    private native void nativeSetWebDir(long j, String str);

    private native long nativeStartServer(long j);

    private native void nativeStopServer(long j);

    public static native void nativeTimeProfile(String str, String str2);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("nativeserver");
        dump_file_name = "/lyx_java_0.h264";
    }

    public void destroy() {
        this.mNativeServerThread.quit();
        deleteNativeObject(this.myNative);
    }

    public int onStartMirrorAuthorization() {
        INativeServerListener iNativeServerListener = this.mListener;
        if (iNativeServerListener != null) {
            return iNativeServerListener.onStartMirrorAuthorization();
        }
        return 1;
    }

    /* renamed from: com.byted.cast.vcast.server.NativeServer$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        public static final /* synthetic */ int[] $SwitchMap$com$byted$cast$mediacommon$render$parameters$CodecId;

        static {
            int[] iArr = new int[CodecId.values().length];
            $SwitchMap$com$byted$cast$mediacommon$render$parameters$CodecId = iArr;
            try {
                iArr[CodecId.H264.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$byted$cast$mediacommon$render$parameters$CodecId[CodecId.H265.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$byted$cast$mediacommon$render$parameters$CodecId[CodecId.AACLC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public String getFlvUrl() {
        String strNativeGetIP = nativeGetIP();
        int iNativeGetHttpPort = nativeGetHttpPort(this.myNative);
        if (strNativeGetIP.equals("") || iNativeGetHttpPort == 0 || strNativeGetIP.length() < 4) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://");
        sb.append(strNativeGetIP);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(iNativeGetHttpPort);
        sb.append("/http.flv");
        return StringBuilderCache.release(sb);
    }

    public String getHttpPlayUrl() {
        String strNativeGetIP = nativeGetIP();
        int iNativeGetHttpPort = nativeGetHttpPort(this.myNative);
        if (strNativeGetIP.equals("") || iNativeGetHttpPort == 0 || strNativeGetIP.length() < 4) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://");
        sb.append(strNativeGetIP);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(iNativeGetHttpPort);
        sb.append("/cast_now");
        return StringBuilderCache.release(sb);
    }

    public String getHttpUrl() {
        String strNativeGetIP = nativeGetIP();
        int iNativeGetHttpPort = nativeGetHttpPort(this.myNative);
        if (strNativeGetIP.equals("") || iNativeGetHttpPort == 0 || strNativeGetIP.length() < 4) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://");
        sb.append(strNativeGetIP);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(iNativeGetHttpPort);
        sb.append("/cast");
        return StringBuilderCache.release(sb);
    }

    public String getWebrtcUrl() {
        String strNativeGetIP = nativeGetIP();
        int iNativeGetHttpPort = nativeGetHttpPort(this.myNative);
        if (strNativeGetIP.equals("") || iNativeGetHttpPort == 0 || strNativeGetIP.length() < 4) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://");
        sb.append(strNativeGetIP);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(iNativeGetHttpPort);
        sb.append("/web");
        return StringBuilderCache.release(sb);
    }

    public void startServer() {
        int iNativeStartServer = 0;
        for (int i = 0; i < 20 && nativeGetIP().equals(""); i++) {
            logger(LogLevel.LL_ERROR, "NativeServer", "wifi is not ready, ip is NULL");
            try {
                Thread.sleep(50L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        try {
            iNativeStartServer = (int) nativeStartServer(this.myNative);
        } catch (Exception e2) {
            LogLevel logLevel = LogLevel.LL_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nativeStartServer");
            sb.append(e2);
            logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
        }
        INativeServerListener iNativeServerListener = this.mListener;
        if (iNativeServerListener != null) {
            iNativeServerListener.onStartServer(iNativeStartServer);
        }
    }

    public void stopServer() {
        IMediaRender iMediaRender = this.mMediaRender;
        if (iMediaRender != null) {
            iMediaRender.stopVideoPlayer(this.mPlayerId);
            if (this.mEnableAudioPlay) {
                this.mMediaRender.stopAudioPlayer(this.mPlayerId);
            }
        }
        logger(LogLevel.LL_INFO, "NativeServer", "stopServer");
        try {
            nativeStopServer(this.myNative);
        } catch (Exception e) {
            LogLevel logLevel = LogLevel.LL_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nativeStopServer");
            sb.append(e);
            logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
        }
        INativeServerListener iNativeServerListener = this.mListener;
        if (iNativeServerListener != null) {
            iNativeServerListener.onStopServer();
        }
    }

    private void initMediaRender() {
        try {
            IMediaRender iMediaRender = (IMediaRender) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.render.MediaRender").newInstance();
            this.mMediaRender = iMediaRender;
            iMediaRender.init("VastCast");
            IMediaRender iMediaRender2 = this.mMediaRender;
            MediaParameter mediaParameter = MediaParameter.Render_isActionCamera;
            Boolean bool = Boolean.TRUE;
            iMediaRender2.setParameter(mediaParameter, bool);
            this.mMediaRender.setVideoFrameListener(new IVideoFrameListener() { // from class: com.byted.cast.vcast.server.NativeServer.1
                @Override // com.byted.cast.mediacommon.render.IVideoFrameListener
                public void onError(String str, int i, int i2) {
                    NativeServer nativeServer = NativeServer.this;
                    LogLevel logLevel = LogLevel.LL_ERROR;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mMediaRender.setVideoFrameListener, onError, userId: ");
                    sb.append(str);
                    sb.append(" playerId: ");
                    sb.append(i);
                    sb.append(" errorCode: ");
                    sb.append(i2);
                    nativeServer.logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
                }

                @Override // com.byted.cast.mediacommon.render.IVideoFrameListener
                public void OnVideoSizeChanged(String str, int i, int i2, int i3, int i4) {
                    INativeServerListener iNativeServerListener = NativeServer.this.mListener;
                    if (iNativeServerListener != null) {
                        iNativeServerListener.onVideoSizeChanged(str, i, i2, i3, i4);
                    }
                }
            });
            this.mMediaRender.setAudioFrameListener(new IAudioFrameListener() { // from class: com.byted.cast.vcast.server.NativeServer.2
                @Override // com.byted.cast.mediacommon.render.IAudioFrameListener
                public void onError(String str, int i, int i2) {
                }

                @Override // com.byted.cast.mediacommon.render.IAudioFrameListener
                public void onAudioOutput(String str, int i, byte[] bArr, int i2, int i3, int i4, int i5, long j) {
                    NativeServer nativeServer = NativeServer.this;
                    LogLevel logLevel = LogLevel.LL_DEBUG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAudioOutput, userId: ");
                    sb.append(str);
                    sb.append(" sampleRate: ");
                    sb.append(i2);
                    sb.append(" timestamp_us: ");
                    sb.append(j);
                    nativeServer.logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
                    INativeServerListener iNativeServerListener = NativeServer.this.mListener;
                    if (iNativeServerListener != null) {
                        iNativeServerListener.onAudioOutput(str, i, bArr, i2, i3, i4, i5, j);
                    }
                }
            });
            this.mMediaRender.setParameter(MediaParameter.Render_IsOpenJitterBuffer, bool);
            this.mMediaRender.setParameter(MediaParameter.Render_AudioDecodeWithoutPlay, bool);
            this.mMediaRender.setParameter(MediaParameter.Video_JitterBuffer_Mode, 2);
            this.mMediaRender.setParameter(MediaParameter.Video_JitterBuffer_Delay, Integer.valueOf(this.mVideoJitterBufferDelay));
            LogLevel logLevel = LogLevel.LL_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initMediaRender, mMediaRender.setParameter, mode: 2, vJitterBuffer delay: ");
            sb.append(this.mVideoJitterBufferDelay);
            logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
            this.mMediaRender.setParameter(MediaParameter.Render_context, this.mLogger);
            this.mMediaRender.setParameter(MediaParameter.Render_videoLatencyListener, new ILatencyListener() { // from class: com.byted.cast.vcast.server.NativeServer.3
                @Override // com.byted.cast.mediacommon.render.ILatencyListener
                public void onDecodeIn(String str, int i, long j, long j2) {
                    NativeServer nativeServer = NativeServer.this;
                    LogLevel logLevel2 = LogLevel.LL_DEBUG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mMediaRender Render_videoLatencyListener, onDecodeIn, userId: ");
                    sb2.append(str);
                    sb2.append(" playerId: ");
                    sb2.append(i);
                    sb2.append(" frameIndex: ");
                    sb2.append(j);
                    sb2.append(" pts: ");
                    sb2.append(j2);
                    nativeServer.logger(logLevel2, "NativeServer", StringBuilderCache.release(sb2));
                }

                @Override // com.byted.cast.mediacommon.render.ILatencyListener
                public void onDecoded(String str, int i, long j, long j2) {
                    NativeServer nativeServer = NativeServer.this;
                    LogLevel logLevel2 = LogLevel.LL_DEBUG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mMediaRender Render_videoLatencyListener, onDecoded, userId: ");
                    sb2.append(str);
                    sb2.append(" playerId: ");
                    sb2.append(i);
                    sb2.append(" frameIndex: ");
                    sb2.append(j);
                    sb2.append(" pts: ");
                    sb2.append(j2);
                    nativeServer.logger(logLevel2, "NativeServer", StringBuilderCache.release(sb2));
                }

                @Override // com.byted.cast.mediacommon.render.ILatencyListener
                public void onRenderIn(String str, int i, long j, long j2) {
                    NativeServer nativeServer = NativeServer.this;
                    LogLevel logLevel2 = LogLevel.LL_DEBUG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mMediaRender Render_videoLatencyListener, onRenderIn, userId: ");
                    sb2.append(str);
                    sb2.append(" playerId: ");
                    sb2.append(i);
                    sb2.append(" frameIndex: ");
                    sb2.append(j);
                    sb2.append(" pts: ");
                    sb2.append(j2);
                    nativeServer.logger(logLevel2, "NativeServer", StringBuilderCache.release(sb2));
                }

                @Override // com.byted.cast.mediacommon.render.ILatencyListener
                public void onRendered(String str, int i, long j, long j2) {
                    NativeServer nativeServer = NativeServer.this;
                    LogLevel logLevel2 = LogLevel.LL_DEBUG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mMediaRender Render_videoLatencyListener, onRendered, userId: ");
                    sb2.append(str);
                    sb2.append(" playerId: ");
                    sb2.append(i);
                    sb2.append(" frameIndex: ");
                    sb2.append(j);
                    sb2.append(" pts: ");
                    sb2.append(j2);
                    nativeServer.logger(logLevel2, "NativeServer", StringBuilderCache.release(sb2));
                }
            });
        } catch (Throwable th) {
            LogLevel logLevel2 = LogLevel.LL_ERROR;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initMediaRender: Create MediaRender FAIL ");
            sb2.append(th.toString());
            logger(logLevel2, "NativeServer", StringBuilderCache.release(sb2));
        }
    }

    public String getRtmpUrl() {
        String strNativeGetIP = nativeGetIP();
        int iNativeGetRtmpPort = nativeGetRtmpPort(this.myNative);
        if (strNativeGetIP.equals("") || iNativeGetRtmpPort == 0 || strNativeGetIP.length() < 4) {
            return "";
        }
        if (!this.bIsSink) {
            int iNativeGetHttpPort = nativeGetHttpPort(this.myNative);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rtmp://");
            sb.append(strNativeGetIP);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(iNativeGetRtmpPort);
            sb.append("/live/cast?hport=");
            sb.append(iNativeGetHttpPort);
            sb.append("&hhost=http.flv");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("rtmp://");
        sb2.append(strNativeGetIP);
        sb2.append(Constants.COLON_SEPARATOR);
        sb2.append(iNativeGetRtmpPort);
        String strRelease = StringBuilderCache.release(sb2);
        String strNativeGetAppStreamParam = nativeGetAppStreamParam(this.myNative);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(strNativeGetAppStreamParam);
        String strRelease2 = StringBuilderCache.release(sb3);
        LogLevel logLevel = LogLevel.LL_INFO;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("rtmp originUrl:");
        sb4.append(strRelease2);
        logger(logLevel, "NativeServer", StringBuilderCache.release(sb4));
        String str = this.mAesKey;
        if (str == null) {
            logger(LogLevel.LL_ERROR, "NativeServer", "mAesKey length is null");
            return strRelease2;
        }
        if (str.length() != 44) {
            LogLevel logLevel2 = LogLevel.LL_ERROR;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("mAesKey length is ");
            sb5.append(this.mAesKey.length());
            logger(logLevel2, "NativeServer", StringBuilderCache.release(sb5));
            return strRelease2;
        }
        try {
            return AESUtils.encryptECB(strRelease2, this.mAesKey);
        } catch (Exception e) {
            LogLevel logLevel3 = LogLevel.LL_ERROR;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("catch:  ");
            sb6.append(e);
            logger(logLevel3, "NativeServer", StringBuilderCache.release(sb6));
            return strRelease2;
        }
    }

    public static void setDir(String str) {
        nativeInitDir(str);
    }

    public static void setNetWorkState(int i) {
        nativeSetNetWorkState(i);
    }

    public void setAesKey(String str) {
        this.mAesKey = str;
    }

    public void setIsSink(boolean z) {
        this.bIsSink = z;
    }

    public void setVideoPacketCallback(LocalServer.VideoPacketCallback videoPacketCallback) {
        this.packetCallback = videoPacketCallback;
    }

    public void setAuthorizationState(int i) {
        nativeSetAuthorizationState(this.myNative, i);
    }

    public void setContext(Context context) {
        this.mContext = context;
        nativeSetContext(this.myNative, context);
    }

    public void setDefaultPort(int i) {
        nativeSetDefaultPort(this.myNative, i);
    }

    public void setDeviceSN(String str) {
        nativeSetDeviceSN(this.myNative, str);
    }

    public void setServerMode(int i) {
        nativeSetServerMode(this.myNative, i);
    }

    public void setServerType(int i) {
        nativeSetServerType(this.myNative, i);
    }

    public void setServiceName(String str) {
        nativeSetServerName(this.myNative, str);
    }

    public void setWebDir(String str) {
        nativeSetWebDir(this.myNative, str);
    }

    public class NativeServerThread extends TransmitHandlerThread {
        public CallbackRunnable _d_p;

        public NativeServerThread() {
            super("NativeServerThread", -16);
        }
    }

    public static void timeProfile(String str) {
        nativeTimeProfile(str, Long.toString(System.currentTimeMillis()));
    }

    public boolean onRequestScreenshot(String str) {
        INativeServerListener iNativeServerListener = this.mListener;
        if (iNativeServerListener != null) {
            return iNativeServerListener.onRequestScreenshot(str);
        }
        return false;
    }

    public void setEnableAudioPlay(boolean z) {
        this.mEnableAudioPlay = z;
        if (!z) {
            if (this.mMediaRender == null) {
                initMediaRender();
            }
            this.mMediaRender.setParameter(MediaParameter.Render_useVideoDelay, Boolean.TRUE);
        }
    }

    public void setFps(int i) {
        if (this.mVideoParameter == null) {
            this.mVideoParameter = new VideoParameter();
        }
        VideoParameter videoParameter = this.mVideoParameter;
        videoParameter.fps = i;
        IMediaRender iMediaRender = this.mMediaRender;
        if (iMediaRender != null) {
            iMediaRender.setVideoParameter(this.mPlayerId, videoParameter);
        }
    }

    public void setRecorderStatus(int i) {
        try {
            nativeSetRecorderStatus(this.myNative, i);
        } catch (Exception e) {
            LogLevel logLevel = LogLevel.LL_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nativeSetRecorderStatus");
            sb.append(e);
            logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
        }
    }

    public void setMediaServerStatus(int i) {
        LogLevel logLevel = LogLevel.LL_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMediaServerStatus ");
        sb.append(i);
        logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
        try {
            nativeSetMediaServerStatus(this.myNative, i);
        } catch (Exception e) {
            LogLevel logLevel2 = LogLevel.LL_ERROR;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("nativeSetMediaServerStatus");
            sb2.append(e);
            logger(logLevel2, "NativeServer", StringBuilderCache.release(sb2));
        }
    }

    public void setVideoJitterBufferDelay(int i) {
        this.mVideoJitterBufferDelay = i;
        IMediaRender iMediaRender = this.mMediaRender;
        if (iMediaRender != null) {
            iMediaRender.setParameter(MediaParameter.Video_JitterBuffer_Mode, 2);
            this.mMediaRender.setParameter(MediaParameter.Video_JitterBuffer_Delay, Integer.valueOf(this.mVideoJitterBufferDelay));
            LogLevel logLevel = LogLevel.LL_DEBUG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoJitterBufferDelay, mMediaRender.setParameter, mode: 2, vJitterBuffer delay: ");
            sb.append(this.mVideoJitterBufferDelay);
            logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
        }
    }

    private void dumpFile(byte[] bArr) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(this.mContext, null).getPath());
        sb.append(dump_file_name);
        String strRelease = StringBuilderCache.release(sb);
        LogLevel logLevel = LogLevel.LL_DEBUG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onReceiveVideo, dump H264 file to ");
        sb2.append(strRelease);
        logger(logLevel, "NativeServer", StringBuilderCache.release(sb2));
        try {
            FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(new File(strRelease), true));
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.position(0);
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(byteBufferWrap);
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
        } catch (IOException unused) {
        }
    }

    public static String incrementFileName(String str) {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(.*_)(\\d+)(\\..*)").matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            String strGroup3 = matcher.group(3);
            int i = Integer.parseInt(strGroup2) + 1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("%0");
            sb.append(strGroup2.length());
            sb.append("d");
            String str2 = String.format(StringBuilderCache.release(sb), Integer.valueOf(i));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strGroup);
            sb2.append(str2);
            sb2.append(strGroup3);
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Invalid file name: ");
        sb3.append(str);
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }

    public static List<byte[]> readFrames(File file) throws IOException {
        ArrayList arrayList = new ArrayList();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        try {
            byte[] bArr = new byte[104857600];
            int i = 0;
            while (true) {
                int i2 = bufferedInputStream.read(bArr, i, 104857600 - i);
                if (i2 != -1) {
                    i += i2;
                    for (int iFindNalStart = findNalStart(bArr, 0, i); iFindNalStart >= 0; iFindNalStart = 0) {
                        int iFindNalStart2 = findNalStart(bArr, iFindNalStart + 3, i);
                        if (iFindNalStart2 >= 0) {
                            int i3 = iFindNalStart2 - iFindNalStart;
                            byte[] bArr2 = new byte[i3];
                            System.arraycopy(bArr, iFindNalStart, bArr2, 0, i3);
                            arrayList.add(bArr2);
                            i -= iFindNalStart2;
                            System.arraycopy(bArr, iFindNalStart2, bArr, 0, i);
                        }
                    }
                } else {
                    bufferedInputStream.close();
                    return arrayList;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    bufferedInputStream.close();
                    throw th2;
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                    throw th2;
                }
            }
        }
    }

    public static void timeProfile(String str, String str2) {
        nativeTimeProfile(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCastRequest$5(String str, String str2) {
        INativeServerListener iNativeServerListener = this.mListener;
        if (iNativeServerListener != null) {
            iNativeServerListener.onCastRequest(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onError$3(int i, String str) {
        INativeServerListener iNativeServerListener = this.mListener;
        if (iNativeServerListener != null) {
            iNativeServerListener.onError(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMessage$0(String str, String str2) {
        INativeServerListener iNativeServerListener = this.mListener;
        if (iNativeServerListener != null) {
            iNativeServerListener.onMessage(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMonitor$1(String str, String str2) {
        INativeServerListener iNativeServerListener = this.mListener;
        if (iNativeServerListener != null) {
            iNativeServerListener.onMonitor(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStatistics$8(int i, int i2) {
        INativeServerListener iNativeServerListener = this.mListener;
        if (iNativeServerListener != null) {
            iNativeServerListener.onStatistics(i, i2);
        }
    }

    public void kickOutSource(String str, int i) {
        nativeKickOutSource(this.myNative, str, i);
    }

    public void onStuck(int i, int i2) {
        this.mListener.onStuck(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLogger$2(int i, String str) {
        INativeServerListener iNativeServerListener = this.mListener;
        if (iNativeServerListener != null) {
            iNativeServerListener.onLogger(LogLevel.getLevel(i), str);
        }
    }

    public boolean onCastRequest(final String str, final String str2) {
        this.mNativeServerThreadHandler.post(new Runnable() { // from class: X.1BcZ
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onCastRequest$5(str, str2);
            }
        });
        return true;
    }

    public void onError(final int i, final String str) {
        this.mNativeServerThreadHandler.post(new Runnable() { // from class: X.1BcV
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onError$3(i, str);
            }
        });
    }

    public void onLogger(final int i, final String str) {
        this.mNativeServerThreadHandler.post(new Runnable() { // from class: X.1BcU
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onLogger$2(i, str);
            }
        });
    }

    public void onMessage(final String str, final String str2) {
        this.mNativeServerThreadHandler.post(new Runnable() { // from class: X.1BcT
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onMessage$0(str, str2);
            }
        });
    }

    public void onMonitor(final String str, final String str2) {
        this.mNativeServerThreadHandler.post(new Runnable() { // from class: X.1BcY
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onMonitor$1(str, str2);
            }
        });
    }

    public void onStatistics(final int i, final int i2) {
        this.mNativeServerThreadHandler.post(new Runnable() { // from class: X.1Bca
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onStatistics$8(i, i2);
            }
        });
    }

    public void setResolution(int i, int i2) {
        if (this.mVideoParameter == null) {
            this.mVideoParameter = new VideoParameter();
        }
        VideoParameter videoParameter = this.mVideoParameter;
        videoParameter.width = i;
        videoParameter.height = i2;
        IMediaRender iMediaRender = this.mMediaRender;
        if (iMediaRender != null) {
            iMediaRender.setVideoParameter(this.mPlayerId, videoParameter);
        }
    }

    public NativeServer(INativeServerListener iNativeServerListener, CastLogger castLogger) {
        this.mListener = iNativeServerListener;
        NativeServerThread nativeServerThread = new NativeServerThread();
        this.mNativeServerThread = nativeServerThread;
        ThreadMethodProxy.start(nativeServerThread);
        TransmitHandler transmitHandler = new TransmitHandler(nativeServerThread.getLooper());
        QmiHandler.setName2(transmitHandler, "NativeServer_<init>_mNativeServerThreadHandler");
        this.mNativeServerThreadHandler = transmitHandler;
        this.myNative = createNativeObject();
        this.mLogger = castLogger;
        initMediaRender();
    }

    public void setOutputSurface(String str, Surface surface) {
        logger(LogLevel.LL_INFO, "NativeServer", "setOutputSurface");
        if (this.mMediaRender == null) {
            initMediaRender();
        }
        IMediaRender iMediaRender = this.mMediaRender;
        if (iMediaRender == null) {
            logger(LogLevel.LL_ERROR, "NativeServer", "setOutputSurface, mMediaRender is null.");
        } else {
            iMediaRender.setSurface(this.mPlayerId, surface);
        }
    }

    public static void init_logger(boolean z, LogLevel logLevel, String str) {
        nativeInitLogger(z, logLevel, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCancelRequest$6(String str, long j, long j2) {
        INativeServerListener iNativeServerListener = this.mListener;
        if (iNativeServerListener != null) {
            iNativeServerListener.onCancelRequest(str, j, j2);
        }
    }

    public void logger(LogLevel logLevel, String str, String str2) {
        int iOrdinal = logLevel.ordinal();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Vast_Cast[");
        sb.append(str);
        sb.append("] ");
        sb.append(str2);
        onLogger(iOrdinal, StringBuilderCache.release(sb));
    }

    public static int findNalStart(byte[] bArr, int i, int i2) {
        while (i <= i2 - 4) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 0 && bArr[i + 3] == 1) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public void onCancelRequest(final String str, final long j, final long j2) {
        IMediaRender iMediaRender = this.mMediaRender;
        if (iMediaRender != null) {
            iMediaRender.stopVideoPlayer(this.mPlayerId);
            if (this.mEnableAudioPlay) {
                this.mMediaRender.stopAudioPlayer(this.mPlayerId);
            }
            this.mMediaRender = null;
        }
        this.mNativeServerThreadHandler.post(new Runnable() { // from class: X.1BcW
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onCancelRequest$6(str, j, j2);
            }
        });
        if (this.bDumpH264File) {
            dump_file_name = incrementFileName(dump_file_name);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnected$4(int i, String str, int i2, String str2) {
        INativeServerListener iNativeServerListener = this.mListener;
        if (iNativeServerListener != null) {
            iNativeServerListener.onConnected(i, str, i2, str2);
        }
    }

    public void onConnected(final int i, final String str, final int i2, final String str2) {
        this.mNativeServerThreadHandler.post(new Runnable() { // from class: X.1BcX
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onConnected$4(i, str, i2, str2);
            }
        });
    }

    public void onReceiveAV(String str, CodecId codecId, byte[] bArr, long j) throws IOException {
        LogLevel logLevel = LogLevel.LL_DEBUG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveAV, codecId: ");
        sb.append(codecId);
        sb.append(" timestamp: ");
        sb.append(j);
        logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
        int i = AnonymousClass4.$SwitchMap$com$byted$cast$mediacommon$render$parameters$CodecId[codecId.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            onReceiveAudio(str, codecId, bArr, j);
            return;
        }
        onReceiveVideo(str, codecId, bArr, j);
    }

    public void onReceiveAudio(String str, CodecId codecId, byte[] bArr, long j) {
        if (this.mMediaRender == null) {
            initMediaRender();
        }
        if (!this.mEnableAudioPlay) {
            this.mListener.onReceiveAudio(str, codecId, bArr, j);
            return;
        }
        if (this.mMediaRender.getAudioState(this.mPlayerId) == MediaRenderState.STATE_UNINITIALIZED) {
            LogLevel logLevel = LogLevel.LL_DEBUG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceiveAudio, 1st time, codecId: ");
            sb.append(codecId);
            logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
            if (this.mAudioParameter == null) {
                this.mAudioParameter = new AudioParameter();
            }
            AudioParameter audioParameter = this.mAudioParameter;
            audioParameter.sampleRate = 48000;
            audioParameter.channels = 2;
            audioParameter.codecId = CodecId.AACLC;
            audioParameter.bitWidth = 16;
            this.mMediaRender.setAudioParameter(this.mPlayerId, audioParameter);
            this.mMediaRender.startAudioPlayer(this.mPlayerId);
        }
        IMediaRender iMediaRender = this.mMediaRender;
        if (iMediaRender == null || iMediaRender.getAudioState(this.mPlayerId) != MediaRenderState.STATE_EXECUTING) {
            return;
        }
        LogLevel logLevel2 = LogLevel.LL_DEBUG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onReceiveAudio, audio packet - timestamp: ");
        sb2.append(j);
        sb2.append(" data: ");
        sb2.append(bArr.length);
        sb2.append(" userId: ");
        sb2.append(str);
        logger(logLevel2, "NativeServer", StringBuilderCache.release(sb2));
        this.mMediaRender.sendAudioPacket(this.mPlayerId, bArr, j);
    }

    public void onReceiveVideo(String str, CodecId codecId, byte[] bArr, long j) throws IOException {
        if (this.mMediaRender == null) {
            initMediaRender();
        }
        if (this.mMediaRender.getVideoState(this.mPlayerId) == MediaRenderState.STATE_UNINITIALIZED) {
            LogLevel logLevel = LogLevel.LL_DEBUG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceiveVideo, 1st time, codecId: ");
            sb.append(codecId);
            logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
            if (this.mVideoParameter == null) {
                this.mVideoParameter = new VideoParameter();
            }
            VideoParameter videoParameter = this.mVideoParameter;
            CodecId codecId2 = CodecId.H264;
            if (codecId != codecId2) {
                codecId2 = CodecId.H265;
            }
            videoParameter.codecId = codecId2;
            this.mMediaRender.setVideoParameter(this.mPlayerId, videoParameter);
            this.mMediaRender.startVideoPlayer(this.mPlayerId);
            if (this.bDumpH264File) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(this.mContext, null).getPath());
                sb2.append(dump_file_name);
                File file = new File(StringBuilderCache.release(sb2));
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        }
        if (this.mMediaRender.getVideoState(this.mPlayerId) == MediaRenderState.STATE_EXECUTING) {
            LogLevel logLevel2 = LogLevel.LL_DEBUG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onReceiveVideo, video packet - timestamp: ");
            sb3.append(j);
            sb3.append(" data: ");
            sb3.append(bArr.length);
            sb3.append(" userId: ");
            sb3.append(str);
            logger(logLevel2, "NativeServer", StringBuilderCache.release(sb3));
            this.mMediaRender.sendVideoPacket(this.mPlayerId, bArr, j);
            LocalServer.VideoPacketCallback videoPacketCallback = this.packetCallback;
            if (videoPacketCallback != null) {
                videoPacketCallback.onVideoPacket(bArr);
            }
        }
        if (this.bDumpH264File) {
            dumpFile(bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDisconnected$7(int i, String str, int i2, int i3, String str2) {
        INativeServerListener iNativeServerListener = this.mListener;
        if (iNativeServerListener != null) {
            iNativeServerListener.onDisconnected(i, str, i2, i3, str2);
        }
    }

    public void onDisconnected(final int i, final String str, final int i2, final int i3, final String str2) {
        IMediaRender iMediaRender = this.mMediaRender;
        if (iMediaRender != null) {
            iMediaRender.stopVideoPlayer(this.mPlayerId);
            if (this.mEnableAudioPlay) {
                this.mMediaRender.stopAudioPlayer(this.mPlayerId);
            }
            this.mMediaRender = null;
        }
        this.mNativeServerThreadHandler.post(new Runnable() { // from class: X.1Bcb
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onDisconnected$7(i, str, i2, i3, str2);
            }
        });
    }

    public void setAudioProfile(int i, int i2, int i3, int i4, int i5) {
        LogLevel logLevel = LogLevel.LL_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioProfile codec:");
        sb.append(i);
        sb.append("samplerate:");
        sb.append(i2);
        sb.append("channel");
        sb.append(i3);
        sb.append("bitWidth:");
        sb.append(i4);
        sb.append("bitrate:");
        sb.append(i5);
        logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
        try {
            nativeSetAudioProfile(this.myNative, i, i2, i3, i4, i5);
        } catch (Exception e) {
            LogLevel logLevel2 = LogLevel.LL_ERROR;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("nativeSendData");
            sb2.append(e);
            logger(logLevel2, "NativeServer", StringBuilderCache.release(sb2));
        }
    }

    public void setVideoProfile(int i, int i2, int i3, int i4, int i5) {
        LogLevel logLevel = LogLevel.LL_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoProfile codec:");
        sb.append(i);
        sb.append("width:");
        sb.append(i2);
        sb.append("height");
        sb.append(i3);
        sb.append("frameRate:");
        sb.append(i4);
        sb.append("bitrate:");
        sb.append(i5);
        logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
        try {
            nativeSetVideoProfile(this.myNative, i, i2, i3, i4, i5);
        } catch (Exception e) {
            LogLevel logLevel2 = LogLevel.LL_ERROR;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("nativeSendData");
            sb2.append(e);
            logger(logLevel2, "NativeServer", StringBuilderCache.release(sb2));
        }
    }

    public void sendData(int i, byte[] bArr, long j, long j2, long j3, long j4) {
        try {
            nativeSendData(this.myNative, i, bArr, j, j2, j3, j4);
        } catch (Exception e) {
            LogLevel logLevel = LogLevel.LL_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nativeSendData");
            sb.append(e);
            logger(logLevel, "NativeServer", StringBuilderCache.release(sb));
        }
    }
}
