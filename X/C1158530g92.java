package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g92, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158530g92 {
    public static volatile SDKMonitor LIZ;
    public static volatile boolean LIZIZ;
    public static C1158310g8g LIZJ;

    @JvmStatic
    public static final void LIZIZ(C1158310g8g c1158310g8g) throws JSONException {
        C1158310g8g c1158310g8g2 = LIZJ;
        if (c1158310g8g2 == null) {
            LIZJ = c1158310g8g;
        } else {
            String str = c1158310g8g2.LIZIZ;
            if (str == null || str.length() == 0) {
                c1158310g8g2.LIZIZ = c1158310g8g.LIZIZ;
            }
            if (c1158310g8g2.LIZ <= 0) {
                c1158310g8g2.LIZ = c1158310g8g.LIZ;
            }
            String str2 = c1158310g8g2.LIZLLL;
            if (str2 == null || str2.length() == 0) {
                c1158310g8g2.LIZLLL = c1158310g8g.LIZLLL;
            }
            if (c1158310g8g2.LIZJ <= 0) {
                c1158310g8g2.LIZJ = c1158310g8g.LIZJ;
            }
            String str3 = c1158310g8g2.LJ;
            if (str3 == null || str3.length() == 0) {
                c1158310g8g2.LJ = c1158310g8g.LJ;
            }
            c1158310g8g = c1158310g8g2;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("api_version_name", c1158310g8g.LIZ);
        jSONObject.put("api_version_code", c1158310g8g.LIZIZ);
        jSONObject.put("version_code", c1158310g8g.LIZJ);
        jSONObject.put("version_name", c1158310g8g.LIZLLL);
        jSONObject.put("lynx_version", c1158310g8g.LJ);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        C1160410gC4.LIZJ("SlardarSDKMonitor", O.C("version = ", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …rsion = $this\")\n        }");
        try {
            Npth.registerSdk(Integer.parseInt("2097"), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mo.SlardarSDKMonitor", "injectNpthVersion", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @JvmStatic
    public static final void LIZ(Context context) throws JSONException {
        String str;
        String str2;
        Object obj;
        Long l;
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        String monitorHost = luckyCatConfigManager.getMonitorHost();
        if (TextUtils.isEmpty(monitorHost)) {
            return;
        }
        LIZIZ = true;
        C1158310g8g c1158310g8g = new C1158310g8g();
        Intrinsics.checkExpressionValueIsNotNull(LuckyCatConfigManager.getInstance(), "LuckyCatConfigManager.getInstance()");
        c1158310g8g.LIZ = r0.getLuckyCatVersionCode();
        LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
        c1158310g8g.LIZIZ = luckyCatConfigManager2.getLuckyCatVersionName();
        LIZIZ(c1158310g8g);
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                LuckyCatConfigManager luckyCatConfigManager3 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager3, "LuckyCatConfigManager.getInstance()");
                jSONObject.put("device_id", luckyCatConfigManager3.getDeviceId());
                LuckyCatConfigManager luckyCatConfigManager4 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager4, "LuckyCatConfigManager.getInstance()");
                C1156550g5q appInfo = luckyCatConfigManager4.getAppInfo();
                Object obj2 = "";
                if (appInfo == null || (str = appInfo.LJFF) == null) {
                    str = "";
                }
                jSONObject.put("host_aid", str);
                LuckyCatConfigManager luckyCatConfigManager5 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager5, "LuckyCatConfigManager.getInstance()");
                jSONObject.put("sdk_version", luckyCatConfigManager5.getLuckyCatVersionCode());
                LuckyCatConfigManager luckyCatConfigManager6 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager6, "LuckyCatConfigManager.getInstance()");
                C1156550g5q appInfo2 = luckyCatConfigManager6.getAppInfo();
                if (appInfo2 == null || (str2 = appInfo2.LIZIZ) == null) {
                    str2 = "";
                }
                jSONObject.put("channel", str2);
                LuckyCatConfigManager luckyCatConfigManager7 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager7, "LuckyCatConfigManager.getInstance()");
                C1156550g5q appInfo3 = luckyCatConfigManager7.getAppInfo();
                if (appInfo3 == null || (obj = appInfo3.LIZLLL) == null) {
                    obj = "";
                }
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, obj);
                LuckyCatConfigManager luckyCatConfigManager8 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager8, "LuckyCatConfigManager.getInstance()");
                C1156550g5q appInfo4 = luckyCatConfigManager8.getAppInfo();
                if (appInfo4 != null && (l = appInfo4.LJ) != null) {
                    obj2 = l;
                }
                jSONObject.put("update_version_code", obj2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.SlardarSDKMonitor", "in", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            new StringBuilder();
            SDKMonitorUtils.setDefaultReportUrl("2097", CollectionsKt__CollectionsJVMKt.listOf(O.C(monitorHost, "/monitor/collect/")));
            new StringBuilder();
            SDKMonitorUtils.setConfigUrl("2097", CollectionsKt__CollectionsJVMKt.listOf(O.C(monitorHost, "/monitor/appmonitor/v2/settings")));
            SDKMonitorUtils.initMonitor(context, "2097", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.0g93
                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public final String getSessionId() {
                    return null;
                }

                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public final Map<String, String> getCommonParams() {
                    String str3;
                    String str4;
                    HashMap map = new HashMap();
                    LuckyCatConfigManager luckyCatConfigManager9 = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager9, "LuckyCatConfigManager.getInstance()");
                    if (luckyCatConfigManager9.isOverSea()) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "0";
                    }
                    map.put("oversea", str3);
                    map.remove("aid");
                    LuckyCatConfigManager luckyCatConfigManager10 = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager10, "LuckyCatConfigManager.getInstance()");
                    C1156550g5q appInfo5 = luckyCatConfigManager10.getAppInfo();
                    if (appInfo5 == null || (str4 = appInfo5.LJFF) == null) {
                        str4 = "";
                    }
                    map.put("host_aid", str4);
                    return map;
                }
            });
            LIZ = SDKMonitorUtils.getInstance("2097");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.mo.SlardarSDKMonitor", "in", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            LIZIZ = false;
        }
    }
}
