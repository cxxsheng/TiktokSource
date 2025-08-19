package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758740vl7 implements C109M {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758740vl7) {
            return CheckNpe.checkEqual(((C1758740vl7) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GridMiniGameConfig:%s,%s,%s", LIZJ());
    }

    @Override // X.C109M
    public final int LIZ() {
        return this.LIZJ;
    }

    @Override // X.C109M
    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C1758740vl7(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
