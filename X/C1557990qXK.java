package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qXK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557990qXK {
    public long LIZ;
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public final int LJ;

    public C1557990qXK() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1557990qXK) {
            return CheckNpe.checkEqual(((C1557990qXK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdRouterParams$CommonData:%s,%s,%s,%s,%s", LIZ());
    }

    public C1557990qXK(int i) {
        this.LIZ = 0L;
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = 0;
        this.LJ = 0;
    }
}
