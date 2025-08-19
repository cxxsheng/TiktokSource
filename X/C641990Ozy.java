package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.livelinksdk.livertc.RTCChannelState;
import com.bytedance.android.livelinksdk.livertc.RTCEngineProxy;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCEngineEx;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCRoomImpl;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.VideoEncoderConfig;
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.data.MuteState;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.loader.RTCNativeLibraryLoaderImpl;
import com.ss.bytertc.engine.type.RoomProfile;
import com.ss.bytertc.engine.utils.LogUtil;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ozy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C641990Ozy implements InterfaceC641790Oze {
    public int LIZ;
    public VideoEncoderConfig LIZIZ;
    public VideoEncoderConfig LIZJ;
    public VideoEncoderConfig LIZLLL;
    public C641780Ozd LJ;
    public final ScheduledExecutorService LJFF;
    public TransmitThread LJI;
    public final RTCChannelState LJII;
    public MuteState LJIIIIZZ;
    public MuteState LJIIIZ;
    public final C642770P2y LJIIJ;
    public C643340P5d LJIIJJI;
    public final Context LJIIL;
    public C0P00 LJIILIIL;
    public final String LJIILJJIL;
    public final RTCEngineProxy LJIILL;
    public final RTCEngineEx LJIILLIIL;
    public C640610Oxk LJIIZILJ;
    public RTCRoomImpl LJIJ;
    public ByteBuffer LJIJI;
    public final boolean LJIJJ;
    public final boolean LJIJJLI;
    public final Config LJIL;

    public final RTCEngineProxy LJIIIIZZ() {
        RTCEngineProxy rTCEngineProxy = this.LJIILL;
        if (rTCEngineProxy != null) {
            return rTCEngineProxy;
        }
        return null;
    }

    public final C641780Ozd LJIIIZ() {
        C0P00 c0p00 = this.LJIILIIL;
        if (c0p00 != null) {
            return c0p00.LJIIIZ;
        }
        return null;
    }

    public final boolean LJIIJ() {
        boolean z;
        synchronized (this.LJIIIZ) {
            if (this.LJIIIZ == MuteState.MUTE_STATE_ON) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final boolean LJIIJJI() {
        boolean z;
        synchronized (this.LJIIIIZZ) {
            if (this.LJIIIIZZ == MuteState.MUTE_STATE_ON) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final String LJI() {
        JSONObject jSONObjectOptJSONObject;
        String strOptString = "";
        try {
            if (!TextUtils.isEmpty(this.LJIILJJIL) && (jSONObjectOptJSONObject = new JSONObject(this.LJIILJJIL).optJSONObject("live_rtc_engine_config")) != null) {
                strOptString = jSONObjectOptJSONObject.optString("rtc_app_id");
                return strOptString;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.livertc.RTCEngineWrapper", "gappid", "org/json/JSONException", ProfileManager.VERSION);
            LogUtil.e("LiveRtcEngine", "get app id exception", e);
        }
        return strOptString;
    }

    public final void LIZJ() {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL;
        int i = this.LIZ;
        if (i != 0 && i != 1 && i != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live vieo mode is error, live mode: ");
            sb.append(this.LIZ);
            LogUtil.e("LiveRtcEngine", StringBuilderCache.release(sb));
            C643340P5d c643340P5d = this.LJIIJJI;
            if (c643340P5d != null && (iRTCEngineEventHandlerLJIILL = c643340P5d.LJIILL()) != null) {
                iRTCEngineEventHandlerLJIILL.onError(8001);
            }
            VideoEncoderConfig videoEncoderConfig = this.LIZIZ;
            if (videoEncoderConfig != null) {
                this.LJIILL.setVideoEncoderConfig(videoEncoderConfig);
                return;
            }
            return;
        }
        VideoEncoderConfig videoEncoderConfig2 = this.LIZIZ;
        if (videoEncoderConfig2 == null) {
            return;
        }
        this.LJIILL.setVideoEncoderConfig(videoEncoderConfig2);
    }

    public final RTCRoomImpl LJ() {
        C641780Ozd c641780Ozd = this.LJ;
        if (c641780Ozd == null || TextUtils.isEmpty(c641780Ozd.LIZLLL) || this.LJIILL == null) {
            return null;
        }
        RTCRoomImpl rTCRoomImpl = this.LJIJ;
        if (rTCRoomImpl != null) {
            rTCRoomImpl.destroy();
            this.LJIJ = null;
        }
        RTCRoomImpl rTCRoomImpl2 = (RTCRoomImpl) this.LJIILL.createRTCRoomEx(this.LJ.LIZLLL);
        this.LJIJ = rTCRoomImpl2;
        if (rTCRoomImpl2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create rtcRoom failed && roomId:");
            sb.append(this.LJ.LIZLLL);
            AVLog.ioi("LiveRtcEngine", StringBuilderCache.release(sb));
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create rtcRoom success && roomId:");
        sb2.append(this.LJ.LIZLLL);
        AVLog.ioi("LiveRtcEngine", StringBuilderCache.release(sb2));
        return this.LJIJ;
    }

    public final void LJFF() {
        this.LJ.LIZ();
        this.LIZ = 0;
        VideoEncoderConfig videoEncoderConfig = C641720OzX.LIZ;
        this.LIZJ = videoEncoderConfig;
        this.LIZLLL = videoEncoderConfig;
        this.LIZIZ = videoEncoderConfig;
        this.LJ.LIZ();
        ScheduledExecutorService scheduledExecutorService = this.LJFF;
        if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
            this.LJFF.execute(new C0P0T(this));
        }
        ScheduledExecutorService scheduledExecutorService2 = this.LJFF;
        if (scheduledExecutorService2 != null) {
            scheduledExecutorService2.shutdown();
        }
        C0P00 c0p00 = this.LJIILIIL;
        if (c0p00 != null) {
            c0p00.LIZJ = null;
            if (!c0p00.LIZIZ.isShutdown()) {
                c0p00.LIZIZ.shutdown();
            }
        }
        RTCRoomImpl rTCRoomImpl = this.LJIJ;
        if (rTCRoomImpl != null) {
            rTCRoomImpl.destroy();
            this.LJIJ = null;
        }
        RTCEngineProxy rTCEngineProxy = this.LJIILL;
        rTCEngineProxy.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCVideo.destroyRTCVideo() && noInterrupted");
        sb.append(rTCEngineProxy.LIZ);
        AVLog.ioi("LiveLink RTCVideoProxy", StringBuilderCache.release(sb));
        if (rTCEngineProxy.LIZ && RTCEngineProxy.LIZIZ != null) {
            RTCEngineEx.destroyRTCEngineEx();
            RTCEngine.setRtcNativeLibraryLoader(new RTCNativeLibraryLoaderImpl());
            RTCEngineProxy.LIZIZ = null;
        }
    }

    public final void LIZ() {
        if (C640690Oxs.LIZJ() == null) {
            return;
        }
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(C640690Oxs.LIZJ().getLooper())) {
            C640690Oxs.LJFF(new Runnable() { // from class: X.0P05
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ();
                }
            });
        }
        if (this.LJIILL == null) {
            return;
        }
        C640610Oxk c640610Oxk = this.LJIIZILJ;
        if (c640610Oxk != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("phone state: call end, isLocalAudioMute:");
            sb.append(LJIIJJI());
            sb.append(", isAllRemoteAudioMute:");
            sb.append(LJIIJ());
            C640690Oxs.LJ(new RunnableC631270Oig(c640610Oxk, System.currentTimeMillis(), StringBuilderCache.release(sb)));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("phone state: call end, isLocalAudioMute:");
        sb2.append(LJIIJJI());
        sb2.append(", isAllRemoteAudioMute:");
        sb2.append(LJIIJ());
        AVLog.ioi("LiveRtcEngine", StringBuilderCache.release(sb2));
        if (this.LJIJ == null) {
            return;
        }
        if (LJIIJJI()) {
            this.LJIJ.publishStreamAudio(false);
        } else {
            this.LJIJ.publishStreamAudio(true);
        }
        if (LJIIJ()) {
            this.LJIJ.pauseAllSubscribedStreamAudio();
        } else {
            this.LJIJ.resumeAllSubscribedStreamAudio();
        }
    }

    public final void LIZIZ() {
        if (C640690Oxs.LIZJ() == null) {
            return;
        }
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(C640690Oxs.LIZJ().getLooper())) {
            C640690Oxs.LJFF(new Runnable() { // from class: X.0P04
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ();
                }
            });
        }
        if (this.LJIILL == null) {
            return;
        }
        C640610Oxk c640610Oxk = this.LJIIZILJ;
        if (c640610Oxk != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("phone state: call start, isLocalAudioMute:");
            sb.append(LJIIJJI());
            sb.append(", isAllRemoteAudioMute:");
            sb.append(LJIIJ());
            C640690Oxs.LJ(new RunnableC631270Oig(c640610Oxk, System.currentTimeMillis(), StringBuilderCache.release(sb)));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("phone state: call start, isLocalAudioMute:");
        sb2.append(LJIIJJI());
        sb2.append(", isAllRemoteAudioMute:");
        sb2.append(LJIIJ());
        AVLog.ioi("LiveRtcEngine", StringBuilderCache.release(sb2));
        RTCRoomImpl rTCRoomImpl = this.LJIJ;
        if (rTCRoomImpl == null) {
            return;
        }
        rTCRoomImpl.publishStreamAudio(false);
        this.LJIJ.pauseAllSubscribedStreamAudio();
    }

    public static String LJII(String str) {
        String strOptString = null;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("live_rtc_engine_config");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("rtc_app_id");
                return strOptString;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.livertc.RTCEngineWrapper", "gappid", "org/json/JSONException", ProfileManager.VERSION);
            LogUtil.e("LiveRtcEngine", "get app id exception", e);
        }
        return strOptString;
    }

    public final void LJIILIIL(MuteState muteState) {
        if (this.LJIJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("muteAllRemoteAudio, MuteState:");
            sb.append(muteState.toString());
            AVLog.ioi("LiveRtcEngine", StringBuilderCache.release(sb));
            synchronized (this.LJIIIZ) {
                this.LJIIIZ = muteState;
            }
            if (muteState == MuteState.MUTE_STATE_ON) {
                this.LJIJ.pauseAllSubscribedStreamAudio();
            } else {
                this.LJIJ.resumeAllSubscribedStreamAudio();
            }
        }
    }

    public final void LJIILJJIL(MuteState muteState) {
        if (this.LJIJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("muteLocalAudio, MuteState:");
            sb.append(muteState.toString());
            AVLog.ioi("LiveRtcEngine", StringBuilderCache.release(sb));
            synchronized (this.LJIIIIZZ) {
                this.LJIIIIZZ = muteState;
            }
            if (muteState == MuteState.MUTE_STATE_ON) {
                this.LJIJ.publishStreamAudio(false);
            } else {
                this.LJIJ.publishStreamAudio(true);
            }
        }
    }

    public final String LIZLLL(C0CUK c0cuk) throws JSONException {
        int i = c0cuk.LIZ;
        if (3 == this.LIZ) {
            if (1 == i) {
                this.LIZIZ = this.LIZJ;
            } else {
                this.LIZIZ = this.LIZLLL;
            }
        }
        C0P00 c0p00 = this.LJIILIIL;
        if (c0p00 != null) {
            c0p00.LJIIIIZZ = i;
            c0p00.LJ = this.LIZIZ;
        }
        String str = this.LJ.LJIIIZ;
        String str2 = "";
        if (str != null && !"".equals(str)) {
            this.LJIILL.setBusinessId(this.LJ.LJIIIZ);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("rtc.scene_tag", this.LJ.LJIIIZ);
                str2 = this.LJ.LJIIIZ;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.livertc.RTCEngineWrapper", "configureEngine", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            RTCEngineProxy rTCEngineProxy = this.LJIILL;
            if (rTCEngineProxy != null) {
                rTCEngineProxy.setRuntimeParameters(jSONObject);
            }
        }
        LIZJ();
        return str2;
    }

    public final int LJIIL(String str) {
        RTCChannelState.ChannelState channelState;
        RTCChannelState rTCChannelState = this.LJII;
        rTCChannelState.getClass();
        RTCChannelState.ChannelState channelState2 = RTCChannelState.ChannelState.CHANNEL_STATE_JOIN_CHANNEL;
        synchronized (rTCChannelState) {
            int i = C0P01.LIZ[channelState2.ordinal()];
            if (i == 1) {
                RTCChannelState.ChannelState channelState3 = rTCChannelState.LIZ;
                if (channelState3 == RTCChannelState.ChannelState.CHANNEL_STATE_NONE || channelState3 == RTCChannelState.ChannelState.CHANNEL_STATE_LEAVE_CHANNEL || channelState3 == RTCChannelState.ChannelState.CHANNEL_STATE_LEAVE_CHANNEL_SUCCESS) {
                    rTCChannelState.LIZ = channelState2;
                }
            } else if (i != 2) {
                if ((i == 3 || i == 4) && ((channelState = rTCChannelState.LIZ) == channelState2 || channelState == RTCChannelState.ChannelState.CHANNEL_STATE_JOIN_CHANNEL_SUCCESS)) {
                    rTCChannelState.LIZ = channelState2;
                }
            } else if (rTCChannelState.LIZ == channelState2) {
                rTCChannelState.LIZ = channelState2;
            }
        }
        UserInfo userInfo = new UserInfo(this.LJ.LJFF, str);
        RTCRoomConfig rTCRoomConfig = new RTCRoomConfig(RoomProfile.LIVE, Boolean.valueOf(this.LJIL.LJJJJL).booleanValue(), true, this.LJIJJ, this.LJIJJLI);
        boolean z = this.LJIL.LJJJJIZL;
        RTCRoomImpl rTCRoomImpl = this.LJIJ;
        if (rTCRoomImpl != null) {
            return rTCRoomImpl.joinRoom(this.LJ.LIZ, userInfo, z, rTCRoomConfig);
        }
        return -1;
    }

    public final void LJIILL(String str) {
        final IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL;
        C643340P5d c643340P5d;
        ScheduledExecutorService scheduledExecutorService;
        if (this.LJIILIIL == null && (c643340P5d = this.LJIIJJI) != null && (scheduledExecutorService = this.LJFF) != null) {
            this.LJIILIIL = new C0P00(c643340P5d, scheduledExecutorService);
        }
        final C0P00 c0p00 = this.LJIILIIL;
        c0p00.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rtcExtInfo:");
        sb.append(str);
        LogUtil.i("LiveRtcEngine", StringBuilderCache.release(sb));
        if (str != null && !"".equals(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("live_rtc_engine_config");
                if (jSONObjectOptJSONObject != null) {
                    String str2 = c0p00.LIZJ;
                    if (str2 != null) {
                        if (!str2.equals(jSONObjectOptJSONObject.optString("rtc_app_id"))) {
                            c0p00.LIZIZ.execute(new Runnable() { // from class: X.0P03
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL2;
                                    C643340P5d c643340P5d2 = c0p00.LIZ;
                                    if (c643340P5d2 != null && (iRTCEngineEventHandlerLJIILL2 = c643340P5d2.LJIILL()) != null) {
                                        iRTCEngineEventHandlerLJIILL2.onError(8004);
                                    }
                                }
                            });
                        }
                    } else {
                        c0p00.LIZJ = jSONObjectOptJSONObject.optString("rtc_app_id");
                    }
                    c0p00.LJIIIZ.LIZ = jSONObjectOptJSONObject.optString("rtc_token");
                    c0p00.LJIIIZ.LIZIZ = jSONObjectOptJSONObject.optInt("rtc_vendor");
                    c0p00.LJIIIZ.LIZJ = Base64.decode(jSONObjectOptJSONObject.optString("rtc_app_sign"), 0);
                    c0p00.LJIIIZ.LIZLLL = jSONObjectOptJSONObject.optString("rtc_channel_id");
                    c0p00.LJIIIZ.LJFF = jSONObjectOptJSONObject.optString("rtc_user_id");
                    c0p00.LJIIIZ.LJIIIIZZ = jSONObjectOptJSONObject.optInt("rtc_user_id_mode");
                    C641780Ozd c641780Ozd = c0p00.LJIIIZ;
                    c641780Ozd.LJI = "byte";
                    c641780Ozd.LJ = jSONObjectOptJSONObject.optString("user_id");
                }
                c0p00.LIZ(jSONObject.optJSONObject("live_rtc_video_param"));
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("rtc_other");
                if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has("max_transcoding_cb_interval_second")) {
                    jSONObjectOptJSONObject2.optInt("max_transcoding_cb_interval_second");
                }
                c0p00.LJIIIZ.LJIIIZ = jSONObject.optString("rtc_business_id");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("rtcExtInfo:");
                sb2.append(str);
                sb2.append(" sAppID:");
                sb2.append(c0p00.LIZJ);
                sb2.append(" sToken:");
                sb2.append(c0p00.LJIIIZ.LIZ);
                sb2.append(" rtc_vendor");
                sb2.append(c0p00.LJIIIZ.LIZIZ);
                sb2.append(" rtc_app_sign:");
                sb2.append(c0p00.LJIIIZ.LIZJ);
                sb2.append(" mChannelId:");
                sb2.append(c0p00.LJIIIZ.LIZLLL);
                sb2.append(" mUserId");
                sb2.append(c0p00.LJIIIZ.LJFF);
                sb2.append(" mEnableInteractIdIntMode");
                sb2.append(c0p00.LJIIIZ.LJIIIIZZ);
                sb2.append(" mTraceId");
                sb2.append(c0p00.LJIIIZ.LJ);
                LogUtil.i("LiveRtcEngine", StringBuilderCache.release(sb2));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.livertc.LiveRTCInfoMode", "partcext1i", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("parseRTCExtInfo happen exception");
                sb3.append(e.getStackTrace().toString());
                LogUtil.w("LiveRtcEngine", StringBuilderCache.release(sb3));
            }
        } else {
            C643340P5d c643340P5d2 = c0p00.LIZ;
            if (c643340P5d2 != null && (iRTCEngineEventHandlerLJIILL = c643340P5d2.LJIILL()) != null) {
                c0p00.LIZIZ.execute(new Runnable() { // from class: X.0P06
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        iRTCEngineEventHandlerLJIILL.onError(8303);
                    }
                });
            }
        }
        C0P00 c0p002 = this.LJIILIIL;
        this.LJ = c0p002.LJIIIZ;
        this.LIZ = c0p002.LIZLLL;
        this.LIZIZ = c0p002.LJ;
        this.LIZJ = c0p002.LJFF;
        this.LIZLLL = c0p002.LJI;
    }

    public C641990Ozy(Context context, String str, Object obj, JSONObject jSONObject, boolean z, boolean z2, C641020OyP c641020OyP) {
        VideoEncoderConfig videoEncoderConfig = C641720OzX.LIZ;
        this.LIZIZ = videoEncoderConfig;
        this.LIZJ = videoEncoderConfig;
        this.LIZLLL = videoEncoderConfig;
        this.LJ = new C641780Ozd();
        this.LJII = new RTCChannelState();
        MuteState muteState = MuteState.MUTE_STATE_OFF;
        this.LJIIIIZZ = muteState;
        this.LJIIIZ = muteState;
        this.LJIIJJI = null;
        this.LJIJJ = true;
        this.LJIJJLI = true;
        this.LJIL = null;
        if (RTCEngineProxy.LIZJ == null) {
            RTCEngineProxy.LIZJ = new RTCEngineProxy();
        }
        RTCEngineProxy rTCEngineProxy = RTCEngineProxy.LIZJ;
        this.LJIILL = rTCEngineProxy;
        if (rTCEngineProxy == null) {
            return;
        }
        String strLJII = LJII(str);
        EngineConfig engineConfig = new EngineConfig();
        engineConfig.context = context;
        engineConfig.appID = strLJII;
        engineConfig.eglContext = obj;
        engineConfig.parameters = jSONObject;
        RTCEngineProxy.LIZIZ = RTCEngineEx.createRTCEngineEx(engineConfig, null, null);
        AVLog.ioi("LiveLink RTCVideoProxy", "RTCVideo.createRTCVideoMulti()");
        rTCEngineProxy.LIZ = true;
        RTCEngineEx rTCEngineEx = RTCEngineProxy.LIZIZ;
        this.LJIILLIIL = rTCEngineEx;
        if (rTCEngineEx == null) {
            return;
        }
        LJ();
        C643340P5d c643340P5d = new C643340P5d(null, this);
        this.LJIIJJI = c643340P5d;
        rTCEngineProxy.setRtcVideoEventHandler(c643340P5d);
        this.LJIIL = context;
        this.LJIILJJIL = str;
        this.LJIJJ = z;
        this.LJIJJLI = z2;
        this.LJIL = c641020OyP;
        String str2 = System.getenv("K_BYTERTC_DEVICE_ID");
        if (str2 != null && context != null) {
            KevaSpAopHook.getSharedPreferences(context, "interact", 0).edit().putString("rtc_device_id", str2).apply();
        }
        this.LJIIJ = new C642770P2y(context, this);
        this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: X.0P02
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                this.a.LJI = new TransmitThread(runnable);
                ThreadMethodProxy.setName(this.a.LJI, "live-rtc-worker-thread");
                this.a.LJI.setDaemon(ThreadMethodProxy.currentThread().isDaemon());
                return this.a.LJI;
            }
        });
        LJIILL(str);
    }
}
