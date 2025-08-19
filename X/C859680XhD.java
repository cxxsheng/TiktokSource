package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.exp.EntertainmentLargeFontAdaptationExp;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XhD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859680XhD {
    public static final C859610Xh6 LIZ(String colorString, ArrayList dataList) {
        float f;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(colorString));
        int i = C775330UMu.LIZ[EntertainmentLargeFontAdaptationExp.LIZ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    f = 17.0f;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                f = 15.0f;
            }
        } else {
            f = 13.0f;
        }
        return new C859610Xh6(new C859660XhB(numValueOf, Float.valueOf(f), null, 12), new C859600Xh5(5000L, 5), new C859620Xh7(dataList), null, false, 0, null, 422);
    }
}
