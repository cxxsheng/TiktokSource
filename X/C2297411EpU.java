package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1EpU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297411EpU {
    public int LIZ = -1;
    public int LIZIZ = -1;
    public float LIZJ;
    public final int LIZLLL;
    public final CharSequence LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2297411EpU) {
            return CheckNpe.checkEqual(((C2297411EpU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TablePlugin2$Cell:%s,%s", LIZ());
    }

    public C2297411EpU(int i, C2299111EsE c2299111EsE) {
        this.LIZLLL = i;
        this.LJ = c2299111EsE;
    }
}
