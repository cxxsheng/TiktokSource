package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0iZY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251850iZY {
    public final String[] LIZ;
    public final String[] LIZIZ;
    public final JSONObject LIZJ;

    public C1251850iZY(JSONArray jSONArray) {
        try {
            this.LIZ = jSONArray.optString(0).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            this.LIZIZ = jSONArray.optString(1).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            this.LIZJ = new JSONObject();
            for (int i = 2; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!"".equals(strOptString)) {
                    String[] strArrSplit = strOptString.split(Constants.COLON_SEPARATOR);
                    if (strArrSplit.length == 2) {
                        this.LIZJ.putOpt(strArrSplit[0], strArrSplit[1]);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.npth_repair.ut.RepairPortrait", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static boolean LIZ(String str, String[] strArr) {
        if (strArr == null || strArr.length == 0 || "none".equals(strArr[0])) {
            return false;
        }
        if ("all".equals(strArr[0])) {
            return true;
        }
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }
}
