package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.play_together.experiment.PadMoviePlayTogetherConfig;
import com.ss.android.ugc.aweme.pad_impl.experiment.business.feed.progress_bar.PadSeekBarHotZoneAB;
import com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.PadBottomTabOptExperiment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CY9, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CY9 {

    @SerializedName("comment_split_vertical_screen_default")
    public final boolean LIZ;

    @SerializedName("pad_image_monitor_experiment")
    public final Map<String, Integer> LIZIZ;

    @SerializedName("fold_profile_page_opt")
    public final int LIZJ;

    @SerializedName("large_screen_synchronization")
    public final int LIZLLL;

    @SerializedName("pad_auto_play_close_icon")
    public final int LJ;

    @SerializedName("pad_shop_split_opt")
    public final int LJFF;

    @SerializedName("pad_play_movie_together")
    public final PadMoviePlayTogetherConfig LJI;

    @SerializedName("pad_channel_preload_enable")
    public final HashMap<String, Integer> LJII;

    @SerializedName("pad_progress_bar_hot_area_strengthen")
    public final C1919570zwW LJIIIIZZ;

    @SerializedName("pad_bottom_control_opt")
    public final int LJIIIZ;

    @SerializedName("pad_shop_store_split_opt")
    public final int LJIIJ;

    @SerializedName("libra_pad_seekbar_offset")
    public final int LJIIJJI;

    @SerializedName("pad_auto_play_optimization")
    public final C1CY8 LJIIL;

    @SerializedName("libra_pad_bottom_bar_style")
    public final int LJIILIIL;

    @SerializedName("pad_seek_bar_hot_zone")
    public final C1919570zwW LJIILJJIL;

    @SerializedName("pad_bottom_tab_opt")
    public final int LJIILL;

    @SerializedName("fold_jingxuan_theater_opt")
    public final int LJIILLIIL;

    @SerializedName("fold_jingxuan_ui_opt")
    public final int LJIIZILJ;

    public C1CY9() {
        this(false, null, 0, 0, 0, 0, null, null, null, 0, 0, 0, null, 0, null, 0, 0, 0, 262143, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1CY9)) {
            return false;
        }
        C1CY9 c1cy9 = (C1CY9) obj;
        return this.LIZ == c1cy9.LIZ && Intrinsics.areEqual(this.LIZIZ, c1cy9.LIZIZ) && this.LIZJ == c1cy9.LIZJ && this.LIZLLL == c1cy9.LIZLLL && this.LJ == c1cy9.LJ && this.LJFF == c1cy9.LJFF && Intrinsics.areEqual(this.LJI, c1cy9.LJI) && Intrinsics.areEqual(this.LJII, c1cy9.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1cy9.LJIIIIZZ) && this.LJIIIZ == c1cy9.LJIIIZ && this.LJIIJ == c1cy9.LJIIJ && this.LJIIJJI == c1cy9.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1cy9.LJIIL) && this.LJIILIIL == c1cy9.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c1cy9.LJIILJJIL) && this.LJIILL == c1cy9.LJIILL && this.LJIILLIIL == c1cy9.LJIILLIIL && this.LJIIZILJ == c1cy9.LJIIZILJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, Integer> map = this.LIZIZ;
        int iHashCode = (((((((((i + (map == null ? 0 : map.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        PadMoviePlayTogetherConfig padMoviePlayTogetherConfig = this.LJI;
        int iHashCode2 = (iHashCode + (padMoviePlayTogetherConfig == null ? 0 : padMoviePlayTogetherConfig.hashCode())) * 31;
        HashMap<String, Integer> map2 = this.LJII;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        C1919570zwW c1919570zwW = this.LJIIIIZZ;
        int iHashCode4 = (((((((iHashCode3 + (c1919570zwW == null ? 0 : c1919570zwW.hashCode())) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31;
        C1CY8 c1cy8 = this.LJIIL;
        int iHashCode5 = (((iHashCode4 + (c1cy8 == null ? 0 : c1cy8.hashCode())) * 31) + this.LJIILIIL) * 31;
        C1919570zwW c1919570zwW2 = this.LJIILJJIL;
        return ((((((iHashCode5 + (c1919570zwW2 != null ? c1919570zwW2.hashCode() : 0)) * 31) + this.LJIILL) * 31) + this.LJIILLIIL) * 31) + this.LJIIZILJ;
    }

    public final String toString() {
        return "LargeScreenCommonConfig(commentSplitVerticalScreen=" + this.LIZ + ", padImageMonitorConfig=" + this.LIZIZ + ", foldProfilePageOpt=" + this.LIZJ + ", largeScreenSynchronization=" + this.LIZLLL + ", padAutoPlayCloseIcon=" + this.LJ + ", shopSplitOpt=" + this.LJFF + ", padMoviePlayTogetherConfig=" + this.LJI + ", padChannelPreloadConfig=" + this.LJII + ", padProgressBarHotAreaConfig=" + this.LJIIIIZZ + ", padBottomControlOpt=" + this.LJIIIZ + ", padShopStoreSplitOpt=" + this.LJIIJ + ", padSeekbarOffset=" + this.LJIIJJI + ", padAutoPlayOpt=" + this.LJIIL + ", padBottomBarStyle=" + this.LJIILIIL + ", padSeekBarHotZone=" + this.LJIILJJIL + ", padBottomTabOpt=" + this.LJIILL + ", foldJXTheaterOpt=" + this.LJIILLIIL + ", foldJingxuanUIOpt=" + this.LJIIZILJ + ')';
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJIILLIIL;
    }

    public final int LIZJ() {
        return this.LJIIZILJ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final C1CY8 LJI() {
        return this.LJIIL;
    }

    public final int LJII() {
        return this.LJIILIIL;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final int LJIIIZ() {
        return this.LJIILL;
    }

    public final HashMap<String, Integer> LJIIJ() {
        return this.LJII;
    }

    public final Map<String, Integer> LJIIJJI() {
        return this.LIZIZ;
    }

    public final PadMoviePlayTogetherConfig LJIIL() {
        return this.LJI;
    }

    public final C1919570zwW LJIILIIL() {
        return this.LJIIIIZZ;
    }

    public final C1919570zwW LJIILJJIL() {
        return this.LJIILJJIL;
    }

    public final int LJIILL() {
        return this.LJIIJJI;
    }

    public final int LJIILLIIL() {
        return this.LJIIJ;
    }

    public final int LJIIZILJ() {
        return this.LJFF;
    }

    public C1CY9(boolean z, Map<String, Integer> map, int i, int i2, int i3, int i4, PadMoviePlayTogetherConfig padMoviePlayTogetherConfig, HashMap<String, Integer> map2, C1919570zwW c1919570zwW, int i5, int i6, int i7, C1CY8 c1cy8, int i8, C1919570zwW c1919570zwW2, int i9, int i10, int i11) {
        this.LIZ = z;
        this.LIZIZ = map;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = padMoviePlayTogetherConfig;
        this.LJII = map2;
        this.LJIIIIZZ = c1919570zwW;
        this.LJIIIZ = i5;
        this.LJIIJ = i6;
        this.LJIIJJI = i7;
        this.LJIIL = c1cy8;
        this.LJIILIIL = i8;
        this.LJIILJJIL = c1919570zwW2;
        this.LJIILL = i9;
        this.LJIILLIIL = i10;
        this.LJIIZILJ = i11;
    }

    public C1CY9(boolean z, Map map, int i, int i2, int i3, int i4, PadMoviePlayTogetherConfig padMoviePlayTogetherConfig, HashMap map2, C1919570zwW c1919570zwW, int i5, int i6, int i7, C1CY8 c1cy8, int i8, C1919570zwW c1919570zwW2, int i9, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        int i13 = i11;
        int i14 = i10;
        int i15 = i9;
        C1919570zwW c1919570zwW3 = c1919570zwW2;
        int i16 = i8;
        int i17 = i6;
        int i18 = i5;
        int i19 = i4;
        int i20 = i7;
        C1CY8 c1cy82 = c1cy8;
        C1919570zwW c1919570zwW4 = c1919570zwW;
        HashMap mapHashMapOf = map2;
        PadMoviePlayTogetherConfig padMoviePlayTogetherConfig2 = padMoviePlayTogetherConfig;
        int i21 = i2;
        int i22 = i;
        Map mapMapOf = map;
        boolean z2 = (i12 & 1) != 0 ? false : z;
        mapMapOf = (i12 & 2) != 0 ? MapsKt__MapsKt.mapOf(TuplesKt.to("homepage_mediumvideo", 6), TuplesKt.to("theater_main_v2", 12)) : mapMapOf;
        int i23 = -1;
        if ((i12 & 4) != 0) {
            if (FoldUtils.LJI()) {
                i22 = 1;
            } else {
                i22 = -1;
            }
        }
        i21 = (i12 & 8) != 0 ? 1 : i21;
        if ((i12 & 16) != 0) {
            if (C0IIG.LIZ()) {
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                i23 = 1;
            }
        } else {
            i23 = i3;
        }
        if ((i12 & 32) != 0) {
            if (C0IIG.LIZ()) {
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                i19 = 1;
            } else {
                i19 = 0;
            }
        }
        padMoviePlayTogetherConfig2 = (i12 & 64) != 0 ? new PadMoviePlayTogetherConfig() : padMoviePlayTogetherConfig2;
        if ((i12 & 128) != 0) {
            if (C0IIG.LIZ()) {
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("homepage_pad_kids", 0), TuplesKt.to("homepage_pad_play_game", 0), TuplesKt.to("homepage_pad_cinema", 0));
            } else {
                mapHashMapOf = null;
            }
        }
        if ((i12 & 256) != 0) {
            if (C0IIG.LIZ()) {
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                c1919570zwW4 = new C1919570zwW(true, 40, 40);
            } else {
                c1919570zwW4 = new C1919570zwW(false, 0, 0);
            }
        }
        if ((i12 & 512) != 0) {
            if (C0IIG.LIZ()) {
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                i18 = 1;
            } else {
                i18 = 0;
            }
        }
        if ((i12 & 1024) != 0) {
            if (!C0IIG.LIZ() && !FoldUtils.LJI()) {
                i17 = 0;
            } else {
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                i17 = 1;
            }
        }
        if ((i12 & 2048) != 0) {
            if (C0IIG.LIZ()) {
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                i20 = 1;
            } else {
                i20 = 0;
            }
        }
        if ((i12 & 4096) != 0) {
            if (C0IIG.LIZ()) {
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                c1cy82 = new C1CY8(1, 1, 1);
            } else {
                c1cy82 = new C1CY8(0, 0, 0);
            }
        }
        i16 = (i12 & 8192) != 0 ? 0 : i16;
        if ((i12 & 16384) != 0) {
            if (!C0IIG.LIZ() && !FoldUtils.LJI()) {
                c1919570zwW3 = PadSeekBarHotZoneAB.LIZ;
            } else {
                c1919570zwW3 = new C1919570zwW(true, 63, 48);
            }
        }
        if ((32768 & i12) != 0) {
            if (C0IIG.LIZ()) {
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                i15 = 2;
            } else {
                Lazy lazy = PadBottomTabOptExperiment.LIZ;
                i15 = 0;
            }
        }
        if ((65536 & i12) != 0) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            i14 = 0;
        }
        if ((i12 & 131072) != 0) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            i13 = 0;
        }
        this(z2, mapMapOf, i22, i21, i23, i19, padMoviePlayTogetherConfig2, mapHashMapOf, c1919570zwW4, i18, i17, i20, c1cy82, i16, c1919570zwW3, i15, i14, i13);
    }
}
