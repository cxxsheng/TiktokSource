package X;

import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368290lbM {
    public static final boolean LIZ(FilterBean filterBean, C1368780lc9 c1368780lc9) {
        Intrinsics.checkNotNullParameter(c1368780lc9, "<this>");
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        if (c1368780lc9.LIZ == filterBean.getId() && Intrinsics.areEqual(c1368780lc9.LIZLLL, filterBean.getCategoryKey())) {
            return true;
        }
        return false;
    }
}
