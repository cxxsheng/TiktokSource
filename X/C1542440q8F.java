package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q8F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542440q8F {

    @SerializedName("alter_url")
    public final String LIZ;

    @SerializedName("url_match_rule")
    public final Map<String, C1544620qBl> LIZIZ;

    @SerializedName("enable_web_url_intercept")
    public final boolean LIZJ;

    @SerializedName("safe_host")
    public final List<String> LIZLLL;

    @SerializedName("ignore_gecko_safe_host")
    public final List<String> LJ;

    @SerializedName("offline_host_prefix")
    public final List<String> LJFF;

    @SerializedName("sif_init_config")
    public final C2024607ph LJI;

    @SerializedName("enable_sif_scc")
    public final boolean LJII;

    @SerializedName("enable_screen_shot_monitor")
    public final boolean LJIIIIZZ;

    @SerializedName("enable_exclude_lynx_init")
    public final boolean LJIIIZ;

    @SerializedName("enable_host_lynx_delegate")
    public final boolean LJIIJ;

    @SerializedName("enable_sif_loading")
    public final boolean LJIIJJI;

    @SerializedName("hook_bridge_names")
    public final List<String> LJIIL;

    @SerializedName("use_sif_default_loading_first")
    public final boolean LJIILIIL;

    @SerializedName("enable_activity_lifecycle_session")
    public final boolean LJIILJJIL;

    @SerializedName("enable_sif_x_media_helper")
    public final boolean LJIILL;

    @SerializedName("enable_sif_handle_swipe")
    public final boolean LJIILLIIL;

    @SerializedName("enable_sif_xbridge_3")
    public final boolean LJIIZILJ;

    @SerializedName("enable_auto_intercept_quick_app")
    public final boolean LJIJ;

    @SerializedName("enable_intercept_quick_app_key_word")
    public final boolean LJIJI;

    @SerializedName("quick_app_request_block_schema")
    public final List<String> LJIJJ;

    @SerializedName("webview_auto_click_interval")
    public final int LJIJJLI;

    @SerializedName("enable_dynamic_navbar")
    public final boolean LJIL;

    @SerializedName("swipe_block_host_list")
    public final List<String> LJJ;

    @SerializedName("enable_jump_web_schema_opt")
    public final boolean LJJI;

    @SerializedName("enable_jsb_custom_auth")
    public final boolean LJJIFFI;

    @SerializedName("enable_fragment_bullet_lifecycle_opt")
    public final boolean LJJII;

    @SerializedName("enable_sif_lynx_fallback")
    public final boolean LJJIII;

    @SerializedName("enable_sif_monitor_cancel")
    public final boolean LJJIIJ;

    @SerializedName("ignore_bytedance_url")
    public final boolean LJJIIJZLJL;

    @SerializedName("enable_third_app_jump_opt")
    public final boolean LJJIIZ;

    @SerializedName("open_browser_jump_list")
    public final List<String> LJJIIZI;

    @SerializedName("enable_app_link_opt")
    public final boolean LJJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1542440q8F)) {
            return false;
        }
        C1542440q8F c1542440q8F = (C1542440q8F) obj;
        return Intrinsics.areEqual(this.LIZ, c1542440q8F.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1542440q8F.LIZIZ) && this.LIZJ == c1542440q8F.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1542440q8F.LIZLLL) && Intrinsics.areEqual(this.LJ, c1542440q8F.LJ) && Intrinsics.areEqual(this.LJFF, c1542440q8F.LJFF) && Intrinsics.areEqual(this.LJI, c1542440q8F.LJI) && this.LJII == c1542440q8F.LJII && this.LJIIIIZZ == c1542440q8F.LJIIIIZZ && this.LJIIIZ == c1542440q8F.LJIIIZ && this.LJIIJ == c1542440q8F.LJIIJ && this.LJIIJJI == c1542440q8F.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1542440q8F.LJIIL) && this.LJIILIIL == c1542440q8F.LJIILIIL && this.LJIILJJIL == c1542440q8F.LJIILJJIL && this.LJIILL == c1542440q8F.LJIILL && this.LJIILLIIL == c1542440q8F.LJIILLIIL && this.LJIIZILJ == c1542440q8F.LJIIZILJ && this.LJIJ == c1542440q8F.LJIJ && this.LJIJI == c1542440q8F.LJIJI && Intrinsics.areEqual(this.LJIJJ, c1542440q8F.LJIJJ) && this.LJIJJLI == c1542440q8F.LJIJJLI && this.LJIL == c1542440q8F.LJIL && Intrinsics.areEqual(this.LJJ, c1542440q8F.LJJ) && this.LJJI == c1542440q8F.LJJI && this.LJJIFFI == c1542440q8F.LJJIFFI && this.LJJII == c1542440q8F.LJJII && this.LJJIII == c1542440q8F.LJJIII && this.LJJIIJ == c1542440q8F.LJJIIJ && this.LJJIIJZLJL == c1542440q8F.LJJIIJZLJL && this.LJJIIZ == c1542440q8F.LJJIIZ && Intrinsics.areEqual(this.LJJIIZI, c1542440q8F.LJJIIZI) && this.LJJIJ == c1542440q8F.LJJIJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, C1544620qBl> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        boolean z = this.LIZJ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode2 + i) * 31;
        List<String> list = this.LIZLLL;
        int iHashCode3 = (i2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C2024607ph c2024607ph = this.LJI;
        int iHashCode6 = (iHashCode5 + (c2024607ph == null ? 0 : c2024607ph.hashCode())) * 31;
        boolean z2 = this.LJII;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (iHashCode6 + i3) * 31;
        boolean z3 = this.LJIIIIZZ;
        int i5 = z3;
        if (z3 != 0) {
            i5 = 1;
        }
        int i6 = (i4 + i5) * 31;
        boolean z4 = this.LJIIIZ;
        int i7 = z4;
        if (z4 != 0) {
            i7 = 1;
        }
        int i8 = (i6 + i7) * 31;
        boolean z5 = this.LJIIJ;
        int i9 = z5;
        if (z5 != 0) {
            i9 = 1;
        }
        int i10 = (i8 + i9) * 31;
        boolean z6 = this.LJIIJJI;
        int i11 = z6;
        if (z6 != 0) {
            i11 = 1;
        }
        int i12 = (i10 + i11) * 31;
        List<String> list4 = this.LJIIL;
        int iHashCode7 = (i12 + (list4 == null ? 0 : list4.hashCode())) * 31;
        boolean z7 = this.LJIILIIL;
        int i13 = z7;
        if (z7 != 0) {
            i13 = 1;
        }
        int i14 = (iHashCode7 + i13) * 31;
        boolean z8 = this.LJIILJJIL;
        int i15 = z8;
        if (z8 != 0) {
            i15 = 1;
        }
        int i16 = (i14 + i15) * 31;
        boolean z9 = this.LJIILL;
        int i17 = z9;
        if (z9 != 0) {
            i17 = 1;
        }
        int i18 = (i16 + i17) * 31;
        boolean z10 = this.LJIILLIIL;
        int i19 = z10;
        if (z10 != 0) {
            i19 = 1;
        }
        int i20 = (i18 + i19) * 31;
        boolean z11 = this.LJIIZILJ;
        int i21 = z11;
        if (z11 != 0) {
            i21 = 1;
        }
        int i22 = (i20 + i21) * 31;
        boolean z12 = this.LJIJ;
        int i23 = z12;
        if (z12 != 0) {
            i23 = 1;
        }
        int i24 = (i22 + i23) * 31;
        boolean z13 = this.LJIJI;
        int i25 = z13;
        if (z13 != 0) {
            i25 = 1;
        }
        int i26 = (i24 + i25) * 31;
        List<String> list5 = this.LJIJJ;
        int iHashCode8 = (((i26 + (list5 == null ? 0 : list5.hashCode())) * 31) + this.LJIJJLI) * 31;
        boolean z14 = this.LJIL;
        int i27 = z14;
        if (z14 != 0) {
            i27 = 1;
        }
        int i28 = (iHashCode8 + i27) * 31;
        List<String> list6 = this.LJJ;
        int iHashCode9 = (i28 + (list6 == null ? 0 : list6.hashCode())) * 31;
        boolean z15 = this.LJJI;
        int i29 = z15;
        if (z15 != 0) {
            i29 = 1;
        }
        int i30 = (iHashCode9 + i29) * 31;
        boolean z16 = this.LJJIFFI;
        int i31 = z16;
        if (z16 != 0) {
            i31 = 1;
        }
        int i32 = (i30 + i31) * 31;
        boolean z17 = this.LJJII;
        int i33 = z17;
        if (z17 != 0) {
            i33 = 1;
        }
        int i34 = (i32 + i33) * 31;
        boolean z18 = this.LJJIII;
        int i35 = z18;
        if (z18 != 0) {
            i35 = 1;
        }
        int i36 = (i34 + i35) * 31;
        boolean z19 = this.LJJIIJ;
        int i37 = z19;
        if (z19 != 0) {
            i37 = 1;
        }
        int i38 = (i36 + i37) * 31;
        boolean z20 = this.LJJIIJZLJL;
        int i39 = z20;
        if (z20 != 0) {
            i39 = 1;
        }
        int i40 = (i38 + i39) * 31;
        boolean z21 = this.LJJIIZ;
        int i41 = z21;
        if (z21 != 0) {
            i41 = 1;
        }
        int i42 = (i40 + i41) * 31;
        List<String> list7 = this.LJJIIZI;
        return ((i42 + (list7 != null ? list7.hashCode() : 0)) * 31) + (this.LJJIJ ? 1 : 0);
    }

    public final String toString() {
        return "SifSettingsModel(alterUrl=" + this.LIZ + ", urlMatchRule=" + this.LIZIZ + ", enableWebUrlIntercept=" + this.LIZJ + ", safeHost=" + this.LIZLLL + ", ignoreGeckoSafeHost=" + this.LJ + ", offlineHostPrefix=" + this.LJFF + ", sifInitConfig=" + this.LJI + ", enableSifSCC=" + this.LJII + ", enableScreenShotMonitor=" + this.LJIIIIZZ + ", enableExcludeLynxInit=" + this.LJIIIZ + ", enableHostLynxDelegate=" + this.LJIIJ + ", enableSifLoading=" + this.LJIIJJI + ", hookBridgeNames=" + this.LJIIL + ", useSifDefaultLoadingFirst=" + this.LJIILIIL + ", enableActivityLifecycleSession=" + this.LJIILJJIL + ", enableSifXMediaHelper=" + this.LJIILL + ", enableSifHandlerSwipe=" + this.LJIILLIIL + ", useXBridge3=" + this.LJIIZILJ + ", enableAutoInterceptQuickApp=" + this.LJIJ + ", enableInterceptQuickAppKeyWord=" + this.LJIJI + ", quickAppRequestBlockSchema=" + this.LJIJJ + ", webViewAutoClickInterval=" + this.LJIJJLI + ", enableDynamicNavbar=" + this.LJIL + ", swipeBlockHostList=" + this.LJJ + ", enableJumpWebSchemaOpt=" + this.LJJI + ", enableJsbCustomAuth=" + this.LJJIFFI + ", enableFragmentBulletLifecycleOpt=" + this.LJJII + ", enableSifLynxFallback=" + this.LJJIII + ", enableSifMonitorCancel=" + this.LJJIIJ + ", ignoreBytedanceUrl=" + this.LJJIIJZLJL + ", enableThirdAppJumpOpt=" + this.LJJIIZ + ", openBrowserJumpList=" + this.LJJIIZI + ", enableAppLinkOpt=" + this.LJJIJ + ')';
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJIILJJIL;
    }

    public final boolean LIZJ() {
        return this.LJJIJ;
    }

    public final boolean LIZLLL() {
        return this.LJIJ;
    }

    public final boolean LJ() {
        return this.LJIL;
    }

    public final boolean LJFF() {
        return this.LJJII;
    }

    public final boolean LJI() {
        return this.LJIIJ;
    }

    public final boolean LJII() {
        return this.LJIJI;
    }

    public final boolean LJIIIIZZ() {
        return this.LJJIFFI;
    }

    public final boolean LJIIIZ() {
        return this.LJJI;
    }

    public final boolean LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIJJI() {
        return this.LJIILLIIL;
    }

    public final boolean LJIIL() {
        return this.LJIIJJI;
    }

    public final boolean LJIILIIL() {
        return this.LJJIII;
    }

    public final boolean LJIILJJIL() {
        return this.LJJIIJ;
    }

    public final boolean LJIILL() {
        return this.LJII;
    }

    public final boolean LJIILLIIL() {
        return this.LJIILL;
    }

    public final boolean LJIIZILJ() {
        return this.LJJIIZ;
    }

    public final boolean LJIJ() {
        return this.LIZJ;
    }

    public final boolean LJIJI() {
        return this.LJJIIJZLJL;
    }

    public final List<String> LJIJJ() {
        return this.LJ;
    }

    public final List<String> LJIJJLI() {
        return this.LJFF;
    }

    public final List<String> LJIL() {
        return this.LJJIIZI;
    }

    public final List<String> LJJ() {
        return this.LJIJJ;
    }

    public final List<String> LJJI() {
        return this.LIZLLL;
    }

    public final C2024607ph LJJIFFI() {
        return this.LJI;
    }

    public final List<String> LJJII() {
        return this.LJJ;
    }

    public final Map<String, C1544620qBl> LJJIII() {
        return this.LIZIZ;
    }

    public final boolean LJJIIJ() {
        return this.LJIILIIL;
    }

    public final boolean LJJIIJZLJL() {
        return this.LJIIZILJ;
    }

    public final int LJJIIZ() {
        return this.LJIJJLI;
    }

    public C1542440q8F() {
        this("https://www.chengzijianzhan.com/tetris/page/1597991905137671/", null, false, null, null, null, null, false, false, false, false, true, null, true, false, false, false, false, false, false, null, 1000, true, null, false, true, true, true, true, true, true, null, true);
    }

    public C1542440q8F(String alterUrl, Map<String, C1544620qBl> map, boolean z, List<String> list, List<String> list2, List<String> list3, C2024607ph c2024607ph, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, List<String> list4, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, List<String> list5, int i, boolean z14, List<String> list6, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, List<String> list7, boolean z22) {
        Intrinsics.checkNotNullParameter(alterUrl, "alterUrl");
        this.LIZ = alterUrl;
        this.LIZIZ = map;
        this.LIZJ = z;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = list3;
        this.LJI = c2024607ph;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = z4;
        this.LJIIJ = z5;
        this.LJIIJJI = z6;
        this.LJIIL = list4;
        this.LJIILIIL = z7;
        this.LJIILJJIL = z8;
        this.LJIILL = z9;
        this.LJIILLIIL = z10;
        this.LJIIZILJ = z11;
        this.LJIJ = z12;
        this.LJIJI = z13;
        this.LJIJJ = list5;
        this.LJIJJLI = i;
        this.LJIL = z14;
        this.LJJ = list6;
        this.LJJI = z15;
        this.LJJIFFI = z16;
        this.LJJII = z17;
        this.LJJIII = z18;
        this.LJJIIJ = z19;
        this.LJJIIJZLJL = z20;
        this.LJJIIZ = z21;
        this.LJJIIZI = list7;
        this.LJJIJ = z22;
    }
}
