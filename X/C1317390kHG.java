package X;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317390kHG {
    public static final double LIZ(C1317500kHR c1317500kHR) {
        Intrinsics.checkNotNullParameter(c1317500kHR, "<this>");
        double dPow = 0.0d;
        while (c1317500kHR.LIZJ.iterator().hasNext()) {
            dPow += ((float) Math.pow(TimeUnit.MILLISECONDS.toMinutes(((C1316590kFy) r6.next()).LJ()), 2)) / 100.0f;
        }
        return dPow;
    }

    public static final long LIZIZ(C1317500kHR c1317500kHR, TimeUnit desiredUnit) {
        Intrinsics.checkNotNullParameter(c1317500kHR, "<this>");
        Intrinsics.checkNotNullParameter(desiredUnit, "desiredUnit");
        return desiredUnit.convert(c1317500kHR.LIZIZ, TimeUnit.MILLISECONDS);
    }
}
