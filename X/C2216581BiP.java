package X;

import com.dragon.reader.lib.support.framechange.PageChange;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1BiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216581BiP {
    public final PageChange LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2216581BiP) {
            return CheckNpe.checkEqual(((C2216581BiP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TurnPageArgs:%s,%s,%s,%s,%s", LIZ());
    }

    public C2216581BiP() {
        this(new PageChange(false, false, 3, null), false, false, false, -1);
    }

    public C2216581BiP(PageChange pageChange, boolean z, boolean z2, boolean z3, int i) {
        this.LIZ = pageChange;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = i;
    }
}
