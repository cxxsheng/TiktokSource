package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322670kPm {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1322670kPm) {
            return CheckNpe.checkEqual(((C1322670kPm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ButtonModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1322670kPm(int i, int i2, int i3, int i4, String leftButtonText, String rightButtonText) {
        Intrinsics.checkNotNullParameter(leftButtonText, "leftButtonText");
        Intrinsics.checkNotNullParameter(rightButtonText, "rightButtonText");
        this.LIZ = leftButtonText;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = rightButtonText;
        this.LJ = i3;
        this.LJFF = i4;
    }
}
