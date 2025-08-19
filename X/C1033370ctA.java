package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ctA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033370ctA {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public C1033370ctA() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1033370ctA) {
            return CheckNpe.checkEqual(((C1033370ctA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomUpConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1033370ctA(int i) {
        this(true, false, 0, 0, (int) (0 * 0.73f));
    }

    public C1033370ctA(boolean z, boolean z2, int i, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
