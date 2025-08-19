package X;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XsI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC866550XsI {
    public final float LIZ;

    public final String toString() {
        if (Intrinsics.areEqual(this, C866590XsM.LIZIZ)) {
            return "FontNotSet";
        }
        if (Intrinsics.areEqual(this, C866560XsJ.LIZIZ)) {
            return "Font100";
        }
        if (Intrinsics.areEqual(this, C866570XsK.LIZIZ)) {
            return "Font115";
        }
        if (Intrinsics.areEqual(this, C866580XsL.LIZIZ)) {
            return "Font130";
        }
        throw new NoWhenBranchMatchedException();
    }

    public AbstractC866550XsI(float f) {
        this.LIZ = f;
    }
}
