package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SSD, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SSD {
    public final C0SQG LIZ;
    public final C0SQF LIZIZ;
    public final NLEModel LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;
    public final boolean LJIIJJI;
    public final UIEvent<String> LJIIL;
    public final UIEvent<Integer> LJIILIIL;
    public final UIEvent<Pair<NLETrackSlot, TrackStyle>> LJIILJJIL;
    public final UIEvent<TrackStyle> LJIILL;
    public final UIEvent<Unit> LJIILLIIL;
    public final UIEvent<TrackStyle> LJIIZILJ;
    public final UIEvent<NLETrackSlot> LJIJ;
    public final UIEvent<C0SQD> LJIJI;
    public final UIEvent<Unit> LJIJJ;
    public final UIEvent<C0SQN> LJIJJLI;
    public final UIEvent<C0SQM> LJIL;
    public final C0SQQ LJJ;
    public final boolean LJJI;
    public final boolean LJJIFFI;
    public final boolean LJJII;
    public final boolean LJJIII;
    public final Boolean LJJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SSD)) {
            return false;
        }
        C0SSD c0ssd = (C0SSD) obj;
        return Intrinsics.areEqual(this.LIZ, c0ssd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ssd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ssd.LIZJ) && this.LIZLLL == c0ssd.LIZLLL && this.LJ == c0ssd.LJ && this.LJFF == c0ssd.LJFF && this.LJI == c0ssd.LJI && this.LJII == c0ssd.LJII && this.LJIIIIZZ == c0ssd.LJIIIIZZ && this.LJIIIZ == c0ssd.LJIIIZ && this.LJIIJ == c0ssd.LJIIJ && this.LJIIJJI == c0ssd.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c0ssd.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0ssd.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0ssd.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c0ssd.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c0ssd.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c0ssd.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c0ssd.LJIJ) && Intrinsics.areEqual(this.LJIJI, c0ssd.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c0ssd.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c0ssd.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c0ssd.LJIL) && Intrinsics.areEqual(this.LJJ, c0ssd.LJJ) && this.LJJI == c0ssd.LJJI && this.LJJIFFI == c0ssd.LJJIFFI && this.LJJII == c0ssd.LJJII && this.LJJIII == c0ssd.LJJIII && Intrinsics.areEqual(this.LJJIIJ, c0ssd.LJJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        UIEvent<String> uIEvent = this.LJIIL;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<Integer> uIEvent2 = this.LJIILIIL;
        int iHashCode3 = (iHashCode2 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Pair<NLETrackSlot, TrackStyle>> uIEvent3 = this.LJIILJJIL;
        int iHashCode4 = (iHashCode3 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31;
        UIEvent<TrackStyle> uIEvent4 = this.LJIILL;
        int iHashCode5 = (iHashCode4 + (uIEvent4 == null ? 0 : uIEvent4.hashCode())) * 31;
        UIEvent<Unit> uIEvent5 = this.LJIILLIIL;
        int iHashCode6 = (iHashCode5 + (uIEvent5 == null ? 0 : uIEvent5.hashCode())) * 31;
        UIEvent<TrackStyle> uIEvent6 = this.LJIIZILJ;
        int iHashCode7 = (iHashCode6 + (uIEvent6 == null ? 0 : uIEvent6.hashCode())) * 31;
        UIEvent<NLETrackSlot> uIEvent7 = this.LJIJ;
        int iHashCode8 = (iHashCode7 + (uIEvent7 == null ? 0 : uIEvent7.hashCode())) * 31;
        UIEvent<C0SQD> uIEvent8 = this.LJIJI;
        int iHashCode9 = (iHashCode8 + (uIEvent8 == null ? 0 : uIEvent8.hashCode())) * 31;
        UIEvent<Unit> uIEvent9 = this.LJIJJ;
        int iHashCode10 = (iHashCode9 + (uIEvent9 == null ? 0 : uIEvent9.hashCode())) * 31;
        UIEvent<C0SQN> uIEvent10 = this.LJIJJLI;
        int iHashCode11 = (iHashCode10 + (uIEvent10 == null ? 0 : uIEvent10.hashCode())) * 31;
        UIEvent<C0SQM> uIEvent11 = this.LJIL;
        int iHashCode12 = (((((((((((iHashCode11 + (uIEvent11 == null ? 0 : uIEvent11.hashCode())) * 31) + this.LJJ.hashCode()) * 31) + (this.LJJI ? 1231 : 1237)) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31) + (this.LJJII ? 1231 : 1237)) * 31) + (this.LJJIII ? 1231 : 1237)) * 31;
        Boolean bool = this.LJJIIJ;
        return iHashCode12 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "TrackPanelState(nleModel=" + this.LIZ + ", trackDisplayState=" + this.LIZIZ + ", stageNLEModel=" + this.LIZJ + ", addMediaBtnVisibility=" + this.LIZLLL + ", nullAudioTrackVisibility=" + this.LJ + ", videoMuteBtnVisibility=" + this.LJFF + ", compressedTrackListVisibility=" + this.LJI + ", timeRulerVisibility=" + this.LJII + ", panelScalable=" + this.LJIIIIZZ + ", panelFocusable=" + this.LJIIIZ + ", panelImportantForAccessibility=" + this.LJIIJ + ", mainTrackDraggable=" + this.LJIIJJI + ", announceForAccessibility=" + this.LJIIL + ", sendAccessibilityEvent=" + this.LJIILIIL + ", selectedSlot=" + this.LJIILJJIL + ", changeSelectedSlotStyleEvent=" + this.LJIILL + ", unSelectCurrentSlot=" + this.LJIILLIIL + ", selectCurrentSlot=" + this.LJIIZILJ + ", selectAudioSlotInRange=" + this.LJIJ + ", setActionListenerEvent=" + this.LJIJI + ", triggerInitObserverEvent=" + this.LJIJJ + ", updatePlayStateEvent=" + this.LJIJJLI + ", mainTrackItemDisplayStyleEvent=" + this.LJIL + ", mainTrackBottomRightIconState=" + this.LJJ + ", enableMainTrackAutoSelectNext=" + this.LJJI + ", enableSubTrackAutoSelectNext=" + this.LJJIFFI + ", enableAutoUnselectCurrentSubTrack=" + this.LJJII + ", isSupportNewAdvTrackSticker=" + this.LJJIII + ", hasOriginVoice=" + this.LJJIIJ + ')';
    }

    public C0SSD(C0SQG nleModel, C0SQF trackDisplayState, NLEModel stageNLEModel, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, boolean z8, UIEvent<String> uIEvent, UIEvent<Integer> uIEvent2, UIEvent<Pair<NLETrackSlot, TrackStyle>> uIEvent3, UIEvent<TrackStyle> uIEvent4, UIEvent<Unit> uIEvent5, UIEvent<TrackStyle> uIEvent6, UIEvent<NLETrackSlot> uIEvent7, UIEvent<C0SQD> uIEvent8, UIEvent<Unit> uIEvent9, UIEvent<C0SQN> uIEvent10, UIEvent<C0SQM> uIEvent11, C0SQQ mainTrackBottomRightIconState, boolean z9, boolean z10, boolean z11, boolean z12, Boolean bool) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(trackDisplayState, "trackDisplayState");
        Intrinsics.checkNotNullParameter(stageNLEModel, "stageNLEModel");
        Intrinsics.checkNotNullParameter(mainTrackBottomRightIconState, "mainTrackBottomRightIconState");
        this.LIZ = nleModel;
        this.LIZIZ = trackDisplayState;
        this.LIZJ = stageNLEModel;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = z5;
        this.LJIIIIZZ = z6;
        this.LJIIIZ = z7;
        this.LJIIJ = i;
        this.LJIIJJI = z8;
        this.LJIIL = uIEvent;
        this.LJIILIIL = uIEvent2;
        this.LJIILJJIL = uIEvent3;
        this.LJIILL = uIEvent4;
        this.LJIILLIIL = uIEvent5;
        this.LJIIZILJ = uIEvent6;
        this.LJIJ = uIEvent7;
        this.LJIJI = uIEvent8;
        this.LJIJJ = uIEvent9;
        this.LJIJJLI = uIEvent10;
        this.LJIL = uIEvent11;
        this.LJJ = mainTrackBottomRightIconState;
        this.LJJI = z9;
        this.LJJIFFI = z10;
        this.LJJII = z11;
        this.LJJIII = z12;
        this.LJJIIJ = bool;
    }

    public static C0SSD LIZ(C0SSD c0ssd, C0SQG c0sqg, C0SQF c0sqf, NLEModel nLEModel, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, boolean z8, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, UIEvent uIEvent5, UIEvent uIEvent6, UIEvent uIEvent7, UIEvent uIEvent8, UIEvent uIEvent9, UIEvent uIEvent10, UIEvent uIEvent11, C0SQQ c0sqq, boolean z9, boolean z10, Boolean bool, int i2) {
        boolean z11;
        boolean z12;
        boolean z13 = z9;
        C0SQQ mainTrackBottomRightIconState = c0sqq;
        boolean z14 = z7;
        UIEvent uIEvent12 = uIEvent11;
        UIEvent uIEvent13 = uIEvent9;
        UIEvent uIEvent14 = uIEvent6;
        boolean z15 = z10;
        UIEvent uIEvent15 = uIEvent3;
        boolean z16 = z3;
        UIEvent uIEvent16 = uIEvent8;
        UIEvent uIEvent17 = uIEvent2;
        UIEvent uIEvent18 = uIEvent;
        boolean z17 = z8;
        int i3 = i;
        Boolean bool2 = bool;
        C0SQF trackDisplayState = c0sqf;
        UIEvent uIEvent19 = uIEvent5;
        UIEvent uIEvent20 = uIEvent10;
        boolean z18 = z6;
        boolean z19 = z5;
        boolean z20 = z4;
        UIEvent uIEvent21 = uIEvent7;
        boolean z21 = z2;
        boolean z22 = z;
        NLEModel stageNLEModel = nLEModel;
        UIEvent uIEvent22 = uIEvent4;
        C0SQG nleModel = c0sqg;
        if ((i2 & 1) != 0) {
            nleModel = c0ssd.LIZ;
        }
        if ((i2 & 2) != 0) {
            trackDisplayState = c0ssd.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            stageNLEModel = c0ssd.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z22 = c0ssd.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            z21 = c0ssd.LJ;
        }
        if ((i2 & 32) != 0) {
            z16 = c0ssd.LJFF;
        }
        if ((i2 & 64) != 0) {
            z20 = c0ssd.LJI;
        }
        if ((i2 & 128) != 0) {
            z19 = c0ssd.LJII;
        }
        if ((i2 & 256) != 0) {
            z18 = c0ssd.LJIIIIZZ;
        }
        if ((i2 & 512) != 0) {
            z14 = c0ssd.LJIIIZ;
        }
        if ((i2 & 1024) != 0) {
            i3 = c0ssd.LJIIJ;
        }
        if ((i2 & 2048) != 0) {
            z17 = c0ssd.LJIIJJI;
        }
        if ((i2 & 4096) != 0) {
            uIEvent18 = c0ssd.LJIIL;
        }
        if ((i2 & 8192) != 0) {
            uIEvent17 = c0ssd.LJIILIIL;
        }
        if ((i2 & 16384) != 0) {
            uIEvent15 = c0ssd.LJIILJJIL;
        }
        if ((32768 & i2) != 0) {
            uIEvent22 = c0ssd.LJIILL;
        }
        if ((65536 & i2) != 0) {
            uIEvent19 = c0ssd.LJIILLIIL;
        }
        if ((131072 & i2) != 0) {
            uIEvent14 = c0ssd.LJIIZILJ;
        }
        if ((262144 & i2) != 0) {
            uIEvent21 = c0ssd.LJIJ;
        }
        if ((524288 & i2) != 0) {
            uIEvent16 = c0ssd.LJIJI;
        }
        if ((1048576 & i2) != 0) {
            uIEvent13 = c0ssd.LJIJJ;
        }
        if ((2097152 & i2) != 0) {
            uIEvent20 = c0ssd.LJIJJLI;
        }
        if ((4194304 & i2) != 0) {
            uIEvent12 = c0ssd.LJIL;
        }
        if ((8388608 & i2) != 0) {
            mainTrackBottomRightIconState = c0ssd.LJJ;
        }
        if ((16777216 & i2) != 0) {
            z11 = c0ssd.LJJI;
        } else {
            z11 = false;
        }
        if ((33554432 & i2) != 0) {
            z13 = c0ssd.LJJIFFI;
        }
        if ((67108864 & i2) != 0) {
            z15 = c0ssd.LJJII;
        }
        if ((134217728 & i2) != 0) {
            z12 = c0ssd.LJJIII;
        } else {
            z12 = false;
        }
        if ((i2 & 268435456) != 0) {
            bool2 = c0ssd.LJJIIJ;
        }
        c0ssd.getClass();
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(trackDisplayState, "trackDisplayState");
        Intrinsics.checkNotNullParameter(stageNLEModel, "stageNLEModel");
        Intrinsics.checkNotNullParameter(mainTrackBottomRightIconState, "mainTrackBottomRightIconState");
        return new C0SSD(nleModel, trackDisplayState, stageNLEModel, z22, z21, z16, z20, z19, z18, z14, i3, z17, uIEvent18, uIEvent17, uIEvent15, uIEvent22, uIEvent19, uIEvent14, uIEvent21, uIEvent16, uIEvent13, uIEvent20, uIEvent12, mainTrackBottomRightIconState, z11, z13, z15, z12, bool2);
    }
}
