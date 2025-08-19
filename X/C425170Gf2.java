package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0Gf2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425170Gf2 {
    public String LIZ;
    public long LIZIZ;
    public final long LIZJ;
    public int LIZLLL;
    public final String LJ;
    public String LJFF;
    public final Map<String, C0L4K> LJI;

    public C425170Gf2() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C425170Gf2) {
            return CheckNpe.checkEqual(((C425170Gf2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TaskData:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C425170Gf2(int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = "";
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = -1;
        this.LJ = "";
        this.LJFF = "";
        this.LJI = linkedHashMap;
    }
}
