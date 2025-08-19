package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0i6E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233670i6E {
    public final C1233470i5u LIZ;
    public final C1233470i5u LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final transient C1233670i6E LJ;
    public final transient Map<String, Boolean> LJFF;

    public C1233670i6E() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1233670i6E) {
            return CheckNpe.checkEqual(((C1233670i6E) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Bounds:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1233670i6E(C1233470i5u c1233470i5u, C1233470i5u c1233470i5u2, long j, C1233670i6E c1233670i6E, int i) {
        c1233670i6E = (i & 16) != 0 ? null : c1233670i6E;
        LinkedHashMap linkedHashMap = (i & 32) != 0 ? new LinkedHashMap() : null;
        this.LIZ = c1233470i5u;
        this.LIZIZ = c1233470i5u2;
        this.LIZJ = j;
        this.LIZLLL = false;
        this.LJ = c1233670i6E;
        this.LJFF = linkedHashMap;
    }
}
