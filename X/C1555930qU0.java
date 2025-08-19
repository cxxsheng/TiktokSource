package X;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qU0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555930qU0 {
    public final int LIZ;
    public final int LIZIZ;
    public final BottomSheetBehavior.BottomSheetCallback LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1555930qU0) {
            return CheckNpe.checkEqual(((C1555930qU0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XScreenConfig:%s,%s,%s", LIZ());
    }

    public C1555930qU0(int i, int i2, BottomSheetBehavior.BottomSheetCallback bottomSheetBehavior) {
        Intrinsics.checkNotNullParameter(bottomSheetBehavior, "bottomSheetBehavior");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = bottomSheetBehavior;
    }
}
