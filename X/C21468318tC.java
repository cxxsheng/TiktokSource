package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18tC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21468318tC {

    @SerializedName("adFrom")
    public final String LIZ;

    @SerializedName("creatorId")
    public final String LIZIZ;

    @SerializedName("rewardAgainConfig")
    public final C2076107y0 LIZJ;

    @SerializedName("businessExtraData")
    public final JsonObject LIZLLL;

    @SerializedName("rit_identity")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21468318tC)) {
            return false;
        }
        C21468318tC c21468318tC = (C21468318tC) obj;
        return Intrinsics.areEqual(this.LIZ, c21468318tC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21468318tC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21468318tC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21468318tC.LIZLLL) && this.LJ == c21468318tC.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C2076107y0 c2076107y0 = this.LIZJ;
        int iHashCode2 = (iHashCode + (c2076107y0 == null ? 0 : c2076107y0.hashCode())) * 31;
        JsonObject jsonObject = this.LIZLLL;
        return ((iHashCode2 + (jsonObject != null ? jsonObject.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsBridgeParamsModel(adFrom=");
        sb.append(this.LIZ);
        sb.append(", creatorId=");
        sb.append(this.LIZIZ);
        sb.append(", rewardAgainConfig=");
        sb.append(this.LIZJ);
        sb.append(", businessExtraData=");
        sb.append(this.LIZLLL);
        sb.append(", ritIdentity=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final C2076107y0 LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public C21468318tC() {
        this("", "", null, null, 0);
    }

    public final boolean LJFF() {
        C2076107y0 c2076107y0;
        if (((this.LIZ.length() > 0 && this.LIZIZ.length() > 0) || this.LJ > 0) && ((c2076107y0 = this.LIZJ) == null || c2076107y0.LIZLLL())) {
            return true;
        }
        return false;
    }

    public C21468318tC(String adFrom, String creatorId, C2076107y0 c2076107y0, JsonObject jsonObject, int i) {
        Intrinsics.checkNotNullParameter(adFrom, "adFrom");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        this.LIZ = adFrom;
        this.LIZIZ = creatorId;
        this.LIZJ = c2076107y0;
        this.LIZLLL = jsonObject;
        this.LJ = i;
    }
}
