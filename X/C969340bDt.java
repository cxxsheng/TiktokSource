package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969340bDt {

    @SerializedName("fragment_list")
    public final List<String> LIZ;

    @SerializedName("ignore_page_name_list")
    public final List<String> LIZIZ;

    @SerializedName("url_position_list")
    public final Map<String, List<String>> LIZJ;

    @SerializedName("scene_config")
    public final Map<String, Map<String, String>> LIZLLL;

    @SerializedName("page_scenes")
    public final Map<String, List<String>> LJ;

    @SerializedName("jsb_scenes")
    public final Map<String, List<String>> LJFF;

    @SerializedName("interested_jsb")
    public final Set<String> LJI;

    @SerializedName("ignore_activity_fragment")
    public final Set<String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969340bDt)) {
            return false;
        }
        C969340bDt c969340bDt = (C969340bDt) obj;
        return Intrinsics.areEqual(this.LIZ, c969340bDt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969340bDt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c969340bDt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c969340bDt.LIZLLL) && Intrinsics.areEqual(this.LJ, c969340bDt.LJ) && Intrinsics.areEqual(this.LJFF, c969340bDt.LJFF) && Intrinsics.areEqual(this.LJI, c969340bDt.LJI) && Intrinsics.areEqual(this.LJII, c969340bDt.LJII);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, List<String>> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Map<String, String>> map2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, List<String>> map3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, List<String>> map4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Set<String> set = this.LJI;
        int iHashCode7 = (iHashCode6 + (set == null ? 0 : set.hashCode())) * 31;
        Set<String> set2 = this.LJII;
        return iHashCode7 + (set2 != null ? set2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageContainerDataNew(fragmentList=");
        sb.append(this.LIZ);
        sb.append(", ignorePageNameList=");
        sb.append(this.LIZIZ);
        sb.append(", urlPositionList=");
        sb.append(this.LIZJ);
        sb.append(", sceneConfig=");
        sb.append(this.LIZLLL);
        sb.append(", pageScenes=");
        sb.append(this.LJ);
        sb.append(", jsbScenes=");
        sb.append(this.LJFF);
        sb.append(", interestedJSBs=");
        sb.append(this.LJI);
        sb.append(", ignoreActivityOrFragment=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final Set<String> LIZIZ() {
        return this.LJII;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final Set<String> LIZLLL() {
        return this.LJI;
    }

    public final Map<String, List<String>> LJ() {
        return this.LJFF;
    }

    public final Map<String, List<String>> LJFF() {
        return this.LJ;
    }

    public final Map<String, Map<String, String>> LJI() {
        return this.LIZLLL;
    }

    public final Map<String, List<String>> LJII() {
        return this.LIZJ;
    }

    public C969340bDt() {
        this(null, null, null, null, null, null, null, null);
    }

    public C969340bDt(List<String> list, List<String> list2, Map<String, List<String>> map, Map<String, Map<String, String>> map2, Map<String, List<String>> map3, Map<String, List<String>> map4, Set<String> set, Set<String> set2) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = map3;
        this.LJFF = map4;
        this.LJI = set;
        this.LJII = set2;
    }
}
