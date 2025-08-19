package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cN3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013460cN3 {

    @SerializedName("source")
    public final String LIZ;

    @SerializedName("component_status")
    public final List<C968720bCt> LIZIZ;

    @SerializedName("req_param")
    public final Map<String, Object> LIZJ;

    @SerializedName("trigger_extra")
    public final Map<String, Object> LIZLLL;

    @SerializedName("pitaya_trigger_extra")
    public final Map<String, Object> LJ;

    @SerializedName("scenes")
    public final List<C1005970cAy> LJFF;

    @SerializedName("exclude_scenes")
    public final List<C1005970cAy> LJI;

    @SerializedName("last_send_time")
    public final Map<String, Long> LJII;

    @SerializedName("event_version")
    public final String LJIIIIZZ;

    @SerializedName("optimize_link_enable")
    public final boolean LJIIIZ;

    @SerializedName("scene_send_time")
    public final Map<String, Long> LJIIJ;

    @SerializedName("left_sidebar_inner_reach_enable")
    public final boolean LJIIJJI;

    @SerializedName("is_app_foreground")
    public final boolean LJIIL;

    @SerializedName("groupon_inner_reach_enable")
    public final boolean LJIILIIL;

    @SerializedName("groupon_cold_launch_migrate")
    public final boolean LJIILJJIL;

    @SerializedName("delay_request_bubble_msg")
    public final C968590bCg LJIILL;

    @SerializedName("reach_key_version_flag")
    public final int LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1013460cN3)) {
            return false;
        }
        C1013460cN3 c1013460cN3 = (C1013460cN3) obj;
        return Intrinsics.areEqual(this.LIZ, c1013460cN3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1013460cN3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1013460cN3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1013460cN3.LIZLLL) && Intrinsics.areEqual(this.LJ, c1013460cN3.LJ) && Intrinsics.areEqual(this.LJFF, c1013460cN3.LJFF) && Intrinsics.areEqual(this.LJI, c1013460cN3.LJI) && Intrinsics.areEqual(this.LJII, c1013460cN3.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1013460cN3.LJIIIIZZ) && this.LJIIIZ == c1013460cN3.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1013460cN3.LJIIJ) && this.LJIIJJI == c1013460cN3.LJIIJJI && this.LJIIL == c1013460cN3.LJIIL && this.LJIILIIL == c1013460cN3.LJIILIIL && this.LJIILJJIL == c1013460cN3.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c1013460cN3.LJIILL) && this.LJIILLIIL == c1013460cN3.LJIILLIIL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<C968720bCt> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Object> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (map3 == null ? 0 : map3.hashCode())) * 31;
        List<C1005970cAy> list2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C1005970cAy> list3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Map<String, Long> map4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (map4 == null ? 0 : map4.hashCode())) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode9 = (((iHashCode8 + (str == null ? 0 : str.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        Map<String, Long> map5 = this.LJIIJ;
        int iHashCode10 = (((((((((iHashCode9 + (map5 == null ? 0 : map5.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31;
        C968590bCg c968590bCg = this.LJIILL;
        return ((iHashCode10 + (c968590bCg != null ? c968590bCg.hashCode() : 0)) * 31) + this.LJIILLIIL;
    }

    public final String toString() {
        return "MsgReachRequestBody(source=" + this.LIZ + ", componentStatus=" + this.LIZIZ + ", requestParams=" + this.LIZJ + ", triggerExtra=" + this.LIZLLL + ", pitayaTriggerExtra=" + this.LJ + ", scenes=" + this.LJFF + ", scenesExcluded=" + this.LJI + ", lastSendTimes=" + this.LJII + ", eventVersion=" + this.LJIIIIZZ + ", optimizeLinkEnable=" + this.LJIIIZ + ", sceneSendTimes=" + this.LJIIJ + ", leftSidebarInnerReachEnable=" + this.LJIIJJI + ", isAppForeground=" + this.LJIIL + ", grouponInnerReachEnable=" + this.LJIILIIL + ", grouponColdLaunchMigrate=" + this.LJIILJJIL + ", delayRequestBubbleMsg=" + this.LJIILL + ", reachKeyVersionFlag=" + this.LJIILLIIL + ')';
    }

    public final List<C968720bCt> LIZ() {
        return this.LIZIZ;
    }

    public C1013460cN3(String source, List<C968720bCt> list, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, List<C1005970cAy> list2, List<C1005970cAy> list3, Map<String, Long> map4, String str, boolean z, Map<String, Long> map5, boolean z2, boolean z3, boolean z4, boolean z5, C968590bCg c968590bCg, int i) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = list;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = map3;
        this.LJFF = list2;
        this.LJI = list3;
        this.LJII = map4;
        this.LJIIIIZZ = str;
        this.LJIIIZ = z;
        this.LJIIJ = map5;
        this.LJIIJJI = z2;
        this.LJIIL = z3;
        this.LJIILIIL = z4;
        this.LJIILJJIL = z5;
        this.LJIILL = c968590bCg;
        this.LJIILLIIL = i;
    }
}
