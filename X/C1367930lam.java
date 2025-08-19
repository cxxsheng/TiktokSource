package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterApplyMode;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterSeparateApplicationBtnFunction;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367930lam {
    public static final int LIZIZ(InfiniFilterSeparateApplicationBtnFunction infiniFilterSeparateApplicationBtnFunction) {
        Intrinsics.checkNotNullParameter(infiniFilterSeparateApplicationBtnFunction, "<this>");
        int i = C1367920lal.LIZ[infiniFilterSeparateApplicationBtnFunction.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return R.drawable.__res_0x7f08333a;
            }
            throw new NoWhenBranchMatchedException();
        }
        return 0;
    }

    public static final InfiniFilterSeparateApplicationBtnFunction LIZJ(FilterApplyMode filterApplyMode) {
        Intrinsics.checkNotNullParameter(filterApplyMode, "<this>");
        int i = C1367920lal.LIZIZ[filterApplyMode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return InfiniFilterSeparateApplicationBtnFunction.APPLY_TO_ALL;
            }
            throw new NoWhenBranchMatchedException();
        }
        return InfiniFilterSeparateApplicationBtnFunction.TO_SEPARATE_APPLICATION_PAGE;
    }

    public static final int LIZ(InfiniFilterSeparateApplicationBtnFunction infiniFilterSeparateApplicationBtnFunction, boolean z) {
        Intrinsics.checkNotNullParameter(infiniFilterSeparateApplicationBtnFunction, "<this>");
        int i = C1367920lal.LIZ[infiniFilterSeparateApplicationBtnFunction.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (z) {
                    return R.drawable.__res_0x7f08333b;
                }
                return 0;
            }
            throw new NoWhenBranchMatchedException();
        }
        return R.drawable.__res_0x7f083338;
    }
}
