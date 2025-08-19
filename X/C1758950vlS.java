package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vlS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758950vlS implements InterfaceC19626311jm {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public C1758950vlS() {
        this(false, false, 7);
    }

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758950vlS) {
            return CheckNpe.checkEqual(((C1758950vlS) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimpleNetworkState:%s,%s,%s", LIZJ());
    }

    public C1758950vlS(boolean z, boolean z2, int i) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? true : z2;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = 0;
    }
}
