package X;

import androidx.core.view.ViewCompat;
import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.shortvideo.subtitle.LanguageData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SlotsType;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lhO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1372030lhO {
    public final UIEvent<Unit> LIZ;
    public final UIEvent<Unit> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final UIEvent<Boolean> LJ;
    public final UIEvent<ToolsSeekBarState.Action> LJFF;
    public final boolean LJI;
    public final ArrayList<UtteranceWithWords> LJII;
    public final ArrayList<UtteranceWithWords> LJIIIIZZ;
    public final UIEvent<Unit> LJIIIZ;
    public final UIEvent<Unit> LJIIJ;
    public final String LJIIJJI;
    public final UIEvent<AbstractC1371920lhD> LJIIL;
    public final List<C1355100lG5> LJIILIIL;
    public final UIEvent<Unit> LJIILJJIL;
    public final UIEvent<Unit> LJIILL;
    public final UIEvent<Unit> LJIILLIIL;
    public final UIEvent<Unit> LJIIZILJ;
    public final UIEvent<Boolean> LJIJ;
    public final UIEvent<AbstractC1371810lh2> LJIJI;
    public final SlotsType LJIJJ;
    public final Map<SlotsType, LanguageData> LJIJJLI;
    public final boolean LJIL;
    public final boolean LJJ;
    public final int LJJI;

    public C1372030lhO() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1372030lhO)) {
            return false;
        }
        C1372030lhO c1372030lhO = (C1372030lhO) obj;
        return Intrinsics.areEqual(this.LIZ, c1372030lhO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1372030lhO.LIZIZ) && this.LIZJ == c1372030lhO.LIZJ && this.LIZLLL == c1372030lhO.LIZLLL && Intrinsics.areEqual(this.LJ, c1372030lhO.LJ) && Intrinsics.areEqual(this.LJFF, c1372030lhO.LJFF) && this.LJI == c1372030lhO.LJI && Intrinsics.areEqual(this.LJII, c1372030lhO.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1372030lhO.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1372030lhO.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1372030lhO.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1372030lhO.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1372030lhO.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1372030lhO.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1372030lhO.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1372030lhO.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1372030lhO.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1372030lhO.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1372030lhO.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1372030lhO.LJIJI) && this.LJIJJ == c1372030lhO.LJIJJ && Intrinsics.areEqual(this.LJIJJLI, c1372030lhO.LJIJJLI) && this.LJIL == c1372030lhO.LJIL && this.LJJ == c1372030lhO.LJJ && this.LJJI == c1372030lhO.LJJI;
    }

    public final int hashCode() {
        UIEvent<Unit> uIEvent = this.LIZ;
        int iHashCode = (uIEvent == null ? 0 : uIEvent.hashCode()) * 31;
        UIEvent<Unit> uIEvent2 = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        UIEvent<Boolean> uIEvent3 = this.LJ;
        int iHashCode3 = (((((((((iHashCode2 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        UIEvent<Unit> uIEvent4 = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (uIEvent4 == null ? 0 : uIEvent4.hashCode())) * 31;
        UIEvent<Unit> uIEvent5 = this.LJIIJ;
        int iHashCode5 = (((((iHashCode4 + (uIEvent5 == null ? 0 : uIEvent5.hashCode())) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31;
        List<C1355100lG5> list = this.LJIILIIL;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        UIEvent<Unit> uIEvent6 = this.LJIILJJIL;
        int iHashCode7 = (iHashCode6 + (uIEvent6 == null ? 0 : uIEvent6.hashCode())) * 31;
        UIEvent<Unit> uIEvent7 = this.LJIILL;
        int iHashCode8 = (iHashCode7 + (uIEvent7 == null ? 0 : uIEvent7.hashCode())) * 31;
        UIEvent<Unit> uIEvent8 = this.LJIILLIIL;
        int iHashCode9 = (iHashCode8 + (uIEvent8 == null ? 0 : uIEvent8.hashCode())) * 31;
        UIEvent<Unit> uIEvent9 = this.LJIIZILJ;
        int iHashCode10 = (iHashCode9 + (uIEvent9 == null ? 0 : uIEvent9.hashCode())) * 31;
        UIEvent<Boolean> uIEvent10 = this.LJIJ;
        int iHashCode11 = (iHashCode10 + (uIEvent10 == null ? 0 : uIEvent10.hashCode())) * 31;
        UIEvent<AbstractC1371810lh2> uIEvent11 = this.LJIJI;
        return ((((((((((iHashCode11 + (uIEvent11 != null ? uIEvent11.hashCode() : 0)) * 31) + this.LJIJJ.hashCode()) * 31) + this.LJIJJLI.hashCode()) * 31) + (this.LJIL ? 1231 : 1237)) * 31) + (this.LJJ ? 1231 : 1237)) * 31) + this.LJJI;
    }

    public final String toString() {
        return "NewInfiniSubtitleState(showEmptyView=" + this.LIZ + ", showErrorView=" + this.LIZIZ + ", curTime=" + this.LIZJ + ", totalTime=" + this.LIZLLL + ", updatePlayBtnState=" + this.LJ + ", progressAction=" + this.LJFF + ", playState=" + this.LJI + ", subtitleWithEmpty=" + this.LJII + ", subtitleList=" + this.LJIIIIZZ + ", applyDefaultSubtitle=" + this.LJIIIZ + ", resetOriginalSubtitles=" + this.LJIIJ + ", originalLanguage=" + this.LJIIJJI + ", changeToMandarinState=" + this.LJIIL + ", subtitleTemplateList=" + this.LJIILIIL + ", dismissTemplateChangeLoading=" + this.LJIILJJIL + ", loadingForChangeLanguage=" + this.LJIILL + ", onBackPressed=" + this.LJIILLIIL + ", hideKeyboard=" + this.LJIIZILJ + ", applySubtitlesTemplateSuccess=" + this.LJIJ + ", showState=" + this.LJIJI + ", chooseType=" + this.LJIJJ + ", slotsToOriginalLanguage=" + this.LJIJJLI + ", hasVoice=" + this.LJIL + ", hasMusic=" + this.LJJ + ", loadingPhase=" + this.LJJI + ')';
    }

    public /* synthetic */ C1372030lhO(int i) {
        UIEvent uIEvent = new UIEvent(ToolsSeekBarState.Action.PAUSE);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        UIEvent uIEvent2 = new UIEvent(C1371930lhE.LIZIZ);
        SlotsType slotsType = SlotsType.ORIGINAL;
        this(null, null, 0, 0, null, uIEvent, false, arrayList, arrayList2, null, null, "mandarin", uIEvent2, null, null, null, null, null, null, null, slotsType, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(slotsType, new LanguageData("mandarin", "mandarin")), TuplesKt.to(SlotsType.MUSIC, new LanguageData("mandarin", "mandarin"))), false, false, 0);
    }

    public C1372030lhO(UIEvent<Unit> uIEvent, UIEvent<Unit> uIEvent2, int i, int i2, UIEvent<Boolean> uIEvent3, UIEvent<ToolsSeekBarState.Action> progressAction, boolean z, ArrayList<UtteranceWithWords> subtitleWithEmpty, ArrayList<UtteranceWithWords> subtitleList, UIEvent<Unit> uIEvent4, UIEvent<Unit> uIEvent5, String originalLanguage, UIEvent<AbstractC1371920lhD> changeToMandarinState, List<C1355100lG5> list, UIEvent<Unit> uIEvent6, UIEvent<Unit> uIEvent7, UIEvent<Unit> uIEvent8, UIEvent<Unit> uIEvent9, UIEvent<Boolean> uIEvent10, UIEvent<AbstractC1371810lh2> uIEvent11, SlotsType chooseType, Map<SlotsType, LanguageData> slotsToOriginalLanguage, boolean z2, boolean z3, int i3) {
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        Intrinsics.checkNotNullParameter(subtitleWithEmpty, "subtitleWithEmpty");
        Intrinsics.checkNotNullParameter(subtitleList, "subtitleList");
        Intrinsics.checkNotNullParameter(originalLanguage, "originalLanguage");
        Intrinsics.checkNotNullParameter(changeToMandarinState, "changeToMandarinState");
        Intrinsics.checkNotNullParameter(chooseType, "chooseType");
        Intrinsics.checkNotNullParameter(slotsToOriginalLanguage, "slotsToOriginalLanguage");
        this.LIZ = uIEvent;
        this.LIZIZ = uIEvent2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = uIEvent3;
        this.LJFF = progressAction;
        this.LJI = z;
        this.LJII = subtitleWithEmpty;
        this.LJIIIIZZ = subtitleList;
        this.LJIIIZ = uIEvent4;
        this.LJIIJ = uIEvent5;
        this.LJIIJJI = originalLanguage;
        this.LJIIL = changeToMandarinState;
        this.LJIILIIL = list;
        this.LJIILJJIL = uIEvent6;
        this.LJIILL = uIEvent7;
        this.LJIILLIIL = uIEvent8;
        this.LJIIZILJ = uIEvent9;
        this.LJIJ = uIEvent10;
        this.LJIJI = uIEvent11;
        this.LJIJJ = chooseType;
        this.LJIJJLI = slotsToOriginalLanguage;
        this.LJIL = z2;
        this.LJJ = z3;
        this.LJJI = i3;
    }

    public static C1372030lhO LIZ(C1372030lhO c1372030lhO, UIEvent uIEvent, UIEvent uIEvent2, int i, int i2, UIEvent uIEvent3, UIEvent uIEvent4, ArrayList arrayList, ArrayList arrayList2, UIEvent uIEvent5, UIEvent uIEvent6, String str, UIEvent uIEvent7, List list, UIEvent uIEvent8, UIEvent uIEvent9, UIEvent uIEvent10, UIEvent uIEvent11, UIEvent uIEvent12, UIEvent uIEvent13, SlotsType slotsType, Map map, boolean z, boolean z2, int i3, int i4) {
        boolean z3;
        int i5 = i3;
        boolean z4 = z2;
        boolean z5 = z;
        UIEvent uIEvent14 = uIEvent11;
        Map slotsToOriginalLanguage = map;
        SlotsType chooseType = slotsType;
        UIEvent uIEvent15 = uIEvent10;
        UIEvent uIEvent16 = uIEvent9;
        UIEvent uIEvent17 = uIEvent8;
        UIEvent changeToMandarinState = uIEvent7;
        String originalLanguage = str;
        ArrayList subtitleList = arrayList2;
        UIEvent uIEvent18 = uIEvent13;
        UIEvent progressAction = uIEvent4;
        List list2 = list;
        ArrayList subtitleWithEmpty = arrayList;
        UIEvent uIEvent19 = uIEvent3;
        int i6 = i2;
        UIEvent uIEvent20 = uIEvent;
        UIEvent uIEvent21 = uIEvent6;
        UIEvent uIEvent22 = uIEvent12;
        int i7 = i;
        UIEvent uIEvent23 = uIEvent2;
        UIEvent uIEvent24 = uIEvent5;
        if ((i4 & 1) != 0) {
            uIEvent20 = c1372030lhO.LIZ;
        }
        if ((i4 & 2) != 0) {
            uIEvent23 = c1372030lhO.LIZIZ;
        }
        if ((i4 & 4) != 0) {
            i7 = c1372030lhO.LIZJ;
        }
        if ((i4 & 8) != 0) {
            i6 = c1372030lhO.LIZLLL;
        }
        if ((i4 & 16) != 0) {
            uIEvent19 = c1372030lhO.LJ;
        }
        if ((i4 & 32) != 0) {
            progressAction = c1372030lhO.LJFF;
        }
        if ((i4 & 64) != 0) {
            z3 = c1372030lhO.LJI;
        } else {
            z3 = false;
        }
        if ((i4 & 128) != 0) {
            subtitleWithEmpty = c1372030lhO.LJII;
        }
        if ((i4 & 256) != 0) {
            subtitleList = c1372030lhO.LJIIIIZZ;
        }
        if ((i4 & 512) != 0) {
            uIEvent24 = c1372030lhO.LJIIIZ;
        }
        if ((i4 & 1024) != 0) {
            uIEvent21 = c1372030lhO.LJIIJ;
        }
        if ((i4 & 2048) != 0) {
            originalLanguage = c1372030lhO.LJIIJJI;
        }
        if ((i4 & 4096) != 0) {
            changeToMandarinState = c1372030lhO.LJIIL;
        }
        if ((i4 & 8192) != 0) {
            list2 = c1372030lhO.LJIILIIL;
        }
        if ((i4 & 16384) != 0) {
            uIEvent17 = c1372030lhO.LJIILJJIL;
        }
        if ((32768 & i4) != 0) {
            uIEvent16 = c1372030lhO.LJIILL;
        }
        if ((65536 & i4) != 0) {
            uIEvent15 = c1372030lhO.LJIILLIIL;
        }
        if ((131072 & i4) != 0) {
            uIEvent14 = c1372030lhO.LJIIZILJ;
        }
        if ((262144 & i4) != 0) {
            uIEvent22 = c1372030lhO.LJIJ;
        }
        if ((524288 & i4) != 0) {
            uIEvent18 = c1372030lhO.LJIJI;
        }
        if ((1048576 & i4) != 0) {
            chooseType = c1372030lhO.LJIJJ;
        }
        if ((2097152 & i4) != 0) {
            slotsToOriginalLanguage = c1372030lhO.LJIJJLI;
        }
        if ((4194304 & i4) != 0) {
            z5 = c1372030lhO.LJIL;
        }
        if ((8388608 & i4) != 0) {
            z4 = c1372030lhO.LJJ;
        }
        if ((i4 & ViewCompat.MEASURED_STATE_TOO_SMALL) != 0) {
            i5 = c1372030lhO.LJJI;
        }
        c1372030lhO.getClass();
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        Intrinsics.checkNotNullParameter(subtitleWithEmpty, "subtitleWithEmpty");
        Intrinsics.checkNotNullParameter(subtitleList, "subtitleList");
        Intrinsics.checkNotNullParameter(originalLanguage, "originalLanguage");
        Intrinsics.checkNotNullParameter(changeToMandarinState, "changeToMandarinState");
        Intrinsics.checkNotNullParameter(chooseType, "chooseType");
        Intrinsics.checkNotNullParameter(slotsToOriginalLanguage, "slotsToOriginalLanguage");
        boolean z6 = z4;
        int i8 = i5;
        return new C1372030lhO(uIEvent20, uIEvent23, i7, i6, uIEvent19, progressAction, z3, subtitleWithEmpty, subtitleList, uIEvent24, uIEvent21, originalLanguage, changeToMandarinState, list2, uIEvent17, uIEvent16, uIEvent15, uIEvent14, uIEvent22, uIEvent18, chooseType, slotsToOriginalLanguage, z5, z6, i8);
    }
}
