package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.downloadad.api.constant.AdBaseConstants;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11aE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19567111aE implements C11W0 {
    public static final String LIZ = C19567111aE.class.getSimpleName();
    public static volatile C19567111aE LIZIZ = null;
    public static volatile boolean LIZJ = false;

    public static void LIZIZ() throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        C11XK appUserInfo;
        if (C11XO.LIZ() == null) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(false, true, "no context found for init slardar");
        }
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        InterfaceC19555211Vz interfaceC19555211Vz = (InterfaceC19555211Vz) C19565611Zz.LIZIZ(InterfaceC19555211Vz.class);
        if (interfaceC19555211Vz == null || interfaceC19555211Vz.getAppUserInfo() == null || TextUtils.isEmpty(interfaceC19555211Vz.getAppUserInfo().LIZIZ)) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(false, true, "no host appId or invalid appId");
        }
        SDKMonitorUtils.setConfigUrl("6103", AdBaseConstants.SlardarMonitorUrls.SLARDAR_DEFAULT_CONFIG_URLS);
        SDKMonitorUtils.setDefaultReportUrl("6103", AdBaseConstants.SlardarMonitorUrls.SLARDAR_DEFAULT_REPORT_URLS);
        Context contextLIZ = C11XO.LIZ();
        JSONObject jSONObject = new JSONObject();
        String packageName = C11XO.LIZ().getPackageName();
        InterfaceC19555211Vz interfaceC19555211Vz2 = (InterfaceC19555211Vz) C19565611Zz.LIZIZ(InterfaceC19555211Vz.class);
        if (interfaceC19555211Vz2 != null && (appUserInfo = interfaceC19555211Vz2.getAppUserInfo()) != null) {
            str = appUserInfo.LJI;
            str3 = appUserInfo.LIZIZ;
            str4 = appUserInfo.LIZLLL;
            str5 = appUserInfo.LJ;
            str2 = appUserInfo.LIZJ;
        } else {
            str = "0";
            str2 = "0";
            str3 = "0";
            str4 = "0";
            str5 = "0";
        }
        try {
            jSONObject.putOpt("device_id", str);
            jSONObject.putOpt("host_aid", str3);
            jSONObject.putOpt("sdk_version", "1.2.20");
            jSONObject.putOpt(Constants.EXTRA_KEY_APP_VERSION, str4);
            jSONObject.putOpt("update_version_code", str5);
            jSONObject.putOpt(Constants.PACKAGE_NAME, packageName);
            jSONObject.putOpt("channel", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.TTSlardarMonitor", "generateSlardarHeader", "org/json/JSONException", ProfileManager.VERSION);
            C11W1.LJFF(LIZ, "generateSlardarHeader", e.getMessage());
        }
        SDKMonitorUtils.initMonitor(contextLIZ, "6103", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.11aH
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final Map<String, String> getCommonParams() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final String getSessionId() {
                return null;
            }
        });
        LIZJ = true;
        SDKMonitorUtils.getInstance("6103");
    }

    @Override // X.C11W0
    public final void LIZ(int i, JSONObject jSONObject) {
        SDKMonitorUtils.getInstance("6103").monitorStatusRate("service_ttdownloader", i, jSONObject);
    }

    public static void LIZJ(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (!LIZJ) {
                synchronized (C19567111aE.class) {
                    if (!LIZJ) {
                        LIZIZ();
                    }
                }
            }
            SDKMonitorUtils.getInstance("6103").monitorEvent(str, jSONObject, jSONObject2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.TTSlardarMonitor", "ttMonitorEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
