package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235130i8a {
    public Long LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public long LJ;

    public C1235130i8a() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235130i8a) {
            return CheckNpe.checkEqual(((C1235130i8a) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Nurse:%s,%s,%s,%s,%s", LIZ());
    }

    public C1235130i8a(int i) {
        this.LIZ = null;
        this.LIZIZ = false;
        this.LIZJ = null;
        this.LIZLLL = 0L;
        this.LJ = 0L;
    }
}
