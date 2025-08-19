package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1EpP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297361EpP {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ = 0.0f;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2297361EpP) {
            return CheckNpe.checkEqual(((C2297361EpP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollBarTheme:%s,%s,%s,%s", LIZ());
    }

    public C2297361EpP(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZLLL = i3;
    }
}
