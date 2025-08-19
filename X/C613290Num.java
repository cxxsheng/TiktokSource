package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Num, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613290Num {
    public final float LIZ;
    public final String LIZIZ;
    public final float LIZJ;

    public C613290Num(float f, String constraintDimensionRatio) {
        Intrinsics.checkNotNullParameter(constraintDimensionRatio, "constraintDimensionRatio");
        this.LIZ = f;
        this.LIZIZ = constraintDimensionRatio;
        this.LIZJ = 1.0f / RangesKt___RangesKt.coerceIn(f, 0.01f, 100.0f);
    }
}
