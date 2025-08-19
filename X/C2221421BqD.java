package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.1BqD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221421BqD {
    public static final C2221421BqD LJI = new C2221421BqD(null, 0, 63);
    public final C2221491BqK LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Map<C2221271Bpy, Long> LIZLLL;
    public final Map<C2221271Bpy, Long> LJ;
    public final long LJFF;

    public C2221421BqD() {
        this(null, 0L, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2221421BqD) {
            return CheckNpe.checkEqual(((C2221421BqD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GkFSCDCStatistics:%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2221421BqD(C2221491BqK c2221491BqK, long j, int i) {
        Map mapEmptyMap;
        long j2 = j;
        C2221491BqK c2221491BqK2 = (i & 1) != 0 ? C2221491BqK.LIZLLL : c2221491BqK;
        if ((i & 8) != 0) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        } else {
            mapEmptyMap = null;
        }
        this(c2221491BqK2, 0, 0, mapEmptyMap, (i & 16) != 0 ? MapsKt__MapsKt.emptyMap() : null, (i & 32) != 0 ? 0L : j2);
    }

    public C2221421BqD(C2221491BqK c2221491BqK, int i, int i2, Map<C2221271Bpy, Long> map, Map<C2221271Bpy, Long> map2, long j) {
        this.LIZ = c2221491BqK;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = map;
        this.LJ = map2;
        this.LJFF = j;
    }
}
