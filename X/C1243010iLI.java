package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iLI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243010iLI {
    public final Map<String, String> LIZ;
    public final Map<String, String> LIZIZ;
    public final List<String> LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public C1243010iLI() {
        this(null, null, null, null, false, false, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1243010iLI) {
            return CheckNpe.checkEqual(((C1243010iLI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetworkComplianceResult:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1243010iLI(Map map, Map map2, List list, String str, boolean z, boolean z2, int i) {
        map = (i & 1) != 0 ? MapsKt__MapsKt.emptyMap() : map;
        map2 = (i & 2) != 0 ? MapsKt__MapsKt.emptyMap() : map2;
        list = (i & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        str = (i & 8) != 0 ? null : str;
        z = (i & 16) != 0 ? false : z;
        z2 = (i & 32) != 0 ? false : z2;
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = list;
        this.LIZLLL = str;
        this.LJ = z;
        this.LJFF = z2;
    }
}
