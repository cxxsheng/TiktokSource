package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0LPP, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LPP {
    public static void LIZ(String str, String str2, String str3) throws JSONException {
        if (str3 == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sp_value_size", str3.length());
            jSONObject.put("sp_file_name", str);
            jSONObject.put("sp_key", str2);
            TerminalMonitor.monitorCommonLog("sp_put_big_size_value", "sp_put_big_size_value", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.sha41", "mopubigsispva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
