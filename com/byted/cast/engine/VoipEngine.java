package com.byted.cast.engine;

import android.content.Context;
import android.util.Pair;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.api.ILibraryLoader;
import com.byted.cast.common.api.ILogger;
import com.byted.cast.mediacommon.MediaSetting;
import com.byted.cast.sdk.RTCAudioProfile;
import com.byted.cast.sdk.RTCEngine;
import com.byted.cast.sdk.RTCMediaKind;
import com.byted.cast.sdk.RTCScreenProfile;
import com.byted.cast.sdk.RTCSetting;
import com.byted.cast.sdk.RTCVideoProfile;
import com.byted.cast.sdk.render.video.IVideoFrameListener;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class VoipEngine implements IVideoFrameListener {
    public static boolean bLibraryLoaded;
    public static final RTCEngine.ConnectState[] mConnectStates = {RTCEngine.ConnectState.CLOSE, RTCEngine.ConnectState.CONNECTING, RTCEngine.ConnectState.CONNECTED, RTCEngine.ConnectState.CONNECT_FAILED, RTCEngine.ConnectState.DISCONNECTED, RTCEngine.ConnectState.RECONNECTING, RTCEngine.ConnectState.RECONNECTED, RTCEngine.ConnectState.RECONNECT_FAILED, RTCEngine.ConnectState.ERROR};
    public static ILibraryLoader sLibraryLoader;
    public ContextManager.CastContext mCastContext;
    public CastLogger mLogger;
    public OnVoipEngineListener mOnVoipEngineListener;
    public long mVoipContext = -1;
    public List<OnVoipStreamEventListener> mVoipStreamEventListeners = new ArrayList();
    public List<VoipVideoRender> mVideoRenders = new ArrayList();
    public HashMap<Pair<String, RTCMediaKind>, Integer> mPublished = new HashMap<>();

    public interface OnVoipEngineListener {
        void onAudioFrame(String str, RTCSetting.ACODEC_ID acodec_id, byte[] bArr, long j);

        void onAudioPcm(String str, byte[] bArr, long j);

        void onAudioSetVolume(String str, float f, float f2);

        void onCancelRequest(String str);

        void onCancelSuccess();

        void onCastControl(int i, int i2);

        void onCastPause(RTCMediaKind rTCMediaKind);

        boolean onCastRequest(String str, String str2);

        void onCastResume(RTCMediaKind rTCMediaKind);

        void onCastSuccess();

        void onConnect(String str, String str2);

        void onConnectStateChanged(RTCEngine.ConnectState connectState);

        void onConnectSuccess(int i, int i2, int i3);

        void onDisconnect(RTCEngine.ExitReason exitReason, String str);

        void onDisconnect(String str, RTCEngine.ExitReason exitReason, String str2);

        void onError(int i, String str);

        void onIdrRequest(RTCMediaKind rTCMediaKind);

        void onLogMonitor(String str, String[][] strArr);

        void onMonitorEvent(String str, String str2);

        void onNotifyLatency(String str, Long l, HashMap<String, Long> map);

        void onRecvMetaData(String str);

        void onRecvMetaData(String str, String str2);

        void onSetbitrateRequest(RTCMediaKind rTCMediaKind, int i);

        void onSinkLatencyStat(String str, String str2);

        void onSinkStuckStat(String str, String str2);

        void onStat(String str);

        void onStuckStat(String str);

        void onUpdateRtt(int i);

        void onVideoFrame(String str, RTCMediaKind rTCMediaKind, int i, int i2, int i3, boolean z);

        void onVideoFrame(String str, RTCSetting.VCODEC_ID vcodec_id, byte[] bArr, long j);

        void onVideoSizeChanged(String str, int i, int i2);
    }

    /* loaded from: classes30.dex */
    public interface OnVoipStreamEventListener {
        void onStreamPublished(String str, RTCMediaKind rTCMediaKind, int i);

        void onStreamSubscribed(String str, RTCMediaKind rTCMediaKind);

        void onStreamUnpublished(String str, RTCMediaKind rTCMediaKind);

        void onStreamUnsubscribed(String str, RTCMediaKind rTCMediaKind);
    }

    private native long create(String str, String str2);

    private native void decodeInput(long j, String str, long j2);

    private native void decodeOutput(long j, String str, long j2);

    public static native void deinit(String str);

    private native void destroy(String str, long j);

    public static native void dumpMediaData(long j, int i, int i2);

    private native int getAudioData(long j, byte[] bArr, int i, int i2);

    private native String getStatistics(long j);

    public static native void init(String str, String str2);

    private native void inputAudioData(long j, byte[] bArr, int i, int i2, long j2);

    private native void inputScreenData(long j, byte[] bArr, int i, int i2, int i3, int i4, long j2, int i5, int i6);

    private native void inputVideoData(long j, byte[] bArr, int i, int i2, int i3, int i4, boolean z);

    private native void kickOutSource(long j, String str);

    public static native void nativeSetFileLogEnabled(String str, boolean z);

    public static native void nativeSetLogLevel(String str, int i);

    private native void notifyDeviceEvent(long j, int i, Object obj, Object obj2, Object obj3);

    private native void renderFrame(long j, String str, long j2);

    private native void sendMetaDataTo(long j, String str, String str2);

    private native void setAudioDropPolicyByMs(long j, int i, int i2);

    private native void setAudioMaxDelayByMs(long j, int i);

    private native void setAudioVolume(long j, float f, float f2);

    private native void setPinCode(long j, String str);

    public static int transLogLevelToNative(int i) {
        if (i == 2) {
            return 4;
        }
        if (i == 3) {
            return 3;
        }
        if (i == 5) {
            return 1;
        }
        if (i != 6) {
            return i != 7 ? 2 : -1;
        }
        return 0;
    }

    public native void addVideoRender(long j, long j2);

    public native void castCancel(long j);

    public native void castRequest(long j);

    public native void connect(long j, String str, int i, String str2, String str3);

    public native void disconnect(long j);

    public native void removeVideoRender(long j, long j2);

    public native void sendMetaData(long j, String str);

    public native void setCastToken(long j, String str);

    public native void setMediaProfile(long j, int i, String str);

    public native void setTransType(long j, int i, int i2);

    public native void setVideoSurface(long j, String str, Surface surface);

    private void onCancelSuccess() {
        this.mLogger.i("VoipEngine", "onCancelSuccess");
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onCancelSuccess();
        }
    }

    private void onCastSuccess() {
        this.mLogger.i("VoipEngine", "onCastSuccess ");
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onCastSuccess();
        }
    }

    public void castCancel() {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "castCancel voip engine not inited !");
        } else {
            this.mLogger.i("VoipEngine", "CastCancel");
            castCancel(this.mVoipContext);
        }
    }

    public void castRequest() {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "castRequest voip engine not inited !");
        } else {
            this.mLogger.i("VoipEngine", "CastRequest");
            castRequest(this.mVoipContext);
        }
    }

    public void disconnect() {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "disconnect voip engine not inited !");
        } else {
            this.mLogger.i("VoipEngine", "disconnect");
            disconnect(this.mVoipContext);
        }
    }

    public String getStatistics() {
        long j = this.mVoipContext;
        if (j == -1) {
            this.mLogger.w("VoipEngine", "voip engine not inited!");
            return "";
        }
        return getStatistics(j);
    }

    public void destroy() {
        String contextId;
        this.mLogger.i("VoipEngine", "destroy");
        if (!bLibraryLoaded) {
            this.mLogger.e("VoipEngine", "destroy: library not loaded");
            this.mVoipContext = -1L;
        } else if (this.mVoipContext != -1) {
            ContextManager.CastContext castContext = this.mCastContext;
            if (castContext != null) {
                contextId = castContext.getContextId();
            } else {
                contextId = "bytelink_sink";
            }
            this.mLogger.i("VoipEngine", "real destroy");
            destroy(contextId, this.mVoipContext);
            this.mVoipContext = -1L;
        }
        this.mVideoRenders.clear();
        this.mVoipStreamEventListeners.clear();
    }

    public static class DeviceParams {

        /* renamed from: app, reason: collision with root package name */
        public String f5227app;
        public String appPackage;
        public String appVersion;
        public String cpuType;
        public String deviceId;
        public String deviceModel;
        public int fps;
        public int height;
        public String os;
        public String osVersion;
        public String sdkVersion;
        public String timeZone;
        public int width;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DeviceParams{deviceId='");
            sb.append(this.deviceId);
            sb.append('\'');
            sb.append(", sdkVersion='");
            sb.append(this.sdkVersion);
            sb.append('\'');
            sb.append(", app='");
            sb.append(this.f5227app);
            sb.append('\'');
            sb.append(", appVersion='");
            sb.append(this.appVersion);
            sb.append('\'');
            sb.append(", appPackage='");
            sb.append(this.appPackage);
            sb.append('\'');
            sb.append(", os='");
            sb.append(this.os);
            sb.append('\'');
            sb.append(", osVersion='");
            sb.append(this.osVersion);
            sb.append('\'');
            sb.append(", deviceModel='");
            sb.append(this.deviceModel);
            sb.append('\'');
            sb.append(", cpuType='");
            sb.append(this.cpuType);
            sb.append('\'');
            sb.append(", timeZone='");
            sb.append(this.timeZone);
            sb.append('\'');
            sb.append(", width=");
            sb.append(this.width);
            sb.append(", height=");
            sb.append(this.height);
            sb.append(", fps=");
            sb.append(this.fps);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public void setOnVoipEngineListener(OnVoipEngineListener onVoipEngineListener) {
        this.mOnVoipEngineListener = onVoipEngineListener;
    }

    private void onStat(String str) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onStat(str);
        }
    }

    private void onStuckStat(String str) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onStuckStat(str);
        }
    }

    private void onUpdateRtt(int i) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onUpdateRtt(i);
        }
    }

    public void removeOnVoipStreamEventListener(OnVoipStreamEventListener onVoipStreamEventListener) {
        this.mVoipStreamEventListeners.remove(onVoipStreamEventListener);
    }

    public static boolean loadLibrary(String str) {
        ILibraryLoader iLibraryLoader = sLibraryLoader;
        try {
            if (iLibraryLoader != null) {
                return iLibraryLoader.loadLibrary(str);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private void onCastPause(int i) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onCastPause(RTCMediaKind.valueOf(i));
        }
    }

    private void onCastResume(int i) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onCastResume(RTCMediaKind.valueOf(i));
        }
    }

    private void onIdrRequest(int i) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onIdrRequest(RTCMediaKind.valueOf(i));
        }
    }

    public void setAudioMaxDelayByMs(int i) {
        long j = this.mVoipContext;
        if (j == -1) {
            return;
        }
        setAudioMaxDelayByMs(j, i);
    }

    private void onCancelRequest(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCancelRequest: ");
        sb.append(str);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onCancelRequest(str);
        }
    }

    private void onRecvMetaData(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecvMetaData: ");
        sb.append(str);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onRecvMetaData(str);
        }
    }

    public void addVideoRender(VoipVideoRender voipVideoRender) {
        long j = this.mVoipContext;
        if (j == -1) {
            this.mVideoRenders.add(voipVideoRender);
        } else {
            addVideoRender(j, voipVideoRender.getRenderContext());
        }
    }

    public void removeVideoRender(VoipVideoRender voipVideoRender) {
        long j = this.mVoipContext;
        if (j == -1) {
            this.mVideoRenders.remove(voipVideoRender);
        } else {
            removeVideoRender(j, voipVideoRender.getRenderContext());
        }
    }

    public void setCastToken(String str) {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "setCastToken voip engine not inited !");
        } else {
            this.mLogger.i("VoipEngine", "setCastToken");
            setCastToken(this.mVoipContext, str);
        }
    }

    public VoipEngine(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
    }

    public static synchronized void deinitialize(ContextManager.CastContext castContext) {
        String contextId;
        ContextManager.getLogger(castContext).i("VoipEngine", "deinitialize");
        if (!bLibraryLoaded) {
            ContextManager.getLogger(castContext).i("VoipEngine", "deinitialize: library not loaded");
            return;
        }
        if (castContext == null) {
            contextId = "bytelink_sink";
        } else {
            contextId = castContext.getContextId();
        }
        deinit(contextId);
    }

    private void onConnectStateChanged(int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConnectStateChanged: ");
        sb.append(i);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null && i >= 0) {
            RTCEngine.ConnectState[] connectStateArr = mConnectStates;
            if (i < connectStateArr.length) {
                onVoipEngineListener.onConnectStateChanged(connectStateArr[i]);
            }
        }
    }

    public void addOnVoipStreamEventListener(OnVoipStreamEventListener onVoipStreamEventListener) {
        this.mVoipStreamEventListeners.add(onVoipStreamEventListener);
        for (Map.Entry<Pair<String, RTCMediaKind>, Integer> entry : this.mPublished.entrySet()) {
            onVoipStreamEventListener.onStreamPublished((String) entry.getKey().first, (RTCMediaKind) entry.getKey().second, entry.getValue().intValue());
        }
    }

    public void kickOutSource(String str) {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "kickOutSource voip engine not inited !");
            return;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KickOutSource: ");
        sb.append(str);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        kickOutSource(this.mVoipContext, str);
    }

    public void sendMetaData(String str) {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "sendMetaData voip engine not inited !");
        } else {
            this.mLogger.i("VoipEngine", "sendMetaData");
            sendMetaData(this.mVoipContext, str);
        }
    }

    public void setAudioProfile(RTCAudioProfile rTCAudioProfile) throws JSONException {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "setAudioProfile, voip engine not inited !");
            return;
        }
        String strCreateAudioProfile = createAudioProfile(rTCAudioProfile);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioProfile: ");
        sb.append(strCreateAudioProfile);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        setMediaProfile(this.mVoipContext, RTCMediaKind.AUDIO.value(), strCreateAudioProfile);
    }

    public void setPinCode(String str) {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "setPinCode voip engine not inited !");
            return;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetPinCode: ");
        sb.append(str);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        setPinCode(this.mVoipContext, str);
    }

    public void setScreenProfile(RTCScreenProfile rTCScreenProfile) throws JSONException {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "setScreenProfile voip engine not inited !");
            return;
        }
        String strCreateScreenProfile = createScreenProfile(rTCScreenProfile);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setScreenProfile: ");
        sb.append(strCreateScreenProfile);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        setMediaProfile(this.mVoipContext, RTCMediaKind.SCREEN.value(), strCreateScreenProfile);
    }

    public void setVideoProfile(RTCVideoProfile rTCVideoProfile) throws JSONException {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "setVideoProfile voip engine not inited !");
            return;
        }
        String strCreateVideoProfile = createVideoProfile(rTCVideoProfile);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoProfile: ");
        sb.append(strCreateVideoProfile);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        setMediaProfile(this.mVoipContext, RTCMediaKind.VIDEO.value(), strCreateVideoProfile);
    }

    private String createAudioProfile(RTCAudioProfile rTCAudioProfile) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Capturesamplerate", rTCAudioProfile.getRecordSampleRate());
            jSONObject.put("Playbacksamplerate", rTCAudioProfile.getPlaySampleRate());
            jSONObject.put("bitrate", rTCAudioProfile.getBitrate());
            jSONObject.put("maxBitrate", rTCAudioProfile.getMaxBitrate());
            jSONObject.put("echoDetectionEnable", rTCAudioProfile.isEchoDetectionEnabled());
            jSONObject.put("aec", rTCAudioProfile.getAECType().ordinal());
            jSONObject.put("anc", rTCAudioProfile.getANCType().ordinal());
            jSONObject.put("agc", rTCAudioProfile.getAGCType().ordinal());
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            this.mLogger.e("VoipEngine", e.getMessage());
            return null;
        }
    }

    public static JSONObject createDeviceParams(DeviceParams deviceParams) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deviceId", deviceParams.deviceId);
            jSONObject.put("sdkVersion", deviceParams.sdkVersion);
            jSONObject.put("app", deviceParams.f5227app);
            jSONObject.put("appVersion", deviceParams.appVersion);
            jSONObject.put("appPackage", deviceParams.appPackage);
            jSONObject.put("os", deviceParams.os);
            jSONObject.put("osVersion", deviceParams.osVersion);
            jSONObject.put("deviceModel", deviceParams.deviceModel);
            jSONObject.put("cpuType", deviceParams.cpuType);
            jSONObject.put("timeZone", deviceParams.timeZone);
            jSONObject.put("width", deviceParams.width);
            jSONObject.put("height", deviceParams.height);
            jSONObject.put("fps", deviceParams.fps);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static String createEngineProfile(RTCSetting rTCSetting) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("decodeType", rTCSetting.getDecodeType().ordinal());
            jSONObject.put("streamType", rTCSetting.getStreamType().ordinal());
            jSONObject.put("avsyncType", rTCSetting.getAVSyncType().ordinal());
            jSONObject.put("audioTransType", rTCSetting.getAudioTransType().ordinal());
            jSONObject.put("videoTransType", rTCSetting.getVideoTransType().ordinal());
            jSONObject.put("bEnableAudioCallback", rTCSetting.isbEnableAudioCallback());
            jSONObject.put("bEnableAudioMixer", rTCSetting.isbEnableAudioMixer());
            jSONObject.put("latencyMs", rTCSetting.getLatencyMs());
            jSONObject.put("bDecodedByUser", rTCSetting.isDecodedByUser());
            jSONObject.put("bEnableVideoNativeDecode", rTCSetting.isEnableVideoNativeDecode());
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException unused) {
            return null;
        }
    }

    private String createScreenProfile(RTCScreenProfile rTCScreenProfile) throws JSONException {
        int iOrdinal;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("codecId", rTCScreenProfile.getCodecId().ordinal());
            jSONObject.put("bitrate", rTCScreenProfile.getBitrate());
            jSONObject.put("maxBitrate", rTCScreenProfile.getMaxBitrate());
            if (rTCScreenProfile.getBitrateMode() == null) {
                iOrdinal = 0;
            } else {
                iOrdinal = rTCScreenProfile.getBitrateMode().ordinal();
            }
            jSONObject.put("bitrateMode", iOrdinal);
            jSONObject.put("width", rTCScreenProfile.getWidth());
            jSONObject.put("height", rTCScreenProfile.getHeight());
            jSONObject.put("fps", rTCScreenProfile.getFps());
            jSONObject.put("scc", rTCScreenProfile.getSccType().ordinal());
            jSONObject.put("fixedResolution", rTCScreenProfile.isFixedResolution());
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            this.mLogger.e("VoipEngine", e.getMessage());
            return null;
        }
    }

    private String createVideoProfile(RTCVideoProfile rTCVideoProfile) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("codecId", rTCVideoProfile.getCodecId().ordinal());
            jSONObject.put("bitrate", rTCVideoProfile.getBitrate());
            jSONObject.put("maxBitrate", rTCVideoProfile.getMaxBitrate());
            jSONObject.put("bitrateMode", rTCVideoProfile.getBitrateMode().ordinal());
            jSONObject.put("ltr", rTCVideoProfile.isLtrEnabled());
            jSONObject.put("layers", rTCVideoProfile.getLayers());
            jSONObject.put("fixedResolution", rTCVideoProfile.isFixedResolution());
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            this.mLogger.e("VoipEngine", e.getMessage());
            return null;
        }
    }

    public static boolean loadLibrary(ContextManager.CastContext castContext) {
        if (bLibraryLoaded) {
            ContextManager.getLogger(castContext).i("VoipEngine", "loadLibrary: Already loaded");
            return true;
        }
        if (!loadLibrary("bat")) {
            ContextManager.getLogger(castContext).i("VoipEngine", "loadLibrary: bat failed");
            return false;
        }
        if (!loadLibrary("voip")) {
            ContextManager.getLogger(castContext).i("VoipEngine", "loadLibrary: voip failed");
            return false;
        }
        if (!loadLibrary("bytelink")) {
            ContextManager.getLogger(castContext).i("VoipEngine", "loadLibrary: bytelink failed");
            return false;
        }
        ContextManager.getLogger(castContext).i("VoipEngine", "loadLibrary: success");
        bLibraryLoaded = true;
        return true;
    }

    public boolean create(RTCSetting rTCSetting) throws JSONException {
        String contextId;
        if (!bLibraryLoaded) {
            this.mLogger.e("VoipEngine", "create: library not loaded");
            this.mVoipContext = -1L;
            return false;
        }
        if (this.mVoipContext != -1) {
            this.mLogger.w("VoipEngine", "already created");
            return false;
        }
        String strCreateEngineProfile = createEngineProfile(rTCSetting);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create: ");
        sb.append(strCreateEngineProfile);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        ContextManager.CastContext castContext = this.mCastContext;
        if (castContext != null) {
            contextId = castContext.getContextId();
        } else {
            contextId = "bytelink_sink";
        }
        this.mVoipContext = create(contextId, strCreateEngineProfile);
        Iterator<VoipVideoRender> it = this.mVideoRenders.iterator();
        while (it.hasNext()) {
            addVideoRender(this.mVoipContext, it.next().getRenderContext());
        }
        return true;
    }

    private void onCastControl(int i, int i2) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onCastControl(i, i2);
        }
    }

    private void onLogMonitor(String str, String[][] strArr) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onLogMonitor(str, strArr);
        }
    }

    private void onSinkLatencyStat(String str, String str2) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onSinkLatencyStat(str, str2);
        }
    }

    private void onSinkStuckStat(String str, String str2) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onSinkStuckStat(str, str2);
        }
    }

    private void onSetbitrateRequest(int i, int i2) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onSetbitrateRequest(RTCMediaKind.valueOf(i), i2);
        }
    }

    public void setAudioDropPolicyByMs(int i, int i2) {
        long j = this.mVoipContext;
        if (j == -1) {
            return;
        }
        setAudioDropPolicyByMs(j, i, i2);
    }

    private void onConnect(String str, String str2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConnect: ");
        sb.append(str);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onConnect(str, str2);
        }
    }

    public static void setLibraryLoader(ContextManager.CastContext castContext, ILibraryLoader iLibraryLoader) {
        CastLogger logger = ContextManager.getLogger(castContext);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLibraryLoader:");
        sb.append(iLibraryLoader);
        logger.i("VoipEngine", StringBuilderCache.release(sb));
        sLibraryLoader = iLibraryLoader;
        loadLibrary(castContext);
    }

    @Override // com.byted.cast.sdk.render.video.IVideoFrameListener
    public void onDecodeIn(String str, long j) {
        long j2 = this.mVoipContext;
        if (j2 == -1) {
            this.mLogger.v("VoipEngine", "onDecodeIn voip engine not inited !");
        } else {
            decodeInput(j2, str, j);
        }
    }

    @Override // com.byted.cast.sdk.render.video.IVideoFrameListener
    public void onDecoded(String str, long j) {
        long j2 = this.mVoipContext;
        if (j2 == -1) {
            this.mLogger.v("VoipEngine", "onDecoded voip engine not inited !");
        } else {
            decodeOutput(j2, str, j);
        }
    }

    @Override // com.byted.cast.sdk.render.video.IVideoFrameListener
    public void onRendered(String str, long j) {
        long j2 = this.mVoipContext;
        if (j2 == -1) {
            this.mLogger.v("VoipEngine", "onRendered voip engine not inited !");
        } else {
            renderFrame(j2, str, j);
        }
    }

    public void sendMetaData(String str, String str2) {
        long j = this.mVoipContext;
        if (j == -1) {
            this.mLogger.v("VoipEngine", "sendMetaData voip engine not inited !");
        } else {
            sendMetaDataTo(j, str, str2);
        }
    }

    public void setAudioVolume(float f, float f2) {
        long j = this.mVoipContext;
        if (j == -1) {
            this.mLogger.v("VoipEngine", "setAudioVolume voip engine not inited !");
        } else {
            setAudioVolume(j, f, f2);
        }
    }

    private boolean onCastRequest(String str, String str2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCastRequest: ");
        sb.append(str);
        sb.append(" token ");
        sb.append(str2);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            return onVoipEngineListener.onCastRequest(str, str2);
        }
        return true;
    }

    private void onDisconnect(int i, String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDisconnect: ");
        sb.append(str);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onDisconnect(RTCEngine.valueOf(i), str);
        }
    }

    private void onError(int i, String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError: ");
        sb.append(i);
        sb.append(", ");
        sb.append(str);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onError(i, str);
        }
    }

    private void onMonitorEvent(String str, String str2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMonitorEvent, eventType:");
        sb.append(str);
        sb.append(", eventContent:");
        sb.append(str2);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onMonitorEvent(str, str2);
        }
    }

    private void onRecvMetaData(String str, String str2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecvMetaData: ");
        sb.append(str2);
        sb.append(" from:");
        sb.append(str);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onRecvMetaData(str, str2);
        }
    }

    public static void setFileLogEnabled(ContextManager.CastContext castContext, boolean z) {
        String contextId;
        CastLogger logger = ContextManager.getLogger(castContext);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFileLogEnabled:");
        sb.append(z);
        logger.i("VoipEngine", StringBuilderCache.release(sb));
        if (!loadLibrary(castContext)) {
            ContextManager.getLogger(castContext).w("VoipEngine", "setFileLogEnabled, loadLibrary failed!");
            return;
        }
        if (castContext != null) {
            contextId = castContext.getContextId();
        } else {
            contextId = "bytelink_sink";
        }
        nativeSetFileLogEnabled(contextId, z);
    }

    public static boolean setLogLevel(ContextManager.CastContext castContext, int i) {
        String contextId;
        CastLogger logger = ContextManager.getLogger(castContext);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLogLevel: ");
        sb.append(i);
        logger.i("VoipEngine", StringBuilderCache.release(sb));
        if (!loadLibrary(castContext)) {
            ContextManager.getLogger(castContext).w("VoipEngine", "setLogLevel, loadLibrary failed!");
            return false;
        }
        if (castContext != null) {
            contextId = castContext.getContextId();
        } else {
            contextId = "bytelink_sink";
        }
        nativeSetLogLevel(contextId, transLogLevelToNative(i));
        return true;
    }

    public static void setLogger(ContextManager.CastContext castContext, ILogger iLogger) {
        ContextManager.getLogger(castContext).setLogger(iLogger);
        CastLogger logger = ContextManager.getLogger(castContext);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLogger:");
        sb.append(iLogger);
        logger.i("VoipEngine", StringBuilderCache.release(sb));
    }

    public void dumpMediaData(int i, int i2) {
        if (this.mVoipContext == -1) {
            this.mLogger.w("VoipEngine", "voip engine not inited!");
            return;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dumpMediaData: ");
        sb.append(i2);
        sb.append("s");
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        dumpMediaData(this.mVoipContext, i, i2);
    }

    public void setVideoSurface(String str, Surface surface) {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "setVideoSurface voip engine not inited !");
            return;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoSurface: ");
        sb.append(surface);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        setVideoSurface(this.mVoipContext, str, surface);
    }

    public void setTransType(RTCSetting.TRANS_TYPE trans_type, RTCSetting.TRANS_TYPE trans_type2) {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "setTransType voip engine not inited !");
            return;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTransType audio: ");
        sb.append(trans_type.toString());
        sb.append(" video: ");
        sb.append(trans_type2.toString());
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        setTransType(this.mVoipContext, trans_type.ordinal(), trans_type2.ordinal());
    }

    private void onAudioPcm(String str, byte[] bArr, long j) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onAudioPcm(str, bArr, j);
        }
    }

    private void onVideoSizeChanged(String str, int i, int i2) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onVideoSizeChanged(str, i, i2);
        }
    }

    private void onNotifyLatency(String str, long j, HashMap<String, Long> map) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onNotifyLatency(str, Long.valueOf(j), map);
        }
    }

    private void onConnectSuccess(int i, int i2, int i3) {
        this.mLogger.i("VoipEngine", "onConnectSuccess ");
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onConnectSuccess(i, i2, i3);
        }
    }

    public int readRemoteAudioFrame(byte[] bArr, int i, int i2) {
        long j = this.mVoipContext;
        if (j == -1) {
            this.mLogger.v("VoipEngine", "readRemoteAudioFrame voip engine not inited !");
            return -1;
        }
        return getAudioData(j, bArr, i, i2);
    }

    private void onAudioSetVolume(String str, float f, float f2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioSetVolume: ratio=");
        sb.append(f);
        sb.append(" volume=");
        sb.append(f2);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onAudioSetVolume(str, f, f2);
        }
    }

    private void onDisconnect(String str, int i, String str2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDisconnect: ");
        sb.append(str);
        sb.append(" ");
        sb.append(str2);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onDisconnect(str, RTCEngine.valueOf(i), str2);
        }
    }

    private void onAudioFrame(String str, int i, byte[] bArr, long j) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onAudioFrame(str, RTCSetting.valueOfAudio(i), bArr, j);
        }
    }

    private void onVideoFrame(String str, int i, byte[] bArr, long j) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onVideoFrame(str, RTCSetting.valueOfVideo(i), bArr, j);
        }
    }

    public void inputAudioFrame(byte[] bArr, int i, MediaSetting.ACODEC_ID acodec_id, long j) {
        long j2 = this.mVoipContext;
        if (j2 == -1) {
            this.mLogger.v("VoipEngine", "inputAudioFrame voip engine not inited !");
        } else {
            inputAudioData(j2, bArr, i, acodec_id.ordinal(), j);
        }
    }

    public void connect(String str, int i, String str2, String str3) {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "connect voip engine not inited !");
            return;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("connect: ");
        sb.append(str);
        sb.append(" : ");
        sb.append(i);
        castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        connect(this.mVoipContext, str, i, str2, str3);
    }

    public void notifyDeviceEvent(int i, Object obj, Object obj2, Object obj3) {
        if (this.mVoipContext == -1) {
            return;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyDeviceEvent: ");
        sb.append(i);
        castLogger.v("VoipEngine", StringBuilderCache.release(sb));
        notifyDeviceEvent(this.mVoipContext, i, obj, obj2, obj3);
    }

    private void onVideoEvent(String str, int i, int i2, int i3, int i4, boolean z) {
        OnVoipEngineListener onVoipEngineListener = this.mOnVoipEngineListener;
        if (onVoipEngineListener != null) {
            onVoipEngineListener.onVideoFrame(str, RTCMediaKind.valueOf(i), i2, i3, i4, z);
        }
    }

    public void inputVideoFrame(byte[] bArr, int i, int i2, MediaSetting.VideoFormat videoFormat, int i3, boolean z) {
        long j = this.mVoipContext;
        if (j == -1) {
            this.mLogger.v("VoipEngine", "inputVideoFrame voip engine not inited !");
        } else {
            inputVideoData(j, bArr, i, i2, videoFormat.ordinal(), i3, z);
        }
    }

    public static void initialize(Context context, ContextManager.CastContext castContext, RTCEngine.RuntimeEnv runtimeEnv, DeviceParams deviceParams, String str, int i, boolean z) {
        initialize(context, castContext, runtimeEnv, deviceParams, str, "", i, z);
    }

    public static String createSystemProfile(RTCEngine.RuntimeEnv runtimeEnv, DeviceParams deviceParams, String str, String str2, String str3, int i, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("env", runtimeEnv.ordinal());
            jSONObject.put("device", createDeviceParams(deviceParams));
            jSONObject.put("documentPath", str);
            jSONObject.put("mediaServerAddr", "");
            jSONObject.put("castSourceOnly", z);
            jSONObject.put("name", str2);
            jSONObject.put("localPort", i);
            jSONObject.put("localIP", str3);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static synchronized void initialize(Context context, ContextManager.CastContext castContext, RTCEngine.RuntimeEnv runtimeEnv, DeviceParams deviceParams, String str, String str2, int i, boolean z) {
        String contextId;
        if (!loadLibrary(castContext)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null));
        sb.append("/bytelink/");
        String strCreateSystemProfile = createSystemProfile(runtimeEnv, deviceParams, StringBuilderCache.release(sb), str, str2, i, z);
        CastLogger logger = ContextManager.getLogger(castContext);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initialize: profile = ");
        sb2.append(strCreateSystemProfile);
        logger.i("VoipEngine", StringBuilderCache.release(sb2));
        if (castContext == null) {
            contextId = "bytelink_sink";
        } else {
            contextId = castContext.getContextId();
        }
        init(contextId, strCreateSystemProfile);
    }

    public void inputScreenFrame(byte[] bArr, int i, int i2, int i3, MediaSetting.VideoFormat videoFormat, long j, int i4, int i5) {
        if (this.mVoipContext == -1) {
            this.mLogger.v("VoipEngine", "inputScreenFrame voip engine not inited !");
            return;
        }
        if (i5 == 1) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inputScreenFrame: ");
            sb.append(i2);
            sb.append("x");
            sb.append(i3);
            sb.append(", format = ");
            sb.append(videoFormat);
            sb.append(", rotation = ");
            sb.append(i4);
            sb.append(", timestamp:");
            sb.append(j);
            castLogger.i("VoipEngine", StringBuilderCache.release(sb));
        }
        inputScreenData(this.mVoipContext, bArr, i, i2, i3, videoFormat.ordinal(), j, i4, i5);
    }
}
