package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.14W0, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14W0 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final JSONObject LJFF;
    public final Set<String> LJI;
    public final boolean LJII;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), this.LJFF, this.LJI, Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14W0) {
            return CheckNpe.checkEqual(((C14W0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MonitorProcessor$MonitorProcessorResult:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C14W0(boolean z, boolean z2, String str, String str2, int i, JSONObject jSONObject, Set<String> set, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i;
        this.LJFF = jSONObject;
        this.LJI = set;
        this.LJII = z3;
    }
}
