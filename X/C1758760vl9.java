package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vl9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758760vl9 implements C109M {
    public final float LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758760vl9) {
            return CheckNpe.checkEqual(((C1758760vl9) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GridMultiColumnCardConfig:%s,%s,%s", LIZJ());
    }

    @Override // X.C109M
    public final int LIZ() {
        return this.LIZJ;
    }

    @Override // X.C109M
    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C1758760vl9(float f, int i, int i2) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
