package X;

import android.content.Intent;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SGL, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SGL {
    public final int LIZ;
    public final C0SGH LIZIZ;
    public final boolean LIZJ;
    public final float LIZLLL;
    public final C0SGM LJ;
    public final JediIntEvent LJFF;
    public final int LJI;
    public final boolean LJII;
    public final C723090SHw LJIIIIZZ;
    public final boolean LJIIIZ;
    public final float LJIIJ;
    public final JediBooleanEvent LJIIJJI;
    public final boolean LJIIL;
    public final JediUnitEvent LJIILIIL;
    public final JediUnitEvent LJIILJJIL;
    public final JediIntEvent LJIILL;
    public final JediIntEvent LJIILLIIL;
    public final boolean LJIIZILJ;
    public final UIEvent<Unit> LJIJ;
    public final boolean LJIJI;
    public final boolean LJIJJ;
    public final boolean LJIJJLI;
    public final int LJIL;
    public final boolean LJJ;
    public final String LJJI;
    public final boolean LJJIFFI;
    public final MutableLiveData<Triple<Integer, Integer, Intent>> LJJII;
    public final boolean LJJIII;
    public final List<MusicBuzModel> LJJIIJ;
    public final boolean LJJIIJZLJL;
    public final boolean LJJIIZ;
    public final boolean LJJIIZI;
    public final InterfaceC2260771DUa LJJIJ;
    public final boolean LJJIJIIJI;
    public final boolean LJJIJIIJIL;
    public final boolean LJJIJIL;
    public final JediUnitEvent LJJIJL;
    public final boolean LJJIJLIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SGL)) {
            return false;
        }
        C0SGL c0sgl = (C0SGL) obj;
        return this.LIZ == c0sgl.LIZ && Intrinsics.areEqual(this.LIZIZ, c0sgl.LIZIZ) && this.LIZJ == c0sgl.LIZJ && Float.compare(this.LIZLLL, c0sgl.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, c0sgl.LJ) && Intrinsics.areEqual(this.LJFF, c0sgl.LJFF) && this.LJI == c0sgl.LJI && this.LJII == c0sgl.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c0sgl.LJIIIIZZ) && this.LJIIIZ == c0sgl.LJIIIZ && Float.compare(this.LJIIJ, c0sgl.LJIIJ) == 0 && Intrinsics.areEqual(this.LJIIJJI, c0sgl.LJIIJJI) && this.LJIIL == c0sgl.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c0sgl.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0sgl.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c0sgl.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c0sgl.LJIILLIIL) && this.LJIIZILJ == c0sgl.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c0sgl.LJIJ) && this.LJIJI == c0sgl.LJIJI && this.LJIJJ == c0sgl.LJIJJ && this.LJIJJLI == c0sgl.LJIJJLI && this.LJIL == c0sgl.LJIL && this.LJJ == c0sgl.LJJ && Intrinsics.areEqual(this.LJJI, c0sgl.LJJI) && this.LJJIFFI == c0sgl.LJJIFFI && Intrinsics.areEqual(this.LJJII, c0sgl.LJJII) && this.LJJIII == c0sgl.LJJIII && Intrinsics.areEqual(this.LJJIIJ, c0sgl.LJJIIJ) && this.LJJIIJZLJL == c0sgl.LJJIIJZLJL && this.LJJIIZ == c0sgl.LJJIIZ && this.LJJIIZI == c0sgl.LJJIIZI && Intrinsics.areEqual(this.LJJIJ, c0sgl.LJJIJ) && this.LJJIJIIJI == c0sgl.LJJIJIIJI && this.LJJIJIIJIL == c0sgl.LJJIJIIJIL && this.LJJIJIL == c0sgl.LJJIJIL && Intrinsics.areEqual(this.LJJIJL, c0sgl.LJJIJL) && this.LJJIJLIJ == c0sgl.LJJIJLIJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        C723090SHw c723090SHw = this.LJIIIIZZ;
        int iHashCode2 = (((((((((iHashCode + (c723090SHw == null ? 0 : c723090SHw.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJIIJ)) * 31) + this.LJIIJJI.hashCode()) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        JediUnitEvent jediUnitEvent = this.LJIILIIL;
        int iHashCode3 = (iHashCode2 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.LJIILJJIL;
        int iHashCode4 = (((((((iHashCode3 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL.hashCode()) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31;
        UIEvent<Unit> uIEvent = this.LJIJ;
        int iHashCode5 = (((((((((((iHashCode4 + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + (this.LJIJJ ? 1231 : 1237)) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31) + this.LJIL) * 31) + (this.LJJ ? 1231 : 1237)) * 31;
        String str = this.LJJI;
        int iHashCode6 = (((((((iHashCode5 + (str == null ? 0 : str.hashCode())) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31) + this.LJJII.hashCode()) * 31) + (this.LJJIII ? 1231 : 1237)) * 31;
        List<MusicBuzModel> list = this.LJJIIJ;
        int iHashCode7 = (((((((iHashCode6 + (list == null ? 0 : list.hashCode())) * 31) + (this.LJJIIJZLJL ? 1231 : 1237)) * 31) + (this.LJJIIZ ? 1231 : 1237)) * 31) + (this.LJJIIZI ? 1231 : 1237)) * 31;
        InterfaceC2260771DUa interfaceC2260771DUa = this.LJJIJ;
        int iHashCode8 = (((((((iHashCode7 + (interfaceC2260771DUa == null ? 0 : interfaceC2260771DUa.hashCode())) * 31) + (this.LJJIJIIJI ? 1231 : 1237)) * 31) + (this.LJJIJIIJIL ? 1231 : 1237)) * 31) + (this.LJJIJIL ? 1231 : 1237)) * 31;
        JediUnitEvent jediUnitEvent3 = this.LJJIJL;
        return ((iHashCode8 + (jediUnitEvent3 != null ? jediUnitEvent3.hashCode() : 0)) * 31) + (this.LJJIJLIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "MusicPanelUIState(panelState=" + this.LIZ + ", musicSelectionConfig=" + this.LIZIZ + ", isClassicMvMode=" + this.LIZJ + ", musicVolume=" + this.LIZLLL + ", voiceVolumeInfo=" + this.LJ + ", playDuration=" + this.LJFF + ", containsVideo=" + this.LJI + ", isMulti=" + this.LJII + ", chosenMusic=" + this.LJIIIIZZ + ", isShowVolumePanel=" + this.LJIIIZ + ", waveProgress=" + this.LJIIJ + ", canCutMusic=" + this.LJIIJJI + ", useWholeMusic=" + this.LJIIL + ", cleanUISelectedMusic=" + this.LJIILIIL + ", cleanTemplateMusicSelectStatus=" + this.LJIILJJIL + ", lyricIconShow=" + this.LJIILL + ", musicStickerIconShow=" + this.LJIILLIIL + ", voiceVolumeDisable=" + this.LJIIZILJ + ", voiceDisableEvent=" + this.LJIJ + ", needLoading=" + this.LJIJI + ", singleImagePublishAsImageGroup=" + this.LJIJJ + ", needBackGround=" + this.LJIJJLI + ", musicBeatState=" + this.LJIL + ", audioEditTipShow=" + this.LJJ + ", audioEditTipContent=" + this.LJJI + ", isAdvancedEditDraft=" + this.LJJIFFI + ", onActivityResult=" + this.LJJII + ", needHideImport=" + this.LJJIII + ", updatedTopMusic=" + this.LJJIIJ + ", fakeForDuet=" + this.LJJIIJZLJL + ", videoFromShoot=" + this.LJJIIZ + ", isLivePhoto=" + this.LJJIIZI + ", onMusicPanelBottomListener=" + this.LJJIJ + ", hasOriginVoice=" + this.LJJIJIIJI + ", advMusicCanMusicBeat=" + this.LJJIJIIJIL + ", enableAdvMusicBeat=" + this.LJJIJIL + ", cleanAdvMusic=" + this.LJJIJL + ", isImageMode=" + this.LJJIJLIJ + ')';
    }

    public static C0SGL LIZ(C0SGL c0sgl, int i, C0SGH c0sgh, float f, C0SGM c0sgm, JediIntEvent jediIntEvent, int i2, C723090SHw c723090SHw, boolean z, float f2, JediBooleanEvent jediBooleanEvent, boolean z2, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediIntEvent jediIntEvent2, boolean z3, UIEvent uIEvent, boolean z4, int i3, boolean z5, String str, boolean z6, List list, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, JediUnitEvent jediUnitEvent3, int i4, int i5) {
        boolean z12;
        boolean z13;
        JediIntEvent musicStickerIconShow;
        boolean z14;
        boolean z15;
        MutableLiveData<Triple<Integer, Integer, Intent>> onActivityResult;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19 = z11;
        boolean z20 = z10;
        boolean z21 = z9;
        List list2 = list;
        JediUnitEvent jediUnitEvent4 = jediUnitEvent;
        boolean z22 = z6;
        boolean z23 = z3;
        boolean z24 = z;
        int i6 = i3;
        JediIntEvent lyricIconShow = jediIntEvent2;
        JediUnitEvent jediUnitEvent5 = jediUnitEvent2;
        JediIntEvent playDuration = jediIntEvent;
        boolean z25 = z4;
        float f3 = f2;
        C723090SHw c723090SHw2 = c723090SHw;
        int i7 = i2;
        UIEvent uIEvent2 = uIEvent;
        boolean z26 = z8;
        C0SGM voiceVolumeInfo = c0sgm;
        JediUnitEvent jediUnitEvent6 = jediUnitEvent3;
        boolean z27 = z5;
        float f4 = f;
        String str2 = str;
        boolean z28 = z2;
        C0SGH musicSelectionConfig = c0sgh;
        boolean z29 = z7;
        JediBooleanEvent canCutMusic = jediBooleanEvent;
        int i8 = i;
        if ((i4 & 1) != 0) {
            i8 = c0sgl.LIZ;
        }
        if ((i4 & 2) != 0) {
            musicSelectionConfig = c0sgl.LIZIZ;
        }
        if ((i4 & 4) != 0) {
            z12 = c0sgl.LIZJ;
        } else {
            z12 = false;
        }
        if ((i4 & 8) != 0) {
            f4 = c0sgl.LIZLLL;
        }
        if ((i4 & 16) != 0) {
            voiceVolumeInfo = c0sgl.LJ;
        }
        if ((i4 & 32) != 0) {
            playDuration = c0sgl.LJFF;
        }
        if ((i4 & 64) != 0) {
            i7 = c0sgl.LJI;
        }
        if ((i4 & 128) != 0) {
            z13 = c0sgl.LJII;
        } else {
            z13 = false;
        }
        if ((i4 & 256) != 0) {
            c723090SHw2 = c0sgl.LJIIIIZZ;
        }
        if ((i4 & 512) != 0) {
            z24 = c0sgl.LJIIIZ;
        }
        if ((i4 & 1024) != 0) {
            f3 = c0sgl.LJIIJ;
        }
        if ((i4 & 2048) != 0) {
            canCutMusic = c0sgl.LJIIJJI;
        }
        if ((i4 & 4096) != 0) {
            z28 = c0sgl.LJIIL;
        }
        if ((i4 & 8192) != 0) {
            jediUnitEvent4 = c0sgl.LJIILIIL;
        }
        if ((i4 & 16384) != 0) {
            jediUnitEvent5 = c0sgl.LJIILJJIL;
        }
        if ((32768 & i4) != 0) {
            lyricIconShow = c0sgl.LJIILL;
        }
        InterfaceC2260771DUa interfaceC2260771DUa = null;
        if ((65536 & i4) != 0) {
            musicStickerIconShow = c0sgl.LJIILLIIL;
        } else {
            musicStickerIconShow = null;
        }
        if ((131072 & i4) != 0) {
            z23 = c0sgl.LJIIZILJ;
        }
        if ((262144 & i4) != 0) {
            uIEvent2 = c0sgl.LJIJ;
        }
        if ((524288 & i4) != 0) {
            z25 = c0sgl.LJIJI;
        }
        if ((1048576 & i4) != 0) {
            z14 = c0sgl.LJIJJ;
        } else {
            z14 = false;
        }
        if ((2097152 & i4) != 0) {
            z15 = c0sgl.LJIJJLI;
        } else {
            z15 = false;
        }
        if ((4194304 & i4) != 0) {
            i6 = c0sgl.LJIL;
        }
        if ((8388608 & i4) != 0) {
            z27 = c0sgl.LJJ;
        }
        if ((16777216 & i4) != 0) {
            str2 = c0sgl.LJJI;
        }
        if ((33554432 & i4) != 0) {
            z22 = c0sgl.LJJIFFI;
        }
        if ((67108864 & i4) != 0) {
            onActivityResult = c0sgl.LJJII;
        } else {
            onActivityResult = null;
        }
        if ((134217728 & i4) != 0) {
            z16 = c0sgl.LJJIII;
        } else {
            z16 = false;
        }
        if ((268435456 & i4) != 0) {
            list2 = c0sgl.LJJIIJ;
        }
        if ((536870912 & i4) != 0) {
            z29 = c0sgl.LJJIIJZLJL;
        }
        if ((1073741824 & i4) != 0) {
            z26 = c0sgl.LJJIIZ;
        }
        if ((i4 & Integer.MIN_VALUE) != 0) {
            z17 = c0sgl.LJJIIZI;
        } else {
            z17 = false;
        }
        if ((i5 & 1) != 0) {
            interfaceC2260771DUa = c0sgl.LJJIJ;
        }
        if ((i5 & 2) != 0) {
            z21 = c0sgl.LJJIJIIJI;
        }
        if ((i5 & 4) != 0) {
            z20 = c0sgl.LJJIJIIJIL;
        }
        if ((i5 & 8) != 0) {
            z19 = c0sgl.LJJIJIL;
        }
        if ((i5 & 16) != 0) {
            jediUnitEvent6 = c0sgl.LJJIJL;
        }
        if ((i5 & 32) != 0) {
            z18 = c0sgl.LJJIJLIJ;
        } else {
            z18 = false;
        }
        c0sgl.getClass();
        Intrinsics.checkNotNullParameter(musicSelectionConfig, "musicSelectionConfig");
        Intrinsics.checkNotNullParameter(voiceVolumeInfo, "voiceVolumeInfo");
        Intrinsics.checkNotNullParameter(playDuration, "playDuration");
        Intrinsics.checkNotNullParameter(canCutMusic, "canCutMusic");
        Intrinsics.checkNotNullParameter(lyricIconShow, "lyricIconShow");
        Intrinsics.checkNotNullParameter(musicStickerIconShow, "musicStickerIconShow");
        Intrinsics.checkNotNullParameter(onActivityResult, "onActivityResult");
        return new C0SGL(i8, musicSelectionConfig, z12, f4, voiceVolumeInfo, playDuration, i7, z13, c723090SHw2, z24, f3, canCutMusic, z28, jediUnitEvent4, jediUnitEvent5, lyricIconShow, musicStickerIconShow, z23, uIEvent2, z25, z14, z15, i6, z27, str2, z22, onActivityResult, z16, list2, z29, z26, z17, interfaceC2260771DUa, z21, z20, z19, jediUnitEvent6, z18);
    }

    public C0SGL(int i, C0SGH musicSelectionConfig, boolean z, float f, C0SGM voiceVolumeInfo, JediIntEvent playDuration, int i2, boolean z2, C723090SHw c723090SHw, boolean z3, float f2, JediBooleanEvent canCutMusic, boolean z4, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediIntEvent lyricIconShow, JediIntEvent musicStickerIconShow, boolean z5, UIEvent<Unit> uIEvent, boolean z6, boolean z7, boolean z8, int i3, boolean z9, String str, boolean z10, MutableLiveData<Triple<Integer, Integer, Intent>> onActivityResult, boolean z11, List<MusicBuzModel> list, boolean z12, boolean z13, boolean z14, InterfaceC2260771DUa interfaceC2260771DUa, boolean z15, boolean z16, boolean z17, JediUnitEvent jediUnitEvent3, boolean z18) {
        Intrinsics.checkNotNullParameter(musicSelectionConfig, "musicSelectionConfig");
        Intrinsics.checkNotNullParameter(voiceVolumeInfo, "voiceVolumeInfo");
        Intrinsics.checkNotNullParameter(playDuration, "playDuration");
        Intrinsics.checkNotNullParameter(canCutMusic, "canCutMusic");
        Intrinsics.checkNotNullParameter(lyricIconShow, "lyricIconShow");
        Intrinsics.checkNotNullParameter(musicStickerIconShow, "musicStickerIconShow");
        Intrinsics.checkNotNullParameter(onActivityResult, "onActivityResult");
        this.LIZ = i;
        this.LIZIZ = musicSelectionConfig;
        this.LIZJ = z;
        this.LIZLLL = f;
        this.LJ = voiceVolumeInfo;
        this.LJFF = playDuration;
        this.LJI = i2;
        this.LJII = z2;
        this.LJIIIIZZ = c723090SHw;
        this.LJIIIZ = z3;
        this.LJIIJ = f2;
        this.LJIIJJI = canCutMusic;
        this.LJIIL = z4;
        this.LJIILIIL = jediUnitEvent;
        this.LJIILJJIL = jediUnitEvent2;
        this.LJIILL = lyricIconShow;
        this.LJIILLIIL = musicStickerIconShow;
        this.LJIIZILJ = z5;
        this.LJIJ = uIEvent;
        this.LJIJI = z6;
        this.LJIJJ = z7;
        this.LJIJJLI = z8;
        this.LJIL = i3;
        this.LJJ = z9;
        this.LJJI = str;
        this.LJJIFFI = z10;
        this.LJJII = onActivityResult;
        this.LJJIII = z11;
        this.LJJIIJ = list;
        this.LJJIIJZLJL = z12;
        this.LJJIIZ = z13;
        this.LJJIIZI = z14;
        this.LJJIJ = interfaceC2260771DUa;
        this.LJJIJIIJI = z15;
        this.LJJIJIIJIL = z16;
        this.LJJIJIL = z17;
        this.LJJIJL = jediUnitEvent3;
        this.LJJIJLIJ = z18;
    }
}
