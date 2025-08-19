package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashSet;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.030f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8150030f {
    public final String LIZ;
    public final HashSet<String> LIZIZ;
    public final HashSet<String> LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public final JSONObject LJFF;
    public final JSONObject LJI;
    public final JSONObject LJII;

    public C8150030f() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8150030f) {
            return CheckNpe.checkEqual(((C8150030f) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SequenceCoverageStatisticProxy$SequenceCoverageData:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C8150030f(Object obj) {
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        this.LIZ = "";
        this.LIZIZ = hashSet;
        this.LIZJ = hashSet2;
        this.LIZLLL = 0;
        this.LJ = false;
        this.LJFF = jSONObject;
        this.LJI = jSONObject2;
        this.LJII = jSONObject3;
    }
}
