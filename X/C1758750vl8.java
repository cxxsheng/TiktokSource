package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vl8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758750vl8 implements C109M {
    public final float LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758750vl8) {
            return CheckNpe.checkEqual(((C1758750vl8) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GridThreeColumnCardConfig:%s,%s,%s,%s", LIZJ());
    }

    @Override // X.C109M
    public final int LIZ() {
        return this.LIZLLL;
    }

    @Override // X.C109M
    public final int LIZIZ() {
        return this.LIZJ;
    }

    public C1758750vl8(float f, float f2, int i, int i2) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
