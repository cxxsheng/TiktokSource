package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.ITTNetDepend;
import com.bytedance.ttnet.TTNetInit;
import org.json.JSONObject;

/* renamed from: X.0yy0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882050yy0 {
    public static void LIZ(int i, String str, String str2, JSONObject jSONObject) {
        try {
            ITTNetDepend tTNetDepend = TTNetInit.getTTNetDepend();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("module_type", str);
            if (i != Integer.MAX_VALUE) {
                jSONObject2.put("code", i);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject2.put("message", str2);
            }
            jSONObject2.put("detail_log", jSONObject);
            Logger.debug();
            tTNetDepend.monitorLogSend("ttnet_all_log", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.TTReportAllLog", "reportInternalAllLog", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
