package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0heN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1216400heN {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final JSONObject LJIIIIZZ;
    public final Integer LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1216400heN() {
        this(0, (String) null, (boolean) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (JSONObject) (0 == true ? 1 : 0), 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1216400heN)) {
            return false;
        }
        C1216400heN c1216400heN = (C1216400heN) obj;
        return this.LIZ == c1216400heN.LIZ && Intrinsics.areEqual(this.LIZIZ, c1216400heN.LIZIZ) && this.LIZJ == c1216400heN.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1216400heN.LIZLLL) && Intrinsics.areEqual(this.LJ, c1216400heN.LJ) && Intrinsics.areEqual(this.LJFF, c1216400heN.LJFF) && Intrinsics.areEqual(this.LJI, c1216400heN.LJI) && Intrinsics.areEqual(this.LJII, c1216400heN.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1216400heN.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1216400heN.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        JSONObject jSONObject = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicMobParam(order=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", feMob=");
        sb.append(this.LIZJ);
        sb.append(", searchId=");
        sb.append(this.LIZLLL);
        sb.append(", searchResultId=");
        sb.append(this.LJ);
        sb.append(", enterMethod=");
        sb.append(this.LJFF);
        sb.append(", prePage=");
        sb.append(this.LJI);
        sb.append(", searchKeyWord=");
        sb.append(this.LJII);
        sb.append(", searchLogExtra=");
        sb.append(this.LJIIIIZZ);
        sb.append(", rank=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1216400heN(int i, String enterFrom, boolean z, String searchId, String searchResultId, String enterMethod, String prePage, String searchKeyWord, JSONObject jSONObject, Integer num) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(searchResultId, "searchResultId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(prePage, "prePage");
        Intrinsics.checkNotNullParameter(searchKeyWord, "searchKeyWord");
        this.LIZ = i;
        this.LIZIZ = enterFrom;
        this.LIZJ = z;
        this.LIZLLL = searchId;
        this.LJ = searchResultId;
        this.LJFF = enterMethod;
        this.LJI = prePage;
        this.LJII = searchKeyWord;
        this.LJIIIIZZ = jSONObject;
        this.LJIIIZ = num;
    }

    public /* synthetic */ C1216400heN(int i, String str, boolean z, String str2, String str3, String str4, String str5, String str6, JSONObject jSONObject, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) == 0 ? str6 : "", (i2 & 256) != 0 ? null : jSONObject, (Integer) null);
    }
}
