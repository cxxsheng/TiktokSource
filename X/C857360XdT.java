package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XdT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857360XdT {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("style")
    public Integer LIZIZ;

    @SerializedName("btn_text")
    public String LIZJ;

    @SerializedName("enable_drag")
    public Integer LIZLLL;

    @SerializedName("guide_text")
    public String LJ;

    @SerializedName("setting_header_img")
    public String LJFF;

    @SerializedName("allow_aweme_types")
    public List<Integer> LJI;

    @SerializedName("keep_dark")
    public Integer LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C857360XdT)) {
            return false;
        }
        C857360XdT c857360XdT = (C857360XdT) obj;
        return Intrinsics.areEqual(this.LIZ, c857360XdT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c857360XdT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c857360XdT.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c857360XdT.LIZLLL) && Intrinsics.areEqual(this.LJ, c857360XdT.LJ) && Intrinsics.areEqual(this.LJFF, c857360XdT.LJFF) && Intrinsics.areEqual(this.LJI, c857360XdT.LJI) && Intrinsics.areEqual(this.LJII, c857360XdT.LJII);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJI.hashCode()) * 31;
        Integer num4 = this.LJII;
        return iHashCode6 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", style=");
        sb.append(this.LIZIZ);
        sb.append(", btnText=");
        sb.append(this.LIZJ);
        sb.append(", enableDrag=");
        sb.append(this.LIZLLL);
        sb.append(", guideText=");
        sb.append(this.LJ);
        sb.append(", settingHeaderImg=");
        sb.append(this.LJFF);
        sb.append(", allowAwemeTypes=");
        sb.append(this.LJI);
        sb.append(", keepDark=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LJI;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final Integer LJI() {
        return this.LIZIZ;
    }

    public C857360XdT() {
        this(0, 0, "看更多相关推荐", 1, "上拉看更多相关推荐", null, CollectionsKt__CollectionsKt.arrayListOf(0, 4, 55), 0);
    }

    public C857360XdT(Integer num, Integer num2, String str, Integer num3, String str2, String str3, List<Integer> allowAwemeTypes, Integer num4) {
        Intrinsics.checkNotNullParameter(allowAwemeTypes, "allowAwemeTypes");
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = num3;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = allowAwemeTypes;
        this.LJII = num4;
    }
}
