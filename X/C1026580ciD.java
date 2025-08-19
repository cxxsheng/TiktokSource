package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026580ciD {

    @SerializedName("use_actions_n_min")
    public final Integer LIZ;

    @SerializedName("use_implicit_product")
    public final Integer LIZIZ;

    @SerializedName("force_insert")
    public final Integer LIZJ;

    @SerializedName("similar_recommend")
    public final Integer LIZLLL;

    @SerializedName("traffic_from")
    public final String LJ;

    @SerializedName("same_block_name")
    public final String LJFF;

    @SerializedName("same_scene_id")
    public final String LJI;

    @SerializedName("tab_id")
    public final String LJII;

    @SerializedName("is_strongly_recommend")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1026580ciD)) {
            return false;
        }
        C1026580ciD c1026580ciD = (C1026580ciD) obj;
        return Intrinsics.areEqual(this.LIZ, c1026580ciD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1026580ciD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1026580ciD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1026580ciD.LIZLLL) && Intrinsics.areEqual(this.LJ, c1026580ciD.LJ) && Intrinsics.areEqual(this.LJFF, c1026580ciD.LJFF) && Intrinsics.areEqual(this.LJI, c1026580ciD.LJI) && Intrinsics.areEqual(this.LJII, c1026580ciD.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1026580ciD.LJIIIIZZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NMinConfig(useActionsNMin=");
        sb.append(this.LIZ);
        sb.append(", useImplicitProduct=");
        sb.append(this.LIZIZ);
        sb.append(", forceInsert=");
        sb.append(this.LIZJ);
        sb.append(", similarRecommend=");
        sb.append(this.LIZLLL);
        sb.append(", trafficFrom=");
        sb.append(this.LJ);
        sb.append(", sameBlockName=");
        sb.append(this.LJFF);
        sb.append(", sameSceneId=");
        sb.append(this.LJI);
        sb.append(", tabId=");
        sb.append(this.LJII);
        sb.append(", isStronglyRecommend=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final Integer LJI() {
        return this.LIZ;
    }

    public final Integer LJII() {
        return this.LIZIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public C1026580ciD() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C1026580ciD(Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, String str3, String str4, String str5) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
    }
}
