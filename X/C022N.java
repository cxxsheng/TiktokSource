package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.022N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C022N {

    @SerializedName("flame_num_for_one_click")
    public final int LIZ;

    @SerializedName("flame_long_click_inter")
    public final long LIZIZ;

    @SerializedName("flame_softlayer_enable")
    public final boolean LIZJ;

    @SerializedName("host_flame_list_schema")
    public final String LIZLLL;

    @SerializedName("guest_flame_list_schema")
    public final String LJ;

    @SerializedName("send_flame_panel_info")
    public final ArrayList<C022O> LJFF;

    @SerializedName("flame_anim_downgrade")
    public final C443201hD LJI;

    @SerializedName("flame_animation_middle_text_visible")
    public final boolean LJII;

    @SerializedName("flame_page_schema")
    public final String LJIIIIZZ;

    @SerializedName("enable_show_flame_number_host_send_flame_button")
    public final boolean LJIIIZ;

    @SerializedName("enable_flame_pendant_refresh_daily")
    public final boolean LJIIJ;

    @SerializedName("enable_flame_pendant_refresh_account_switch")
    public final boolean LJIIJJI;

    @SerializedName("enable_flame_pendant_refresh_network_change")
    public final boolean LJIIL;

    @SerializedName("enable_flame_pendant_cold_launch_cache")
    public final boolean LJIILIIL;

    @SerializedName("guest_flame_list_schema_new")
    public final String LJIILJJIL;

    public C022N() {
        this(0, 0L, false, null, null, null, null, false, null, false, false, false, false, false, null, 32767, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C022N)) {
            return false;
        }
        C022N c022n = (C022N) obj;
        return this.LIZ == c022n.LIZ && this.LIZIZ == c022n.LIZIZ && this.LIZJ == c022n.LIZJ && Intrinsics.areEqual(this.LIZLLL, c022n.LIZLLL) && Intrinsics.areEqual(this.LJ, c022n.LJ) && Intrinsics.areEqual(this.LJFF, c022n.LJFF) && Intrinsics.areEqual(this.LJI, c022n.LJI) && this.LJII == c022n.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c022n.LJIIIIZZ) && this.LJIIIZ == c022n.LJIIIZ && this.LJIIJ == c022n.LJIIJ && this.LJIIJJI == c022n.LJIIJJI && this.LJIIL == c022n.LJIIL && this.LJIILIIL == c022n.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c022n.LJIILJJIL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int iHashCode = (((((((i + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        ArrayList<C022O> arrayList = this.LJFF;
        return ((((((((((((((((((iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31) + this.LJI.hashCode()) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ.hashCode()) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + this.LJIILJJIL.hashCode();
    }

    public final String toString() {
        return "FlameConfig(flameNumForOneClick=" + this.LIZ + ", flameLongClickInter=" + this.LIZIZ + ", flameSoftLayerEnable=" + this.LIZJ + ", hostFlameListSchema=" + this.LIZLLL + ", hostCommentFlameListSchema=" + this.LJ + ", sendFlamePanelInfoList=" + this.LJFF + ", flameAnimDowngradeConfig=" + this.LJI + ", flameAnimationMiddleTextVisible=" + this.LJII + ", flamePageSchema=" + this.LJIIIIZZ + ", enableShowFlameNumberHostSendFlameButton=" + this.LJIIIZ + ", enableFlamePendantRefreshDaily=" + this.LJIIJ + ", enableFlamePendantRefreshAccountSwitch=" + this.LJIIJJI + ", enableFlamePendantRefreshNetworkChange=" + this.LJIIL + ", enableFlamePendantColdLaunchCache=" + this.LJIILIIL + ", newGuestFlameListSchema=" + this.LJIILJJIL + ')';
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LJIILJJIL;
    }

    public C022N(int i, long j, boolean z, String hostFlameListSchema, String hostCommentFlameListSchema, ArrayList<C022O> arrayList, C443201hD flameAnimDowngradeConfig, boolean z2, String flamePageSchema, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String newGuestFlameListSchema) {
        Intrinsics.checkNotNullParameter(hostFlameListSchema, "hostFlameListSchema");
        Intrinsics.checkNotNullParameter(hostCommentFlameListSchema, "hostCommentFlameListSchema");
        Intrinsics.checkNotNullParameter(flameAnimDowngradeConfig, "flameAnimDowngradeConfig");
        Intrinsics.checkNotNullParameter(flamePageSchema, "flamePageSchema");
        Intrinsics.checkNotNullParameter(newGuestFlameListSchema, "newGuestFlameListSchema");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = hostFlameListSchema;
        this.LJ = hostCommentFlameListSchema;
        this.LJFF = arrayList;
        this.LJI = flameAnimDowngradeConfig;
        this.LJII = z2;
        this.LJIIIIZZ = flamePageSchema;
        this.LJIIIZ = z3;
        this.LJIIJ = z4;
        this.LJIIJJI = z5;
        this.LJIIL = z6;
        this.LJIILIIL = z7;
        this.LJIILJJIL = newGuestFlameListSchema;
    }

    public C022N(int i, long j, boolean z, String str, String str2, ArrayList arrayList, C443201hD c443201hD, boolean z2, String str3, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str5 = str4;
        boolean z8 = z7;
        boolean z9 = z6;
        boolean z10 = z3;
        String str6 = str3;
        C443201hD c443201hD2 = c443201hD;
        ArrayList arrayList2 = arrayList;
        String str7 = str;
        boolean z11 = z;
        boolean z12 = z5;
        long j2 = j;
        String str8 = str2;
        boolean z13 = z4;
        int i3 = (i2 & 1) != 0 ? 100 : i;
        j2 = (i2 & 2) != 0 ? 1433L : j2;
        z11 = (i2 & 4) != 0 ? false : z11;
        str7 = (i2 & 8) != 0 ? "aweme://lynxview_popup?url=https%3A%2F%2Flf-hs-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fhotsoon%2Fflame%2Fgecko%2Fgiven_flame_list%2Fpages%2Fhost%2Ftemplate.js&height_percent=60&width_percent=100&popup_enter_type=bottom&close_by_mask=1&mask_color=000000a3&use_bdx=1&close_by_gesture=1&radius=28&channel=given_flame_list&bundle=pages%2Fhost%2Ftemplate.js" : str7;
        str8 = (i2 & 16) != 0 ? "aweme://lynxview?url=https%3A%2F%2Flf-hs-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fhotsoon%2Fflame%2Fgecko%2Fgiven_flame_list%2Fpages%2Fguest_gift_page%2Ftemplate.js&use_bdx=1&use_xbridge3=1&ab_params=hotsoon_gift_panel_animation,hotsoon_gift_panel_animation_fallback&enable_prefetch=1&bullet_storage_keys=__hotsoon_gift_panel&storage_keys=__hotsoon_gift_panel" : str8;
        if ((i2 & 32) != 0) {
            C022N c022n = C022M.LIZ;
            arrayList2 = new ArrayList();
            arrayList2.add(new C022O("666", 666, 0, 2));
            arrayList2.add(new C022O("1888", 1888, 0, 8));
            arrayList2.add(new C022O("6666", 6666, 0, 0));
            arrayList2.add(new C022O("1万", 10000, 0, 0));
        }
        this(i3, j2, z11, str7, str8, arrayList2, (i2 & 64) != 0 ? new C443201hD(true, 0, 0.0f) : c443201hD2, (i2 & 128) == 0 ? z2 : false, (i2 & 256) != 0 ? "sslocal://polaris/proxy?scene_key=task_page&fallback_schema=sslocal%3A%2F%2Fpolaris%2Flynxview%3Fsurl%3Dhttps%253A%252F%252Flf-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252Fgrowth%252Fluckycat%252Flynx%252Fhotsoon_react_lynx%252Fpa%252Fpages%252Ftask%252Ftemplate.js%26bounce_disable%3D1%26use_bdx%3D1%26hide_nav_bar%3D1%26trans_status_bar%3D1%26use_xbridge3%3D1%26forbid_in_ppaDuration%3D1%26bullet_storage_keys%3D__hotsoonTaskPageData%26storage_keys%3D__hotsoonTaskPageData%26use_bullet_prefetch%3D1%26forbid_in_ppaDuration%3D1%26use_bullet_container%3D1" : str6, (i2 & 512) != 0 ? true : z10, (i2 & 1024) != 0 ? true : z13, (i2 & 2048) != 0 ? true : z12, (i2 & 4096) != 0 ? true : z9, (i2 & 8192) != 0 ? true : z8, (i2 & 16384) != 0 ? "aweme://lynxview_popup?url=https%3A%2F%2Flf-hs-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fhotsoon%2Fflame%2Fgecko%2Fgiven_flame_list%2Fpages%2Fguest_gift_popup%2Ftemplate.js&use_bdx=1&use_xbridge3=1&height_percent=75&width_percent=100&popup_enter_type=bottom&close_by_mask=1&mask_color=000000a3&close_by_gesture=1&ab_params=hotsoon_gift_panel_animation,hotsoon_gift_panel_animation_fallback&enable_prefetch=1&bullet_storage_keys=__hotsoon_gift_panel&storage_keys=__hotsoon_gift_panel" : str5);
    }
}
