package X;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271861DpN {
    public static int LIZ;
    public static int LIZIZ;

    public static final int LIZ(Context context) {
        double d;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Pair<Integer, Integer> pairLIZIZ = LIZIZ(context);
        int iIntValue = pairLIZIZ.getFirst().intValue();
        int iIntValue2 = pairLIZIZ.getSecond().intValue();
        if (iIntValue != 0 && iIntValue2 != 0) {
            double d2 = iIntValue / iIntValue2;
            double dLIZ = iIntValue2 - C2271821DpJ.LIZJ().LIZ();
            if (d2 <= 0.5d) {
                d = 0.843d;
            } else {
                d = 0.835d;
            }
            return (int) (dLIZ * d);
        }
        return 0;
    }

    public static final Pair<Integer, Integer> LIZIZ(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (LIZ > 0 && (i = LIZIZ) > 0) {
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(LIZ));
        }
        Display defaultDisplay = ((Activity) context).getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        LIZ = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        LIZIZ = i2;
        return new Pair<>(Integer.valueOf(i2), Integer.valueOf(LIZ));
    }
}
