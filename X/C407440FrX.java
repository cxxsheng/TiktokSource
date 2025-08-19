package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0FrX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407440FrX {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        boolean z;
        boolean z2 = false;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            String strOptString = new JSONObject(str).optString("is_ecom_live", "");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                z2 = true;
            }
            if (!z2) {
                strOptString = null;
            }
            if (strOptString == null) {
                return null;
            }
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.liv301", "gisecliv", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
