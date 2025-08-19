package com.bytedance.android.ad.rewarded.settings;

import X.C20303414Pt;
import X.C21474318uA;
import X.C21476118uS;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class PlayerConfig {

    @SerializedName("enable_video_play_https")
    public final boolean LIZ;

    @SerializedName("enable_media_codec_audio")
    public final boolean LIZIZ;

    @SerializedName("enable_hardware_decode")
    public final boolean LIZJ;

    @SerializedName("enable_volume_balance")
    public final boolean LIZLLL;

    @SerializedName("enable_h265")
    public final boolean LJ;

    @SerializedName("video_resolution")
    public final String LJFF;

    @SerializedName("enable_video_log")
    public final boolean LJI;

    @SerializedName("enable_video_debug_log")
    public final boolean LJII;

    @SerializedName("enable_async_video_decode")
    public final boolean LJIIIIZZ;

    @SerializedName("enable_video_engine_looper")
    public final boolean LJIIIZ;

    @SerializedName("enable_fallback_exo_first")
    public final boolean LJIIJ;

    @SerializedName("enable_video_preload")
    public final boolean LJIIJJI;

    @SerializedName("video_preload_size")
    public final long LJIIL;

    @SerializedName("enable_surface_view_play")
    public final boolean LJIILIIL;

    @SerializedName("video_progress_updater_interval")
    public final long LJIILJJIL;

    @SerializedName("enable_sr_type")
    public final int LJIILL;

    @SerializedName("bmf_sr_config")
    public final C21474318uA LJIILLIIL;

    @SerializedName("volume_balance_config")
    public final C21476118uS LJIIZILJ;

    @SerializedName("enable_cpp_bytevc1_codec")
    public final boolean LJIJ;

    @SerializedName("abr_strategy_config")
    public final C20303414Pt LJIJI;

    @SerializedName("video_loading_view_type")
    public final int LJIJJ;

    @SerializedName("enable_delivered_cover_url")
    public final Boolean LJIJJLI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayerConfig)) {
            return false;
        }
        PlayerConfig playerConfig = (PlayerConfig) obj;
        return this.LIZ == playerConfig.LIZ && this.LIZIZ == playerConfig.LIZIZ && this.LIZJ == playerConfig.LIZJ && this.LIZLLL == playerConfig.LIZLLL && this.LJ == playerConfig.LJ && Intrinsics.areEqual(this.LJFF, playerConfig.LJFF) && this.LJI == playerConfig.LJI && this.LJII == playerConfig.LJII && this.LJIIIIZZ == playerConfig.LJIIIIZZ && this.LJIIIZ == playerConfig.LJIIIZ && this.LJIIJ == playerConfig.LJIIJ && this.LJIIJJI == playerConfig.LJIIJJI && this.LJIIL == playerConfig.LJIIL && this.LJIILIIL == playerConfig.LJIILIIL && this.LJIILJJIL == playerConfig.LJIILJJIL && this.LJIILL == playerConfig.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, playerConfig.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, playerConfig.LJIIZILJ) && this.LJIJ == playerConfig.LJIJ && Intrinsics.areEqual(this.LJIJI, playerConfig.LJIJI) && this.LJIJJ == playerConfig.LJIJJ && Intrinsics.areEqual(this.LJIJJLI, playerConfig.LJIJJLI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v27, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean] */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r02 = this.LIZIZ;
        int i2 = r02;
        if (r02 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        ?? r03 = this.LIZJ;
        int i4 = r03;
        if (r03 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        ?? r04 = this.LIZLLL;
        int i6 = r04;
        if (r04 != 0) {
            i6 = 1;
        }
        int i7 = (i5 + i6) * 31;
        ?? r05 = this.LJ;
        int i8 = r05;
        if (r05 != 0) {
            i8 = 1;
        }
        int i9 = (i7 + i8) * 31;
        String str = this.LJFF;
        int iHashCode = (i9 + (str == null ? 0 : str.hashCode())) * 31;
        ?? r06 = this.LJI;
        int i10 = r06;
        if (r06 != 0) {
            i10 = 1;
        }
        int i11 = (iHashCode + i10) * 31;
        ?? r07 = this.LJII;
        int i12 = r07;
        if (r07 != 0) {
            i12 = 1;
        }
        int i13 = (i11 + i12) * 31;
        ?? r08 = this.LJIIIIZZ;
        int i14 = r08;
        if (r08 != 0) {
            i14 = 1;
        }
        int i15 = (i13 + i14) * 31;
        ?? r09 = this.LJIIIZ;
        int i16 = r09;
        if (r09 != 0) {
            i16 = 1;
        }
        int i17 = (i15 + i16) * 31;
        ?? r010 = this.LJIIJ;
        int i18 = r010;
        if (r010 != 0) {
            i18 = 1;
        }
        int i19 = (i17 + i18) * 31;
        ?? r011 = this.LJIIJJI;
        int i20 = r011;
        if (r011 != 0) {
            i20 = 1;
        }
        long j = this.LJIIL;
        int i21 = (((i19 + i20) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        ?? r012 = this.LJIILIIL;
        int i22 = r012;
        if (r012 != 0) {
            i22 = 1;
        }
        long j2 = this.LJIILJJIL;
        int i23 = (((((i21 + i22) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJIILL) * 31;
        C21474318uA c21474318uA = this.LJIILLIIL;
        int iHashCode2 = (i23 + (c21474318uA == null ? 0 : c21474318uA.hashCode())) * 31;
        C21476118uS c21476118uS = this.LJIIZILJ;
        int iHashCode3 = (((iHashCode2 + (c21476118uS == null ? 0 : c21476118uS.hashCode())) * 31) + (this.LJIJ ? 1 : 0)) * 31;
        C20303414Pt c20303414Pt = this.LJIJI;
        int iHashCode4 = (((iHashCode3 + (c20303414Pt == null ? 0 : c20303414Pt.hashCode())) * 31) + this.LJIJJ) * 31;
        Boolean bool = this.LJIJJLI;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "PlayerConfig(enableVideoPlayHttps=" + this.LIZ + ", enableMediaCodecAudio=" + this.LIZIZ + ", enableHardwareDecode=" + this.LIZJ + ", enableVolumeBalance=" + this.LIZLLL + ", enableH265=" + this.LJ + ", videoResolution=" + this.LJFF + ", enableVideoLog=" + this.LJI + ", enableVideoDebugLog=" + this.LJII + ", enableAsyncVideoDecode=" + this.LJIIIIZZ + ", enableVideoEngineLooper=" + this.LJIIIZ + ", enableFallbackExoFirst=" + this.LJIIJ + ", enableVideoPreload=" + this.LJIIJJI + ", videoPreloadSize=" + this.LJIIL + ", enableSurfaceViewPlay=" + this.LJIILIIL + ", videoProgressUpdaterInterval=" + this.LJIILJJIL + ", enableSRType=" + this.LJIILL + ", bmfSrConfig=" + this.LJIILLIIL + ", volumeBalanceConfig=" + this.LJIIZILJ + ", enableCPPBYTEVC1CodecOpt=" + this.LJIJ + ", abrStrategyConfig=" + this.LJIJI + ", videoLoadingViewType=" + this.LJIJJ + ", enableDeliveredCoverUrl=" + this.LJIJJLI + ')';
    }

    public final C20303414Pt LIZ() {
        return this.LJIJI;
    }

    public final C21474318uA LIZIZ() {
        return this.LJIILLIIL;
    }

    public final boolean LIZJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZLLL() {
        return this.LJIJ;
    }

    public final boolean LJ() {
        return this.LJIIJ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LIZJ;
    }

    public final boolean LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJIILL;
    }

    public final boolean LJIIIZ() {
        return this.LJIILIIL;
    }

    public final boolean LJIIJ() {
        return this.LJII;
    }

    public final boolean LJIIJJI() {
        return this.LJIIIZ;
    }

    public final boolean LJIIL() {
        return this.LJI;
    }

    public final boolean LJIILIIL() {
        return this.LIZ;
    }

    public final boolean LJIILJJIL() {
        return this.LJIIJJI;
    }

    public final boolean LJIILL() {
        return this.LIZLLL;
    }

    public final int LJIILLIIL() {
        return this.LJIJJ;
    }

    public final long LJIIZILJ() {
        return this.LJIIL;
    }

    public final long LJIJ() {
        return this.LJIILJJIL;
    }

    public final String LJIJI() {
        return this.LJFF;
    }

    public final C21476118uS LJIJJ() {
        return this.LJIIZILJ;
    }

    public final Boolean getEnableDeliveredCoverUrl() {
        return this.LJIJJLI;
    }

    public PlayerConfig() {
        this(false, false, true, false, false, null, false, false, false, false, false, false, 1024L, false, 500L, 0, null, null, false, null, 0, Boolean.FALSE);
    }

    public PlayerConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, long j, boolean z12, long j2, int i, C21474318uA c21474318uA, C21476118uS c21476118uS, boolean z13, C20303414Pt c20303414Pt, int i2, Boolean bool) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = str;
        this.LJI = z6;
        this.LJII = z7;
        this.LJIIIIZZ = z8;
        this.LJIIIZ = z9;
        this.LJIIJ = z10;
        this.LJIIJJI = z11;
        this.LJIIL = j;
        this.LJIILIIL = z12;
        this.LJIILJJIL = j2;
        this.LJIILL = i;
        this.LJIILLIIL = c21474318uA;
        this.LJIIZILJ = c21476118uS;
        this.LJIJ = z13;
        this.LJIJI = c20303414Pt;
        this.LJIJJ = i2;
        this.LJIJJLI = bool;
    }
}
