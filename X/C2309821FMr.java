package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309821FMr {
    public static final boolean LIZ(C1FN2 viewArea, C1FN2 textArea) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(viewArea, "viewArea");
        Intrinsics.checkNotNullParameter(textArea, "textArea");
        double d = textArea.LIZ;
        double d2 = viewArea.LIZ;
        if (d > d2 && d < viewArea.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        double d3 = textArea.LIZIZ;
        if (d3 > d2 && d3 < viewArea.LIZIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        double d4 = textArea.LIZJ;
        if (d4 > viewArea.LIZJ && d4 < viewArea.LIZLLL) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((z && z3) || (z2 && z3)) {
            return true;
        }
        return false;
    }

    public static final C1FN2 LIZIZ(int[] playerLocation, View playerView, C20278514Ge ocrInfo, int i, double d) {
        Intrinsics.checkNotNullParameter(playerLocation, "playerLocation");
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        Intrinsics.checkNotNullParameter(ocrInfo, "ocrInfo");
        double height = playerLocation[1] + ((playerView.getHeight() - d) / 2);
        int i2 = ocrInfo.LIZ;
        double d2 = i;
        double d3 = ((ocrInfo.LIZJ * 1.0d) / i2) * d2;
        double d4 = ((ocrInfo.LJ * 1.0d) / i2) * d2;
        double d5 = ocrInfo.LIZLLL * 1.0d;
        int i3 = ocrInfo.LIZIZ;
        return new C1FN2(d3, d4, ((d5 / i3) * d) + height, (((ocrInfo.LJFF * 1.0d) / i3) * d) + height);
    }
}
