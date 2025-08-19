package X;

import O.O;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HWL, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HWL implements C0HLL, WeakHandler.IHandler {
    public final Context a;
    public Context b;
    public final C440960HAt c = new C440960HAt(this);
    public final Set<String> d = new HashSet();
    public volatile Set<String> e = null;
    public long f = -1;
    public final WeakHandler g;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Context context;
        if (message != null && (context = this.b) != null) {
            int i = message.what;
            if (i == 1) {
                C0HLO.LIZ(context).LIZJ(0, false);
            } else {
                if (i != 2) {
                    return;
                }
                C0HLO.LIZ(context).LIZJ(0, true);
            }
        }
    }

    public C0HWL(Context context) {
        WeakHandler weakHandler = new WeakHandler(C440770HAa.LIZJ().LIZIZ(), this);
        QmiHandler.setName2(weakHandler, "EventSenderService_<init>_mWeakHandler");
        this.g = weakHandler;
        this.a = context;
        this.b = context.getApplicationContext();
    }

    public final void LIZIZ(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("origin_status", "foreground");
            jSONObject.put("cur_status", "background");
            jSONObject.put("has_started_account_retry", z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "appStatusChanged", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(false, "bdpush_app_status_update", jSONObject);
    }

    public final JSONObject LIZ(JSONObject jSONObject) {
        String str;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!jSONObject.has("ab_version")) {
                jSONObject.put("ab_version", ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(this.b).getAbVersion());
            }
            if (!jSONObject.has("os_detail_type")) {
                if (C0HI4.LJIIIIZZ()) {
                    str = "harmony";
                } else {
                    str = "android";
                }
                jSONObject.put("os_detail_type", str);
            }
            if (!jSONObject.has("client_time")) {
                jSONObject.put("client_time", ToolUtils.LJFF());
                return jSONObject;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "acomp", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return jSONObject;
    }

    public final void LJIL(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", "failed");
            jSONObject.put("error_msg", str);
            jSONObject.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject.put("alliance_sdk_version_code", String.valueOf(30917));
            jSONObject.put("timestamp", String.valueOf(ToolUtils.LJFF()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendNetReportRequestEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(false, "keep_alive_net_report_request", jSONObject);
    }

    public final void LJIILLIIL(C0HWN c0hwn) {
        String str;
        String str2;
        Object obj;
        Object obj2;
        C446690HWu c446690HWu = c0hwn.LIZIZ;
        if (c446690HWu != null) {
            str = c446690HWu.LIZ;
            str2 = c446690HWu.LIZLLL;
        } else {
            str = c0hwn.LJIIIZ;
            str2 = c0hwn.LJIIJ;
        }
        String str3 = c0hwn.LJ;
        String str4 = c0hwn.LJI;
        if (TextUtils.isEmpty(str)) {
            str = "unknown_package_name";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "unknown_partner_name";
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "unknown_component_name";
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = "unknown_session_id";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.PACKAGE_NAME, str);
            jSONObject.put("partner_name", str2);
            jSONObject.put("strategy", c0hwn.LIZJ);
            jSONObject.put("method", c0hwn.LIZLLL);
            jSONObject.put("component_name", str3);
            jSONObject.put("error_msg", c0hwn.LJFF);
            jSONObject.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject.put("alliance_sdk_version_code", String.valueOf(30917));
            String str5 = "0";
            if (!c0hwn.LJII) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject.put("is_installed_sdk", obj);
            jSONObject.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            jSONObject.put("session_id", str4);
            if (!C441120HBj.LIZIZ().LIZLLL()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            jSONObject.put("is_foreground", obj2);
            if (c0hwn.LJIIIIZZ == null) {
                c0hwn.LJIIIIZZ = new JSONObject();
            }
            JSONObject jSONObject2 = c0hwn.LJIIIIZZ;
            if (C441120HBj.LIZIZ().LIZLLL()) {
                str5 = ProfileManager.VERSION;
            }
            jSONObject2.put("is_foreground", str5);
            jSONObject.put("extra_string", c0hwn.LJIIIIZZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendKeepAliveResultEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (c0hwn.LIZ) {
            LIZLLL(true, "keep_alive_try_success", jSONObject);
        } else {
            LIZLLL(true, "keep_alive_try_failed", jSONObject);
        }
    }

    public final boolean LIZJ(Context context, String str) {
        if (context == null) {
            return false;
        }
        if (this.e == null) {
            synchronized (this) {
                if (this.e == null) {
                    this.e = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZIZ(context);
                }
            }
        }
        return ((HashSet) this.e).contains(str);
    }

    public final void LJ(final String str, final JSONObject jSONObject) {
        C0HWX c0hwx = C443700HLh.LIZ;
        C446590HWk c446590HWk = (C446590HWk) c0hwx.LIZLLL();
        c446590HWk.getClass();
        if (((C0HWM) c0hwx.LJIIJJI()).LIZLLL(c446590HWk.LIZ()).LJLILLLLZI()) {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HLT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        JSONObject jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        C0HWL c0hwl = this.c;
                        if (c0hwl.LIZJ(c0hwl.a, str)) {
                            C0HTH.LIZ("EventSenderService", O.C("onEventV3 by http: eventName is ", str, " params is ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                            String strOptString = jSONObject2.optString("session_id");
                            if ("keep_alive_try_success".equals(str) && ((HashSet) this.c.d).contains(strOptString)) {
                                return;
                            }
                            C439650H5s.LIZIZ(this.c.a).LIZJ(str, jSONObject2);
                            if (PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mEnableRealTimeReportEvent) {
                                this.c.g.sendEmptyMessage(2);
                                return;
                            }
                            C0HWL c0hwl2 = this.c;
                            if (c0hwl2.f <= 0) {
                                c0hwl2.f = TimeUnit.SECONDS.toMillis(((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(this.c.a).LL());
                            }
                            if (!QmiHandler.hasMessages2(this.c.g, 1)) {
                                C0HWL c0hwl3 = this.c;
                                c0hwl3.g.sendEmptyMessageDelayed(1, c0hwl3.f);
                            }
                            if ("keep_alive_try_success".equals(str)) {
                                ((HashSet) this.c.d).add(strOptString);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void LJIIL(long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_foreground", z);
            jSONObject.put("app_alive_interval", j);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendInstrumentationCrashEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(false, "alliance_instrumentation_crash", jSONObject);
    }

    public final void LJIILL(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", str);
            jSONObject.put("error_msg", str2);
            jSONObject.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject.put("alliance_sdk_version_code", String.valueOf(30917));
            jSONObject.put("timestamp", String.valueOf(ToolUtils.LJFF()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendKeepAliveRequestEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "keep_alive_request", jSONObject);
    }

    public final void LJJ(String str, boolean z) {
        String str2;
        String strLLLFFI = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(this.a).LLLFFI();
        if (TextUtils.isEmpty(strLLLFFI)) {
            strLLLFFI = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject.put("alliance_sdk_version_code", String.valueOf(30917));
            jSONObject.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            jSONObject.put("wakeup_aid_and_device_ids", strLLLFFI);
            jSONObject.put("ab_version", str);
            JSONObject jSONObject2 = new JSONObject();
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            jSONObject2.put("from_self", str2);
            jSONObject.put("extra_string", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendRedBadgeConfigTryEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "red_badge_ab_config", jSONObject);
    }

    public final void LJIILJJIL(WakeUpLog wakeUpLog, JSONObject jSONObject) {
        String str = wakeUpLog.b;
        String str2 = wakeUpLog.a;
        String str3 = wakeUpLog.c;
        String str4 = wakeUpLog.e;
        String str5 = wakeUpLog.d;
        if (TextUtils.isEmpty(str)) {
            str = "unknown_package_name";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "unknown_method";
        }
        if (TextUtils.isEmpty(str3)) {
            str = "unknown_partner_name";
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = "unknown_component_name";
        }
        if (TextUtils.isEmpty(str5)) {
            str5 = "unknown_session_id";
        }
        String strLLLFFI = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(this.a).LLLFFI();
        if (TextUtils.isEmpty(strLLLFFI)) {
            strLLLFFI = "";
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(Constants.PACKAGE_NAME, str);
            jSONObject2.put("method", str2);
            jSONObject2.put("partner_name", str3);
            jSONObject2.put("component_name", str4);
            jSONObject2.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject2.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject2.put("alliance_sdk_version_code", String.valueOf(30917));
            jSONObject2.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            jSONObject2.put("wakeup_aid_and_device_ids", strLLLFFI);
            jSONObject2.put("session_id", str5);
            jSONObject.put("extra_process_info", Utils.LJI(this.a));
            jSONObject2.put("extra_string", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendKeepAliveFromMainProcessEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "keep_alive_from_main_process", jSONObject2);
    }

    public final void LJFF(boolean z, String str, JSONObject jSONObject) {
        if (z) {
            LJ(str, LIZ(jSONObject));
        } else {
            LIZLLL(true, str, jSONObject);
        }
    }

    @Override // X.C0HLL
    public void onPreLoadEvent(Context context, String str, Class cls) {
        C443700HLh.LIZ.LJIILL(context);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pre_load_reason", str);
            jSONObject.put("component_name", cls.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "onPreLoadEvent", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("EventSenderService", "error when onPreLoadEvent ", th);
        }
        LIZLLL(false, "alliance_pre_load_launch", jSONObject);
    }

    public final void LIZLLL(boolean z, String str, JSONObject jSONObject) {
        Context context;
        JSONObject jSONObjectLIZ = LIZ(jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEventV3 by applog: eventName is ");
        sb.append(str);
        sb.append(" params is ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
        C0HTH.LIZ("EventSenderService", StringBuilderCache.release(sb));
        C440960HAt c440960HAt = this.c;
        if (c440960HAt != null) {
            c440960HAt.onEventV3(str, jSONObjectLIZ);
        }
        if (!z) {
            return;
        }
        if (this.b == null && (context = this.a) != null) {
            this.b = context.getApplicationContext();
        }
        LJ(str, jSONObjectLIZ);
    }

    public final void LJII(Context context, String str, JSONObject jSONObject) {
        try {
            C0HTH.LIZ("HttpEventSender", O.C("start report:", str));
            String strLIZJ = ToolUtils.LIZJ(C441170HBo.LIZ("/cloudpush/promotion/keep_alive/"), Utils.LIZLLL(2, context));
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("event", str);
            jSONObject2.put("params", jSONObject);
            jSONArray.put(jSONObject2);
            C0HTH.LIZ("HttpEventSender", O.C("report:", jSONArray.toString()));
            String str2 = (String) Utils.LIZIZ(strLIZJ, jSONArray.toString()).first;
            if (!TextUtils.isEmpty(str2)) {
                C0HTH.LIZ("HttpEventSender", O.C("report result:", str2));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "reportEventByHttpNow", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("HttpEventSender", O.C("error when report:", str), th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LJIIIIZZ(String str, String str2, boolean z) {
        String str3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", str);
            jSONObject.put("error_msg", str2);
            jSONObject.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject.put("alliance_sdk_version_code", String.valueOf(30917));
            jSONObject.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            JSONObject jSONObject2 = new JSONObject();
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            jSONObject2.put("from_self", str3);
            jSONObject.put("extra_string", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendComposeDataDeliverEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "keep_alive_compose_data_deliver", jSONObject);
    }

    public final void LJIIIZ(String str, String str2, boolean z) {
        String str3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", str);
            jSONObject.put("error_msg", str2);
            jSONObject.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject.put("alliance_sdk_version_code", String.valueOf(30917));
            jSONObject.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            JSONObject jSONObject2 = new JSONObject();
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            jSONObject2.put("from_self", str3);
            jSONObject.put("extra_string", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendComposeDataRequestEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "keep_alive_compose_data_request", jSONObject);
    }

    public final void LJIIJJI(String str, String str2, boolean z) {
        String str3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", str);
            jSONObject.put("error_msg", str2);
            jSONObject.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject.put("alliance_sdk_version_code", String.valueOf(30917));
            jSONObject.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            JSONObject jSONObject2 = new JSONObject();
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            jSONObject2.put("from_self", str3);
            jSONObject.put("extra_string", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendIconChangeRequestEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "keep_alive_icon_change_request", jSONObject);
    }

    public final void LJIJJLI(String str, String str2, boolean z) {
        String str3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", str);
            jSONObject.put("error_msg", str2);
            jSONObject.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject.put("alliance_sdk_version_code", String.valueOf(30917));
            jSONObject.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            JSONObject jSONObject2 = new JSONObject();
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            jSONObject2.put("from_self", str3);
            jSONObject.put("extra_string", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendLocalPushRequestEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "local_push_request", jSONObject);
    }

    public final void LJJI(String str, String str2, boolean z) {
        String str3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", str);
            jSONObject.put("error_msg", str2);
            jSONObject.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject.put("alliance_sdk_version_code", String.valueOf(30917));
            jSONObject.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            JSONObject jSONObject2 = new JSONObject();
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            jSONObject2.put("from_self", str3);
            jSONObject.put("extra_string", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendRedBadgeRequestEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "red_badge_request_keep_alive", jSONObject);
    }

    public final void LJIIJ(String str, String str2, boolean z) {
        String str3;
        String strLLLFFI = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(this.a).LLLFFI();
        if (TextUtils.isEmpty(strLLLFFI)) {
            strLLLFFI = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject.put("alliance_sdk_version_code", String.valueOf(30917));
            jSONObject.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            jSONObject.put("wakeup_aid_and_device_ids", strLLLFFI);
            jSONObject.put("ab_version", str);
            jSONObject.put("icon", str2);
            JSONObject jSONObject2 = new JSONObject();
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            jSONObject2.put("from_self", str3);
            jSONObject.put("extra_string", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendIconChangeConfigTryEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "keep_alive_icon_change_ab_config", jSONObject);
    }

    public final void LJIJJ(String str, String str2, boolean z) {
        String str3;
        String strLLLFFI = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(this.a).LLLFFI();
        if (TextUtils.isEmpty(strLLLFFI)) {
            strLLLFFI = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject.put("alliance_sdk_version_code", String.valueOf(30917));
            jSONObject.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            jSONObject.put("wakeup_aid_and_device_ids", strLLLFFI);
            jSONObject.put("ab_version", str);
            jSONObject.put("rid_list", str2);
            JSONObject jSONObject2 = new JSONObject();
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            jSONObject2.put("from_self", str3);
            jSONObject.put("extra_string", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendLocalPushConfigTryEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "local_push_ab_config", jSONObject);
    }

    public final void LJIILIIL(WakeUpLog wakeUpLog, boolean z, JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        boolean z2;
        Object obj;
        String str5 = null;
        if (wakeUpLog != null) {
            str = wakeUpLog.b;
            str2 = wakeUpLog.a;
            str3 = wakeUpLog.c;
            str4 = wakeUpLog.e;
            str5 = wakeUpLog.d;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = "unknown_package_name";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "unknown_method";
        }
        if (TextUtils.isEmpty(str3)) {
            str = "unknown_partner_name";
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = "unknown_component_name";
        }
        if (TextUtils.isEmpty(str5)) {
            str5 = "unknown_session_id";
        }
        String strLLLFFI = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(this.a).LLLFFI();
        if (TextUtils.isEmpty(strLLLFFI)) {
            strLLLFFI = "";
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = wakeUpLog.f;
            if (jSONObject3 != null) {
                jSONObject2 = jSONObject3;
            }
            if (!TextUtils.isEmpty(C441120HBj.LIZIZ().LIZ())) {
                z2 = true;
            } else {
                z2 = false;
            }
            jSONObject2.put("is_active_user", z2);
            jSONObject2.put(Constants.PACKAGE_NAME, str);
            jSONObject2.put("method", str2);
            jSONObject2.put("partner_name", str3);
            jSONObject2.put("component_name", str4);
            jSONObject2.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject2.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject2.put("alliance_sdk_version_code", String.valueOf(30917));
            jSONObject2.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            jSONObject2.put("wakeup_aid_and_device_ids", strLLLFFI);
            jSONObject2.put("session_id", str5);
            String str6 = "0";
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject2.put("is_first_process", obj);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("extra_process_info", Utils.LJI(this.a));
            if (C441120HBj.LIZIZ().LIZLLL()) {
                str6 = ProfileManager.VERSION;
            }
            jSONObject.put("is_foreground", str6);
            jSONObject2.put("extra_string", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendKeepAliveFromEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "keep_alive_from", jSONObject2);
    }

    public final void LJIIZILJ(int i, C446690HWu c446690HWu, String str, boolean z) {
        String str2;
        String str3;
        if (c446690HWu != null) {
            str2 = c446690HWu.LIZ;
            str3 = c446690HWu.LIZLLL;
        } else {
            str2 = "";
            str3 = "";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "unknown_package_name";
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "unknown_partner_name";
        }
        if (TextUtils.isEmpty(str)) {
            str = "unknown_session_id";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.PACKAGE_NAME, str2);
            jSONObject.put("partner_name", str3);
            jSONObject.put("strategy", i);
            jSONObject.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject.put("alliance_sdk_version_code", String.valueOf(30917));
            jSONObject.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            jSONObject.put("session_id", str);
            jSONObject.put("is_from_push", z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendKeepAliveStartEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "keep_alive_start", jSONObject);
    }

    public final void LJI(Context context, String str, String str2, String str3, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mark_type", str);
            jSONObject.put("process", ToolUtils.LJIIJ(context));
            jSONObject.put("result", z);
            jSONObject.put("error_msg", str3);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("tag_resource", str2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "onHwAwarenessUserTypeMarkResult", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "bdpush_hw_user_type_mark_result", jSONObject);
    }

    public final void LJIJ(C446690HWu c446690HWu, int i, String str, String str2, boolean z, JSONObject jSONObject) {
        String str3;
        String str4;
        Object obj;
        if (c446690HWu != null) {
            str3 = c446690HWu.LIZ;
            str4 = c446690HWu.LIZLLL;
        } else {
            str3 = "";
            str4 = "";
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "unknown_package_name";
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = "unknown_partner_name";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "unknown_session_id";
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(Constants.PACKAGE_NAME, str3);
            jSONObject2.put("partner_name", str4);
            jSONObject2.put("strategy", i);
            jSONObject2.put("method", str);
            jSONObject2.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject2.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject2.put("alliance_sdk_version_code", String.valueOf(30917));
            if (z) {
                obj = ProfileManager.VERSION;
            } else {
                obj = "0";
            }
            jSONObject2.put("is_installed_sdk", obj);
            jSONObject2.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            jSONObject2.put("session_id", str2);
            if (jSONObject != null) {
                jSONObject2.put("extra_string", jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendKeepAliveTryEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "keep_alive_try", jSONObject2);
    }

    public final void LJIJI(C446690HWu c446690HWu, int i, String str, String str2, boolean z, JSONObject jSONObject) {
        String str3;
        String str4;
        Object obj;
        if (c446690HWu != null) {
            str3 = c446690HWu.LIZ;
            str4 = c446690HWu.LIZLLL;
        } else {
            str3 = "";
            str4 = "";
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "unknown_package_name";
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = "unknown_partner_name";
        }
        if (TextUtils.isEmpty(str)) {
            str = "unknown_component_name";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "unknown_session_id";
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(Constants.PACKAGE_NAME, str3);
            jSONObject2.put("partner_name", str4);
            jSONObject2.put("strategy", i);
            jSONObject2.put("method", "start_service");
            jSONObject2.put("component_name", str);
            jSONObject2.put("error_msg", "miui pkg is null or empty");
            jSONObject2.put("alliance_sdk_package_name", "com.bytedance.push.alliance");
            jSONObject2.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
            jSONObject2.put("alliance_sdk_version_code", String.valueOf(30917));
            if (z) {
                obj = ProfileManager.VERSION;
            } else {
                obj = "0";
            }
            jSONObject2.put("is_installed_sdk", obj);
            jSONObject2.put("timestamp", String.valueOf(ToolUtils.LJFF()));
            jSONObject2.put("session_id", str2);
            if (jSONObject != null) {
                jSONObject2.put("extra_string", jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.EventSenderService", "sendKeepAliveTryFailedEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL(true, "keep_alive_try_failed", jSONObject2);
    }
}
