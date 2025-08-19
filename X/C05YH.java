package X;

import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05YH, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05YH {
    public static final String LIZ(int i) {
        int i2 = i / 60;
        int i3 = i2 % 60;
        int i4 = i2 / 60;
        if (i4 > 0) {
            if (i3 > 0) {
                String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11aee8, Integer.valueOf(i4), Integer.valueOf(i3));
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                return strLJJIIJ;
            }
            String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11aee7, Integer.valueOf(i4));
            Intrinsics.checkNotNullExpressionValue(strLJJIIJ2, "getString(...)");
            return strLJJIIJ2;
        }
        String strLJJIIJ3 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11aee9, Integer.valueOf(i3));
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ3, "getString(...)");
        return strLJJIIJ3;
    }
}
