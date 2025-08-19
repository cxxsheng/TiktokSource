package X;

import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SGH, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SGH {
    public final InterfaceC2260621DTl LIZ;
    public final InterfaceC2260691DTs LIZIZ;
    public final C1DU3 LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final Integer LJIIIZ;
    public final boolean LJIIJ;
    public final Boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final MusicBuzModel LJIILL;
    public final AbstractC720850S9g LJIILLIIL;
    public final Pair<MusicBuzModel, MusicBuzModel> LJIIZILJ;
    public final String LJIJ;
    public final boolean LJIJI;
    public final boolean LJIJJ;
    public final boolean LJIJJLI;
    public final boolean LJIL;
    public final boolean LJJ;
    public final boolean LJJI;
    public final boolean LJJIFFI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SGH)) {
            return false;
        }
        C0SGH c0sgh = (C0SGH) obj;
        return Intrinsics.areEqual(this.LIZ, c0sgh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0sgh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0sgh.LIZJ) && this.LIZLLL == c0sgh.LIZLLL && this.LJ == c0sgh.LJ && this.LJFF == c0sgh.LJFF && this.LJI == c0sgh.LJI && this.LJII == c0sgh.LJII && this.LJIIIIZZ == c0sgh.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c0sgh.LJIIIZ) && this.LJIIJ == c0sgh.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c0sgh.LJIIJJI) && this.LJIIL == c0sgh.LJIIL && this.LJIILIIL == c0sgh.LJIILIIL && this.LJIILJJIL == c0sgh.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c0sgh.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c0sgh.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c0sgh.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c0sgh.LJIJ) && this.LJIJI == c0sgh.LJIJI && this.LJIJJ == c0sgh.LJIJJ && this.LJIJJLI == c0sgh.LJIJJLI && this.LJIL == c0sgh.LJIL && this.LJJ == c0sgh.LJJ && this.LJJI == c0sgh.LJJI && this.LJJIFFI == c0sgh.LJJIFFI;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        Boolean bool = this.LJIIJJI;
        int iHashCode3 = (((((((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31;
        MusicBuzModel musicBuzModel = this.LJIILL;
        int iHashCode4 = (((iHashCode3 + (musicBuzModel == null ? 0 : musicBuzModel.hashCode())) * 31) + this.LJIILLIIL.hashCode()) * 31;
        Pair<MusicBuzModel, MusicBuzModel> pair = this.LJIIZILJ;
        int iHashCode5 = (iHashCode4 + (pair == null ? 0 : pair.hashCode())) * 31;
        String str = this.LJIJ;
        return ((((((((((((((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + (this.LJIJJ ? 1231 : 1237)) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31) + (this.LJIL ? 1231 : 1237)) * 31) + (this.LJJ ? 1231 : 1237)) * 31) + (this.LJJI ? 1231 : 1237)) * 31) + (this.LJJIFFI ? 1231 : 1237);
    }

    public final String toString() {
        return "InfiniMusicSelectionConfig(musicController=" + this.LIZ + ", volumeChangeListener=" + this.LIZIZ + ", musicItemClickListener=" + this.LIZJ + ", enableVolumeAdjustment=" + this.LIZLLL + ", enableCutMusic=" + this.LJ + ", enableLyricSticker=" + this.LJFF + ", enableSearchMusic=" + this.LJI + ", enableCollectTab=" + this.LJII + ", enableRecentTab=" + this.LJIIIIZZ + ", panelSource=" + this.LJIIIZ + ", enableDefaultList=" + this.LJIIJ + ", enableBottomCheckbox=" + this.LJIIJJI + ", forceUseHorizontalPanel=" + this.LJIIL + ", supportDeleteMusic=" + this.LJIILIIL + ", autoUseFirstMusic=" + this.LJIILJJIL + ", initMusic=" + this.LJIILL + ", musicPanelPreloadState=" + this.LJIILLIIL + ", mergeMusics=" + this.LJIIZILJ + ", banMusicId=" + this.LJIJ + ", enableSubtitle=" + this.LJIJI + ", needShowChangeMusicTips=" + this.LJIJJ + ", enableMusicBeat=" + this.LJIJJLI + ", isFromULike=" + this.LJIL + ", enableBottomArea=" + this.LJJ + ", enableUseButton=" + this.LJJI + ", jumpRecomAfterClickLocal=" + this.LJJIFFI + ')';
    }

    public static C0SGH LIZ(C0SGH c0sgh, boolean z, MusicBuzModel musicBuzModel, boolean z2, int i) {
        InterfaceC2260621DTl musicController;
        InterfaceC2260691DTs volumeChangeListener;
        C1DU3 musicItemClickListener;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Integer num;
        boolean z9;
        Boolean bool;
        boolean z10;
        boolean z11;
        AbstractC720850S9g musicPanelPreloadState;
        Pair<MusicBuzModel, MusicBuzModel> pair;
        String str;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18 = z2;
        MusicBuzModel musicBuzModel2 = musicBuzModel;
        boolean z19 = z;
        if ((i & 1) != 0) {
            musicController = c0sgh.LIZ;
        } else {
            musicController = null;
        }
        if ((i & 2) != 0) {
            volumeChangeListener = c0sgh.LIZIZ;
        } else {
            volumeChangeListener = null;
        }
        if ((i & 4) != 0) {
            musicItemClickListener = c0sgh.LIZJ;
        } else {
            musicItemClickListener = null;
        }
        if ((i & 8) != 0) {
            z3 = c0sgh.LIZLLL;
        } else {
            z3 = false;
        }
        if ((i & 16) != 0) {
            z4 = c0sgh.LJ;
        } else {
            z4 = false;
        }
        if ((i & 32) != 0) {
            z5 = c0sgh.LJFF;
        } else {
            z5 = false;
        }
        if ((i & 64) != 0) {
            z6 = c0sgh.LJI;
        } else {
            z6 = false;
        }
        if ((i & 128) != 0) {
            z7 = c0sgh.LJII;
        } else {
            z7 = false;
        }
        if ((i & 256) != 0) {
            z8 = c0sgh.LJIIIIZZ;
        } else {
            z8 = false;
        }
        if ((i & 512) != 0) {
            num = c0sgh.LJIIIZ;
        } else {
            num = null;
        }
        if ((i & 1024) != 0) {
            z9 = c0sgh.LJIIJ;
        } else {
            z9 = false;
        }
        if ((i & 2048) != 0) {
            bool = c0sgh.LJIIJJI;
        } else {
            bool = null;
        }
        if ((i & 4096) != 0) {
            z10 = c0sgh.LJIIL;
        } else {
            z10 = false;
        }
        if ((i & 8192) != 0) {
            z11 = c0sgh.LJIILIIL;
        } else {
            z11 = false;
        }
        if ((i & 16384) != 0) {
            z19 = c0sgh.LJIILJJIL;
        }
        if ((32768 & i) != 0) {
            musicBuzModel2 = c0sgh.LJIILL;
        }
        if ((65536 & i) != 0) {
            musicPanelPreloadState = c0sgh.LJIILLIIL;
        } else {
            musicPanelPreloadState = null;
        }
        if ((131072 & i) != 0) {
            pair = c0sgh.LJIIZILJ;
        } else {
            pair = null;
        }
        if ((262144 & i) != 0) {
            str = c0sgh.LJIJ;
        } else {
            str = null;
        }
        if ((524288 & i) != 0) {
            z12 = c0sgh.LJIJI;
        } else {
            z12 = false;
        }
        if ((1048576 & i) != 0) {
            z13 = c0sgh.LJIJJ;
        } else {
            z13 = false;
        }
        if ((2097152 & i) != 0) {
            z18 = c0sgh.LJIJJLI;
        }
        if ((4194304 & i) != 0) {
            z14 = c0sgh.LJIL;
        } else {
            z14 = false;
        }
        if ((8388608 & i) != 0) {
            z15 = c0sgh.LJJ;
        } else {
            z15 = false;
        }
        if ((16777216 & i) != 0) {
            z16 = c0sgh.LJJI;
        } else {
            z16 = false;
        }
        if ((i & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) != 0) {
            z17 = c0sgh.LJJIFFI;
        } else {
            z17 = false;
        }
        c0sgh.getClass();
        Intrinsics.checkNotNullParameter(musicController, "musicController");
        Intrinsics.checkNotNullParameter(volumeChangeListener, "volumeChangeListener");
        Intrinsics.checkNotNullParameter(musicItemClickListener, "musicItemClickListener");
        Intrinsics.checkNotNullParameter(musicPanelPreloadState, "musicPanelPreloadState");
        return new C0SGH(musicController, volumeChangeListener, musicItemClickListener, z3, z4, z5, z6, z7, z8, num, z9, bool, z10, z11, z19, musicBuzModel2, musicPanelPreloadState, pair, str, z12, z13, z18, z14, z15, z16, z17);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0SGH(InterfaceC2260621DTl interfaceC2260621DTl, InterfaceC2260691DTs interfaceC2260691DTs, C1DU3 c1du3, boolean z, boolean z2, boolean z3, boolean z4, Integer num, boolean z5, Boolean bool, AbstractC720850S9g abstractC720850S9g, Pair pair, String str, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17 = z10;
        boolean z18 = z9;
        Pair pair2 = pair;
        AbstractC720850S9g abstractC720850S9g2 = abstractC720850S9g;
        Boolean bool2 = bool;
        boolean z19 = z5;
        Integer num2 = num;
        boolean z20 = z4;
        boolean z21 = z3;
        boolean z22 = z8;
        boolean z23 = z2;
        boolean z24 = z7;
        boolean z25 = z;
        if ((i & 8) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if ((i & 16) != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        z25 = (i & 32) != 0 ? false : z25;
        z23 = (i & 64) != 0 ? true : z23;
        z21 = (i & 128) != 0 ? true : z21;
        z20 = (i & 256) != 0 ? true : z20;
        num2 = (i & 512) != 0 ? null : num2;
        z19 = (i & 1024) != 0 ? true : z19;
        bool2 = (i & 2048) != 0 ? null : bool2;
        if ((i & 8192) != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if ((i & 16384) != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        abstractC720850S9g2 = (65536 & i) != 0 ? C720890S9k.LIZIZ : abstractC720850S9g2;
        pair2 = (131072 & i) != 0 ? null : pair2;
        String str2 = (262144 & i) == 0 ? str : null;
        z24 = (1048576 & i) != 0 ? false : z24;
        z22 = (2097152 & i) != 0 ? false : z22;
        z18 = (4194304 & i) != 0 ? false : z18;
        if ((8388608 & i) != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        z17 = (16777216 & i) != 0 ? false : z17;
        if ((i & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) != 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        this(interfaceC2260621DTl, interfaceC2260691DTs, c1du3, z11, z12, z25, z23, z21, z20, num2, z19, bool2, false, z13, z14, null, abstractC720850S9g2, pair2, str2, z6, z24, z22, z18, z15, z17, z16);
    }

    public C0SGH(InterfaceC2260621DTl musicController, InterfaceC2260691DTs volumeChangeListener, C1DU3 musicItemClickListener, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Integer num, boolean z7, Boolean bool, boolean z8, boolean z9, boolean z10, MusicBuzModel musicBuzModel, AbstractC720850S9g musicPanelPreloadState, Pair<MusicBuzModel, MusicBuzModel> pair, String str, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        Intrinsics.checkNotNullParameter(musicController, "musicController");
        Intrinsics.checkNotNullParameter(volumeChangeListener, "volumeChangeListener");
        Intrinsics.checkNotNullParameter(musicItemClickListener, "musicItemClickListener");
        Intrinsics.checkNotNullParameter(musicPanelPreloadState, "musicPanelPreloadState");
        this.LIZ = musicController;
        this.LIZIZ = volumeChangeListener;
        this.LIZJ = musicItemClickListener;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = z5;
        this.LJIIIIZZ = z6;
        this.LJIIIZ = num;
        this.LJIIJ = z7;
        this.LJIIJJI = bool;
        this.LJIIL = z8;
        this.LJIILIIL = z9;
        this.LJIILJJIL = z10;
        this.LJIILL = musicBuzModel;
        this.LJIILLIIL = musicPanelPreloadState;
        this.LJIIZILJ = pair;
        this.LJIJ = str;
        this.LJIJI = z11;
        this.LJIJJ = z12;
        this.LJIJJLI = z13;
        this.LJIL = z14;
        this.LJJ = z15;
        this.LJJI = z16;
        this.LJJIFFI = z17;
    }
}
