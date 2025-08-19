package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j44, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270770j44 {

    @SerializedName("from_page")
    public final List<String> LIZ;

    @SerializedName("current_scene_first")
    public final List<String> LIZIZ;

    @SerializedName("current_page_scene")
    public final Map<String, Map<String, String>> LIZJ;

    @SerializedName("scene_main")
    public final List<String> LIZLLL;

    @SerializedName("scene_publish")
    public final List<String> LJ;

    @SerializedName("scene_shopping")
    public final List<String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1270770j44)) {
            return false;
        }
        C1270770j44 c1270770j44 = (C1270770j44) obj;
        return Intrinsics.areEqual(this.LIZ, c1270770j44.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1270770j44.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1270770j44.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1270770j44.LIZLLL) && Intrinsics.areEqual(this.LJ, c1270770j44.LJ) && Intrinsics.areEqual(this.LJFF, c1270770j44.LJFF);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, Map<String, String>> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        List<String> list3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.LJFF;
        return iHashCode5 + (list5 != null ? list5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScenePermissionPreloadSetting(fromPage=");
        sb.append(this.LIZ);
        sb.append(", currentSceneFirst=");
        sb.append(this.LIZIZ);
        sb.append(", currentPageScene=");
        sb.append(this.LIZJ);
        sb.append(", sceneMain=");
        sb.append(this.LIZLLL);
        sb.append(", scenePublish=");
        sb.append(this.LJ);
        sb.append(", sceneShopping=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Map<String, String>> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final List<String> LJ() {
        return this.LJ;
    }

    public final List<String> LJFF() {
        return this.LJFF;
    }

    public C1270770j44() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1270770j44(List<String> list, List<String> list2, Map<String, ? extends Map<String, String>> map, List<String> list3, List<String> list4, List<String> list5) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = map;
        this.LIZLLL = list3;
        this.LJ = list4;
        this.LJFF = list5;
    }
}
