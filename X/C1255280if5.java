package X;

import android.app.ApplicationExitInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0if5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255280if5 {
    public static void LIZ(JSONObject jSONObject) {
        try {
            List<ApplicationExitInfo> listLIZIZ = C1255310if8.LIZIZ();
            if (listLIZIZ == null) {
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("custom");
            long jOptLong = jSONObject.optLong("crash_time");
            int iOptInt = jSONObject.optInt("pid");
            String strOptString = jSONObject.optString("process_name");
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            for (ApplicationExitInfo applicationExitInfo : listLIZIZ) {
                if (applicationExitInfo.getProcessName().equals(strOptString) && iOptInt == applicationExitInfo.getPid()) {
                    long timestamp = applicationExitInfo.getTimestamp() - jOptLong;
                    if (timestamp > 0 && timestamp <= 30000) {
                        if (applicationExitInfo.getReason() == 6) {
                            sb3.append(applicationExitInfo.getDescription() + Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb.append(applicationExitInfo.getReason() + Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb2.append("timestamp=" + applicationExitInfo.getTimestamp());
                        sb2.append(" crash_pid=" + iOptInt);
                        sb2.append(" crash_time=" + jOptLong + " \n");
                        sb2.append(applicationExitInfo);
                        sb2.append("\n");
                    }
                }
            }
            if (sb2.length() > 0) {
                jSONObjectOptJSONObject.put("history_exit_process_list", sb2);
            }
            jSONObject.put("exit_reason", sb);
            if (sb3.length() > 0) {
                jSONObject.put("anr_reason_from_exit", sb3);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.terminate.AnrHistoryProcessExitParser", "parseProcessExitReason", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
