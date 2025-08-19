package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727180uwD {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("msg_date_filter")
    public final Long LIZIZ;

    @SerializedName("max_count")
    public final int LIZJ;

    @SerializedName("max_select_count_toast")
    public final String LIZLLL;

    @SerializedName("publish_preview_tip")
    public final String LJ;

    @SerializedName("hash_tag_list")
    public final List<String> LJFF;

    @SerializedName("white_msg")
    public Map<String, ? extends List<Integer>> LJI;

    @SerializedName("white_ref_msg")
    public Map<String, ? extends List<Integer>> LJII;

    @SerializedName("deny_external_ref_content")
    public Map<String, String> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1727180uwD)) {
            return false;
        }
        C1727180uwD c1727180uwD = (C1727180uwD) obj;
        return this.LIZ == c1727180uwD.LIZ && Intrinsics.areEqual(this.LIZIZ, c1727180uwD.LIZIZ) && this.LIZJ == c1727180uwD.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1727180uwD.LIZLLL) && Intrinsics.areEqual(this.LJ, c1727180uwD.LJ) && Intrinsics.areEqual(this.LJFF, c1727180uwD.LJFF) && Intrinsics.areEqual(this.LJI, c1727180uwD.LJI) && Intrinsics.areEqual(this.LJII, c1727180uwD.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1727180uwD.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Long l = this.LIZIZ;
        int iHashCode = (((i + (l == null ? 0 : l.hashCode())) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LJFF;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, ? extends List<Integer>> map = this.LJI;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, ? extends List<Integer>> map2 = this.LJII;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.LJIIIIZZ;
        return iHashCode6 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", msgDateFilter=");
        sb.append(this.LIZIZ);
        sb.append(", maxCount=");
        sb.append(this.LIZJ);
        sb.append(", maxSelectCountToast=");
        sb.append(this.LIZLLL);
        sb.append(", publishPreviewTip=");
        sb.append(this.LJ);
        sb.append(", hashTagList=");
        sb.append(this.LJFF);
        sb.append(", whiteMsg=");
        sb.append(this.LJI);
        sb.append(", whiteRefMsg=");
        sb.append(this.LJII);
        sb.append(", externalRefDowngrade=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final List<String> LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final Long LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final Map<String, List<Integer>> LJII() {
        return this.LJI;
    }

    public final Map<String, List<Integer>> LJIIIIZZ() {
        return this.LJII;
    }

    public C1727180uwD() {
        this(1, 1753718400L, 50, "已选消息条数大于50，不支持发布作品", "为保护隐私，将不显示精灵和私聊对方的昵称", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"精灵聊天", "小火人说话"}), null, null, null);
    }

    public final void LJIIIZ(Map<String, String> map) {
        this.LJIIIIZZ = map;
    }

    public final void LJIIJ(Map<String, ? extends List<Integer>> map) {
        this.LJI = map;
    }

    public final void LJIIJJI(Map<String, ? extends List<Integer>> map) {
        this.LJII = map;
    }

    public C1727180uwD(int i, Long l, int i2, String str, String str2, List<String> list, Map<String, ? extends List<Integer>> map, Map<String, ? extends List<Integer>> map2, Map<String, String> map3) {
        this.LIZ = i;
        this.LIZIZ = l;
        this.LIZJ = i2;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = list;
        this.LJI = map;
        this.LJII = map2;
        this.LJIIIIZZ = map3;
    }
}
