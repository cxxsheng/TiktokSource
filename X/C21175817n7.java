package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17n7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21175817n7 {
    public static final String LIZ(C21177617nP context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        C21170117mC c21170117mC = context.LIZ;
        Context context2 = c21170117mC.LIZ;
        switch (C21175517n4.LIZ[c21170117mC.LIZIZ.ordinal()]) {
            case 1:
            case 2:
            case 3:
                i = R.string.__res_0x7f119a66;
                break;
            case 4:
                i = R.string.__res_0x7f119a65;
                break;
            case 5:
                i = R.string.__res_0x7f119a68;
                break;
            case 6:
                i = R.string.__res_0x7f119a67;
                break;
            default:
                i = R.string.__res_0x7f119a64;
                break;
        }
        String string = context2.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
