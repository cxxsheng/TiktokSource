package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.statistics.PasteEditMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054320dQx {
    public static PasteEditMethod LIZ(FragmentActivity fragmentActivity, String str, String str2) {
        if (fragmentActivity != null && str != null && str.length() != 0) {
            C1054330dQy c1054330dQy = C1047380dFl.LIZ(fragmentActivity).b;
            if (str == null) {
                c1054330dQy.getClass();
            } else {
                C1054350dR0 c1054350dR0 = (C1054350dR0) ((LinkedHashMap) c1054330dQy.LIZ).get(C1054330dQy.LIZ(str, str2));
                if (c1054350dR0 != null) {
                    if (!c1054350dR0.LIZ) {
                        return PasteEditMethod.NON_PASTE;
                    }
                    if (Intrinsics.areEqual(c1054350dR0.LIZIZ, Boolean.TRUE)) {
                        return PasteEditMethod.EDIT_WITH_PASTE;
                    }
                    return PasteEditMethod.PURE_PASTE;
                }
            }
            return PasteEditMethod.NON_PASTE;
        }
        return PasteEditMethod.UNKNOWN;
    }
}
