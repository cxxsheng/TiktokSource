package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e2U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077590e2U {

    @SerializedName("clear_cache_key")
    public final String LIZ;

    @SerializedName("need_show")
    public final Integer LIZIZ;

    @SerializedName("hot_comment_digg_count")
    public final Integer LIZJ;

    @SerializedName("hot_comment_show_min_interval")
    public final Integer LIZLLL;

    @SerializedName("hot_comment_guide_mix_count")
    public Integer LJ;

    @SerializedName("hot_comment_guide_icon_list")
    public final List<String> LJFF;

    @SerializedName("hot_comment_guide_title")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1077590e2U)) {
            return false;
        }
        C1077590e2U c1077590e2U = (C1077590e2U) obj;
        return Intrinsics.areEqual(this.LIZ, c1077590e2U.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1077590e2U.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1077590e2U.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1077590e2U.LIZLLL) && Intrinsics.areEqual(this.LJ, c1077590e2U.LJ) && Intrinsics.areEqual(this.LJFF, c1077590e2U.LJFF) && Intrinsics.areEqual(this.LJI, c1077590e2U.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        List<String> list = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LJI;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotComment(clearCacheKey=");
        sb.append(this.LIZ);
        sb.append(", needShow=");
        sb.append(this.LIZIZ);
        sb.append(", diggCount=");
        sb.append(this.LIZJ);
        sb.append(", minInterval=");
        sb.append(this.LIZLLL);
        sb.append(", mixCount=");
        sb.append(this.LJ);
        sb.append(", iconList=");
        sb.append(this.LJFF);
        sb.append(", guideTitle=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final List<String> LIZLLL() {
        return this.LJFF;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public final Integer LJFF() {
        return this.LJ;
    }

    public final Integer LJI() {
        return this.LIZIZ;
    }

    public C1077590e2U() {
        this(null, 0, 0, 0, 0, CollectionsKt__CollectionsJVMKt.listOf("https://tosv.byted.org/obj/eden-internal/uhpqbfnuhr/comment/origin_img_v2_0ae347fe-824f-4954-b80c-441f8334114g.png"), "有热评");
    }

    public C1077590e2U(String str, Integer num, Integer num2, Integer num3, Integer num4, List<String> list, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
        this.LJFF = list;
        this.LJI = str2;
    }
}
