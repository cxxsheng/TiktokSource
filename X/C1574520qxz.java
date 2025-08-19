package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0qxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574520qxz {
    public final Map<String, C1574560qy3> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1574520qxz() {
        String str = null;
        this(str, str, false, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1574520qxz) {
            return CheckNpe.checkEqual(((C1574520qxz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentDataParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1574520qxz(String str, String str2, boolean z, int i) {
        this((i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, null, null, null, null, (i & 64) != 0 ? false : z);
    }

    public C1574520qxz(String str, String str2, String str3, String str4, String str5, Map map, boolean z) {
        this.LIZ = map;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = z;
    }
}
