package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DCY, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DCY {
    public static boolean LIZ;
    public static int LIZIZ;

    public static C339370DCa LIZ(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "membership");
            if (jSONObject != null) {
                int iOptInt = jSONObject.optInt("membership_status");
                String strOptString = jSONObject.optString("button_text");
                String strOptString2 = jSONObject.optString("join_member_url");
                String string = JSONObjectProtectorUtils.getString(jSONObject, "default_text");
                if (iOptInt > 0) {
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        Intrinsics.checkNotNull(strOptString2);
                        if (strOptString2.length() > 0) {
                            Intrinsics.checkNotNull(string);
                            return new C339370DCa(iOptInt, strOptString, strOptString2, string);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ut.mem22", "con1enumem1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }
}
