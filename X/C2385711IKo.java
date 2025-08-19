package X;

import android.text.TextUtils;
import java.util.List;

/* renamed from: X.1IKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385711IKo {
    public static final boolean LIZ(C2385691IKm c2385691IKm) {
        if (c2385691IKm == null) {
            return false;
        }
        if (c2385691IKm.LIZIZ() != null || c2385691IKm.LIZJ() != null || !TextUtils.isEmpty(c2385691IKm.LJ())) {
            return true;
        }
        C2385721IKp c2385721IKpLIZLLL = c2385691IKm.LIZLLL();
        if (c2385721IKpLIZLLL != null && (!TextUtils.isEmpty(c2385721IKpLIZLLL.LJI()) || !TextUtils.isEmpty(c2385721IKpLIZLLL.LIZIZ()) || c2385721IKpLIZLLL.LIZJ() != null || c2385721IKpLIZLLL.LIZ() != null)) {
            return true;
        }
        List<String> listLIZ = c2385691IKm.LIZ();
        if (listLIZ == null || !C1748690vUu.LIZIZ(listLIZ)) {
            return false;
        }
        return true;
    }
}
