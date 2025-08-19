package X;

import com.ss.android.ugc.aweme.search.monitor.experiment.SearchFastSlowSlideAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z9M, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z9M {
    public static boolean LIZ(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        if (SearchFastSlowSlideAB.LIZ() && C232100oG.LIZIZ.contains(tabType)) {
            return true;
        }
        return false;
    }
}
