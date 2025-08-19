package X;

import O.O;
import Y.ARunnableS351S0100000_15;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.newlivecore.rtc.legacy.RTCChannelState;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.bytertc.engine.VideoStreamDescription;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0P0B, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P0B extends C1827490xY0 implements C0P0E {
    public int LIZJ;
    public VideoStreamDescription LIZLLL;
    public final C0P0C LJ;
    public final ScheduledExecutorService LJFF;
    public TransmitThread LJI;
    public final RTCChannelState LJII;
    public C643350P5e LJIIIIZZ;
    public String LJIIIZ;

    public final void LJIIJ() {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL;
        if (!TextUtils.isEmpty(this.LJ.LJII)) {
            LJFF(this.LJ.LJII);
        }
        ArrayList arrayList = new ArrayList();
        int i = this.LIZJ;
        if (i != 0 && i != 1 && i != 3) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live vieo mode is error, live mode: ");
            sb.append(this.LIZJ);
            xrRtcLogger.LJI("XrRTCEngine", StringBuilderCache.release(sb));
            C643350P5e c643350P5e = this.LJIIIIZZ;
            if (c643350P5e != null && (iRTCEngineEventHandlerLJIILL = c643350P5e.LJIILL()) != null) {
                iRTCEngineEventHandlerLJIILL.onError(8304);
            }
            arrayList.add(this.LIZLLL);
            LJIIIZ(true, arrayList);
            return;
        }
        VideoStreamDescription videoStreamDescription = this.LIZLLL;
        if (videoStreamDescription == null) {
            return;
        }
        arrayList.add(videoStreamDescription);
        LJIIIZ(true, arrayList);
    }

    public final void LJIILJJIL(String str) {
        try {
            LJIILIIL(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.new6.rt.x.xrr1", "sertext1i", "java/lang/Exception", ProfileManager.VERSION);
            XrRtcLogger.LIZ.LJFF("XrRTCEngine", "setRtcExtInfo error!", e);
        }
    }

    public final int LJIILL(IRTCEngineEventHandler iRTCEngineEventHandler) {
        C643350P5e c643350P5e = new C643350P5e(iRTCEngineEventHandler, this);
        this.LJIIIIZZ = c643350P5e;
        if (this.LIZ != null) {
            return this.LIZ.setRtcVideoEventHandler(c643350P5e);
        }
        return 0;
    }

    public static String LJIIJJI(String str) {
        String strOptString = null;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("live_rtc_engine_config");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("rtc_app_id");
                return strOptString;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.new6.rt.x.xrr1", "gappid", "org/json/JSONException", ProfileManager.VERSION);
            XrRtcLogger.LIZ.LJFF("XrRTCEngine", "get app id exception", e);
        }
        return strOptString;
    }

    public final void LJIIL(JSONObject jSONObject) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("rtc_video_param_mode");
            this.LIZJ = iOptInt;
            if (iOptInt != 0) {
                if (iOptInt != 1) {
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sLiveVideoMode type error, sLiveVideoMode:");
                    sb.append(this.LIZJ);
                    xrRtcLogger.LJI("XrRTCEngine", StringBuilderCache.release(sb));
                    C643350P5e c643350P5e = this.LJIIIIZZ;
                    if (c643350P5e != null) {
                        c643350P5e.LJIILL();
                    }
                    this.LIZLLL = C0P0D.LIZ;
                } else {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rtc_video_param_server_define");
                    if (jSONObjectOptJSONObject != null) {
                        this.LIZLLL = new VideoStreamDescription(jSONObjectOptJSONObject.optInt("width"), jSONObjectOptJSONObject.optInt("height"), jSONObjectOptJSONObject.optInt("fps"), jSONObjectOptJSONObject.optInt("bitrate_kbps"), VideoStreamDescription.EncoderPreference.MaintainQuality.getValue());
                    }
                }
            } else {
                this.LIZLLL = C0P0D.LIZ;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("rtc_mix_param");
            if (jSONObjectOptJSONObject2 != null) {
                C0P0C c0p0c = this.LJ;
                jSONObjectOptJSONObject2.optInt("video_bitrate_kbps");
                c0p0c.getClass();
            }
        }
    }

    public final void LJIILIIL(String str) {
        C643350P5e c643350P5e;
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL;
        XrRtcLogger.LIZ.LJI("XrRTCEngine", "rtcExtInfo:" + str);
        if (TextUtils.isEmpty(str) && (c643350P5e = this.LJIIIIZZ) != null && (iRTCEngineEventHandlerLJIILL = c643350P5e.LJIILL()) != null) {
            this.LJFF.execute(new ARunnableS351S0100000_15(iRTCEngineEventHandlerLJIILL, 9));
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("live_rtc_engine_config");
            if (jSONObjectOptJSONObject != null) {
                String str2 = this.LJIIIZ;
                if (str2 != null) {
                    if (!str2.equals(jSONObjectOptJSONObject.optString("rtc_app_id"))) {
                        this.LJFF.execute(new ARunnableS351S0100000_15(this, 10));
                    }
                } else {
                    this.LJIIIZ = jSONObjectOptJSONObject.optString("rtc_app_id");
                }
                this.LJ.LIZ = jSONObjectOptJSONObject.optString("rtc_token");
                this.LJ.LIZIZ = jSONObjectOptJSONObject.optInt("rtc_vendor");
                this.LJ.LIZJ = Base64.decode(jSONObjectOptJSONObject.optString("rtc_app_sign"), 0);
                this.LJ.LIZLLL = jSONObjectOptJSONObject.optString("rtc_channel_id");
                this.LJ.LJFF = jSONObjectOptJSONObject.optString("rtc_user_id");
                this.LJ.LJI = jSONObjectOptJSONObject.optInt("rtc_user_id_mode");
                this.LJ.getClass();
                this.LJ.LJ = jSONObjectOptJSONObject.optString("user_id");
            }
            LJIIL(jSONObject.optJSONObject("live_rtc_video_param"));
            this.LJ.LJII = jSONObject.optString("rtc_business_id");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.new6.rt.x.xrr1", "partcext1i", "org/json/JSONException", ProfileManager.VERSION);
            XrRtcLogger.LIZ.LJI("XrRTCEngine", "parseRTCExtInfo happen exception" + e.getStackTrace().toString());
        }
        XrRtcLogger.LIZ.LJI("XrRTCEngine", "rtcExtInfo:" + str + " sAppID:" + this.LJIIIZ + " sToken:" + this.LJ.LIZ + " rtc_vendor" + this.LJ.LIZIZ + " rtc_app_sign:" + this.LJ.LIZJ + " mChannelId:" + this.LJ.LIZLLL + " mUserId" + this.LJ.LJFF + " mEnableInteractIdIntMode" + this.LJ.LJI + " mTraceId" + this.LJ.LJ);
    }

    public static void LJIILLIIL(String str, JSONObject jSONObject) throws JSONException {
        String strOptString = new JSONObject(str).optString("rtc.ab_label");
        if (strOptString.isEmpty()) {
            return;
        }
        jSONObject.put("rtc.ab_label", strOptString);
        JSONObject jSONObject2 = new JSONObject(strOptString);
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("enable_csm_thread_lvl");
        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("enable_csm_component");
        if (jSONObjectOptJSONObject != null) {
            jSONObject.put("rtc.enable_csm_thread_lvl", jSONObjectOptJSONObject.optInt("enable_csm_thread_lvl", 0));
            jSONObject.put("rtc.csm_thread_nice", jSONObjectOptJSONObject.optInt("csm_thread_nice", 0));
        }
        if (jSONObjectOptJSONObject2 != null) {
            jSONObject.put("rtc.csm_enable_config_dispatcher", jSONObjectOptJSONObject2.optBoolean("csm_enable_config_dispatcher", false));
        }
    }

    public C0P0B(Context context, String str, IRTCEngineEventHandler iRTCEngineEventHandler, Object obj, JSONObject jSONObject) throws JSONException {
        String strLJIIJJI = LJIIJJI(str);
        JSONObject jSONObject2 = new JSONObject();
        XrRtcLogger.LIZ.LJI("XrRTCEngine", O.C("rtcExtInfo:", str));
        TextUtils.isEmpty(str);
        try {
            LJIILLIIL(str, jSONObject2);
            String strOptString = jSONObject.optString("rtc.common_extra_info");
            if (!strOptString.isEmpty()) {
                jSONObject2.put("rtc.common_extra_info", strOptString);
            }
            String strOptString2 = jSONObject.optString("rtc.aid");
            if (!strOptString2.isEmpty()) {
                jSONObject2.put("rtc.aid", strOptString2);
            }
            String strOptString3 = jSONObject.optString("rtc.device_id");
            if (!TextUtils.isEmpty(strOptString3)) {
                jSONObject2.put("rtc.device_id", strOptString3);
            }
            String strOptString4 = jSONObject.optString("rtc.access_group_id");
            if (!strOptString4.isEmpty()) {
                jSONObject2.put("rtc.access_group_id", strOptString4);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rtc.audio_mode_strategy");
            if (jSONObjectOptJSONObject != null) {
                jSONObject2.put("rtc.audio_mode_strategy", jSONObjectOptJSONObject);
            }
            jSONObject2.put("rtc.use_pbo", jSONObject.optBoolean("rtc.use_pbo", true));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.new6.rt.x.xrr1", "paengpar2", "org/json/JSONException", ProfileManager.VERSION);
            XrRtcLogger.LIZ.LJI("XrRTCEngine", O.C("parseRTCExtInfo happen exception", e.getStackTrace().toString()));
        }
        super(context, strLJIIJJI, iRTCEngineEventHandler, obj, jSONObject2);
        this.LIZJ = 0;
        this.LIZLLL = C0P0D.LIZ;
        this.LJ = new C0P0C();
        this.LJII = new RTCChannelState();
        this.LJIIIIZZ = null;
        LJIILL(iRTCEngineEventHandler);
        LJIILJJIL(str);
        this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: X.0P0A
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                C0P0B c0p0b = this.a;
                c0p0b.getClass();
                TransmitThread transmitThread = new TransmitThread(runnable);
                c0p0b.LJI = transmitThread;
                ThreadMethodProxy.setName(transmitThread, "live-rtc-worker-thread");
                c0p0b.LJI.setDaemon(ThreadMethodProxy.currentThread().isDaemon());
                return c0p0b.LJI;
            }
        });
    }
}
