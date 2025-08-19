package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.CommonEventDelivererLancet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C596402Ed {
    public static void LIZ(String str, String... strArr) {
        if (CommonEventDelivererLancet.isSampleLogType("morpheus_log", null) != 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("tag", str);
                for (int i = 0; i < strArr.length; i++) {
                    jSONObject.putOpt("msg" + i, strArr[i]);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.rep7.MorpheusLogReporter", "com_bytedance_morpheus_mira_reporter_MorpheusLogReporter__report$___twin___", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            MonitorUtils.monitorCommonLog("morpheus_log", jSONObject);
        }
    }
}
