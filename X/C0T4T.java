package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0T4T, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T4T {
    public final List<C0TRE> LIZ;
    public final List<C0TRG> LIZIZ;
    public final List<C0TRF> LIZJ;
    public final List<C0TRD> LIZLLL;

    public C0T4T() {
        this(null);
    }

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T4T) {
            return CheckNpe.checkEqual(((C0T4T) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoQualityLifeCycleParams:%s,%s,%s,%s", LIZJ());
    }

    public final List<C0TRD> LIZ() {
        return this.LIZLLL;
    }

    public final List<C0TRF> LIZIZ() {
        return this.LIZJ;
    }

    public final List<C0TRE> LIZLLL() {
        return this.LIZ;
    }

    public final List<C0TRG> LJ() {
        return this.LIZIZ;
    }

    public C0T4T(Object obj) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        this.LIZ = arrayList;
        this.LIZIZ = arrayList2;
        this.LIZJ = arrayList3;
        this.LIZLLL = arrayList4;
    }
}
