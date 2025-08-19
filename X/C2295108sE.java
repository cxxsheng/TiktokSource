package X;

import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08sE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2295108sE {
    public static final int LIZ() {
        if (SearchLargeFontModelAB.LIZ()) {
            int i = C2173008Wn.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i != 1 && i != 2) {
                return MathKt__MathJVMKt.roundToInt(SearchTools.LJII(14));
            }
            return DuxUnitExtensionKt.dp2px(18);
        }
        return MathKt__MathJVMKt.roundToInt(SearchTools.LJII(14));
    }
}
