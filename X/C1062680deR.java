package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0deR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062680deR {
    public final long LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1062680deR) {
            return CheckNpe.checkEqual(((C1062680deR) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiggState:%s,%s", LIZIZ());
    }

    public final C1062680deR LIZ() {
        C1062680deR c1062680deRLIZJ = LIZJ();
        if (!c1062680deRLIZJ.LIZIZ) {
            return new C1062680deR(c1062680deRLIZJ.LIZ + 1, true);
        }
        return c1062680deRLIZJ;
    }

    public final C1062680deR LIZLLL() {
        C1062680deR c1062680deRLIZJ = LIZJ();
        if (c1062680deRLIZJ.LIZIZ) {
            return new C1062680deR(c1062680deRLIZJ.LIZ - 1, false);
        }
        return c1062680deRLIZJ;
    }

    public final C1062680deR LIZJ() {
        boolean z = this.LIZIZ;
        if (z) {
            if (this.LIZ <= 0) {
                return new C1062680deR(1L, z);
            }
        } else if (this.LIZ < 0) {
            return new C1062680deR(0L, z);
        }
        return this;
    }

    public C1062680deR(long j, boolean z) {
        this.LIZ = j;
        this.LIZIZ = z;
    }
}
