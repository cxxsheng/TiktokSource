package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zfu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909270zfu {

    @SerializedName("height")
    public final Integer LIZ;

    @SerializedName("offset_type")
    public final Integer LIZIZ;

    @SerializedName("event_trans")
    public final Boolean LIZJ;

    @SerializedName("node_tag")
    public final String LIZLLL;

    @SerializedName("has_separator")
    public final Boolean LJ;

    @SerializedName("separator_color")
    public final String LJFF;

    @SerializedName("separator_height")
    public final Float LJI;

    @SerializedName("separator_margin_left")
    public final Integer LJII;

    @SerializedName("separator_margin_right")
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1909270zfu)) {
            return false;
        }
        C1909270zfu c1909270zfu = (C1909270zfu) obj;
        return Intrinsics.areEqual(this.LIZ, c1909270zfu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1909270zfu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1909270zfu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1909270zfu.LIZLLL) && Intrinsics.areEqual(this.LJ, c1909270zfu.LJ) && Intrinsics.areEqual(this.LJFF, c1909270zfu.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c1909270zfu.LJI) && Intrinsics.areEqual(this.LJII, c1909270zfu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1909270zfu.LJIIIIZZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.LJI;
        int iHashCode7 = (iHashCode6 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJIIIIZZ;
        return iHashCode8 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralPlaceholderData(height=");
        sb.append(this.LIZ);
        sb.append(", offsetType=");
        sb.append(this.LIZIZ);
        sb.append(", eventTrans=");
        sb.append(this.LIZJ);
        sb.append(", nodeTag=");
        sb.append(this.LIZLLL);
        sb.append(", hasSeparator=");
        sb.append(this.LJ);
        sb.append(", separatorColor=");
        sb.append(this.LJFF);
        sb.append(", separatorHeight=");
        sb.append(this.LJI);
        sb.append(", separatorMarginLeft=");
        sb.append(this.LJII);
        sb.append(", separatorMarginRight=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final Float LJI() {
        return this.LJI;
    }

    public final Integer LJII() {
        return this.LJII;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public C1909270zfu() {
        this(null, null, Boolean.FALSE, null, Boolean.FALSE, "", null, null, null);
    }

    public C1909270zfu(Integer num, Integer num2, Boolean bool, String str, Boolean bool2, String str2, Float f, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = bool;
        this.LIZLLL = str;
        this.LJ = bool2;
        this.LJFF = str2;
        this.LJI = f;
        this.LJII = num3;
        this.LJIIIIZZ = num4;
    }
}
