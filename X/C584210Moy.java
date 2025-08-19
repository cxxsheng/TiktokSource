package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Moy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584210Moy {

    @SerializedName("top_mall")
    public final C584310Mp8 LIZ;

    @SerializedName("bottom_mall")
    public final C584310Mp8 LIZIZ;

    @SerializedName("page_name")
    public final ArrayList<String> LIZJ;

    @SerializedName("common_request_preload")
    public final Map<String, C584310Mp8> LIZLLL;

    @SerializedName("async_inflate_view")
    public final Map<String, Integer> LJ;

    @SerializedName("mall_enable_animax_pages")
    public final List<String> LJFF;

    @SerializedName("audio_tt_inject_resource_loader")
    public final List<String> LJI;

    @SerializedName("async_inflate_native_view_timing")
    public final Integer LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C584210Moy)) {
            return false;
        }
        C584210Moy c584210Moy = (C584210Moy) obj;
        return Intrinsics.areEqual(this.LIZ, c584210Moy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c584210Moy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c584210Moy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c584210Moy.LIZLLL) && Intrinsics.areEqual(this.LJ, c584210Moy.LJ) && Intrinsics.areEqual(this.LJFF, c584210Moy.LJFF) && Intrinsics.areEqual(this.LJI, c584210Moy.LJI) && Intrinsics.areEqual(this.LJII, c584210Moy.LJII);
    }

    public final int hashCode() {
        C584310Mp8 c584310Mp8 = this.LIZ;
        int iHashCode = (c584310Mp8 == null ? 0 : c584310Mp8.hashCode()) * 31;
        C584310Mp8 c584310Mp82 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c584310Mp82 == null ? 0 : c584310Mp82.hashCode())) * 31;
        ArrayList<String> arrayList = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Map<String, C584310Mp8> map = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Integer> map2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (map2 == null ? 0 : map2.hashCode())) * 31;
        List<String> list = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.LJII;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallListEngineOptConfig(topMall=");
        sb.append(this.LIZ);
        sb.append(", bottomMall=");
        sb.append(this.LIZIZ);
        sb.append(", pageName=");
        sb.append(this.LIZJ);
        sb.append(", commonRequestPreload=");
        sb.append(this.LIZLLL);
        sb.append(", preInflate=");
        sb.append(this.LJ);
        sb.append(", enableAnimaXPages=");
        sb.append(this.LJFF);
        sb.append(", enableAudioTT=");
        sb.append(this.LJI);
        sb.append(", inflateTiming=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C584310Mp8 LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, C584310Mp8> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LJFF;
    }

    public final List<String> LIZLLL() {
        return this.LJI;
    }

    public final Integer LJ() {
        return this.LJII;
    }

    public final ArrayList<String> LJFF() {
        return this.LIZJ;
    }

    public final Map<String, Integer> LJI() {
        return this.LJ;
    }

    public final C584310Mp8 LJII() {
        return this.LIZ;
    }

    public C584210Moy() {
        this(null, null, null, null, null, null, null, null);
    }

    public C584210Moy(C584310Mp8 c584310Mp8, C584310Mp8 c584310Mp82, ArrayList<String> arrayList, Map<String, C584310Mp8> map, Map<String, Integer> map2, List<String> list, List<String> list2, Integer num) {
        this.LIZ = c584310Mp8;
        this.LIZIZ = c584310Mp82;
        this.LIZJ = arrayList;
        this.LIZLLL = map;
        this.LJ = map2;
        this.LJFF = list;
        this.LJI = list2;
        this.LJII = num;
    }
}
