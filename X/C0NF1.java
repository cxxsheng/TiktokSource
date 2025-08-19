package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0NF1, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NF1 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        JSONObject jSONObject;
        if (str == null) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNull(uri);
            String strLJFF = C028B.LJFF(uri, "need_recovery");
            String str2 = "0";
            if (strLJFF == null) {
                strLJFF = "0";
            }
            String strLJFF2 = C028B.LJFF(uri, "recovery_target");
            String str3 = "";
            if (strLJFF2 == null) {
                strLJFF2 = "";
            }
            if (TextUtils.equals(strLJFF, "0") || strLJFF2.length() == 0) {
                return false;
            }
            String strLJFF3 = C028B.LJFF(uri, "delivery_value");
            if (strLJFF3 == null) {
                strLJFF3 = "";
            }
            String strLJFF4 = C028B.LJFF(uri, "show_small_window");
            if (strLJFF4 != null) {
                str2 = strLJFF4;
            }
            if (strLJFF3.length() == 0 && TextUtils.equals(str2, ProfileManager.VERSION)) {
                return false;
            }
            if (TextUtils.equals("iesec_payment_success_page", strLJFF2)) {
                try {
                    String strLJFF5 = C028B.LJFF(uri, "recovery_target_params");
                    if (strLJFF5 != null) {
                        str3 = strLJFF5;
                    }
                    jSONObject = new JSONObject(str3);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.uti.mal9", "checkShouldShow$aweme_shopping_release", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                C0NH2.u.getClass();
                String strLIZ = C0NH3.LIZ(jSONObject);
                if ((StringsKt__StringsKt.contains$default((CharSequence) "1001|1005", (CharSequence) strLIZ, false, 2, (Object) null) && strLJFF3.length() == 0) || strLIZ == null || strLIZ.length() == 0 || Intrinsics.areEqual(C028B.LJFF(uri, "show_recovery_after_page_dismiss"), ProfileManager.VERSION)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.uti.mal9", "checkShouldShow$aweme_shopping_release", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
