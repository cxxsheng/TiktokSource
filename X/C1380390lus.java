package X;

import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.sticker.CustomStickerList;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.PanelStatus;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lus, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380390lus {
    public final UIEvent<PanelStatus> LIZ;
    public final UIEvent<Pair<Boolean, Boolean>> LIZIZ;
    public final UIEvent<Integer> LIZJ;
    public final UIEvent<Boolean> LIZLLL;
    public final UIEvent<Pair<List<C1379050lsi>, Integer>> LJ;
    public final UIEvent<Boolean> LJFF;
    public final UIEvent<Boolean> LJI;
    public final UIEvent<C777050UTk> LJII;
    public final UIEvent<ArrayList<InfoStickerItem>> LJIIIIZZ;
    public final UIEvent<C1380240lud> LJIIIZ;
    public final UIEvent<Boolean> LJIIJ;
    public final UIEvent<CustomStickerList> LJIIJJI;

    public C1380390lus() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1380390lus)) {
            return false;
        }
        C1380390lus c1380390lus = (C1380390lus) obj;
        return Intrinsics.areEqual(this.LIZ, c1380390lus.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1380390lus.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1380390lus.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1380390lus.LIZLLL) && Intrinsics.areEqual(this.LJ, c1380390lus.LJ) && Intrinsics.areEqual(this.LJFF, c1380390lus.LJFF) && Intrinsics.areEqual(this.LJI, c1380390lus.LJI) && Intrinsics.areEqual(this.LJII, c1380390lus.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1380390lus.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1380390lus.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1380390lus.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1380390lus.LJIIJJI);
    }

    public final int hashCode() {
        UIEvent<PanelStatus> uIEvent = this.LIZ;
        int iHashCode = (uIEvent == null ? 0 : uIEvent.hashCode()) * 31;
        UIEvent<Pair<Boolean, Boolean>> uIEvent2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Integer> uIEvent3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31;
        UIEvent<Boolean> uIEvent4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (uIEvent4 == null ? 0 : uIEvent4.hashCode())) * 31;
        UIEvent<Pair<List<C1379050lsi>, Integer>> uIEvent5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (uIEvent5 == null ? 0 : uIEvent5.hashCode())) * 31;
        UIEvent<Boolean> uIEvent6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (uIEvent6 == null ? 0 : uIEvent6.hashCode())) * 31;
        UIEvent<Boolean> uIEvent7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (uIEvent7 == null ? 0 : uIEvent7.hashCode())) * 31;
        UIEvent<C777050UTk> uIEvent8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (uIEvent8 == null ? 0 : uIEvent8.hashCode())) * 31;
        UIEvent<ArrayList<InfoStickerItem>> uIEvent9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (uIEvent9 == null ? 0 : uIEvent9.hashCode())) * 31;
        UIEvent<C1380240lud> uIEvent10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (uIEvent10 == null ? 0 : uIEvent10.hashCode())) * 31;
        UIEvent<Boolean> uIEvent11 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (uIEvent11 == null ? 0 : uIEvent11.hashCode())) * 31;
        UIEvent<CustomStickerList> uIEvent12 = this.LJIIJJI;
        return iHashCode11 + (uIEvent12 != null ? uIEvent12.hashCode() : 0);
    }

    public final String toString() {
        return "StickerPanelStates(panelStatus=" + this.LIZ + ", showState=" + this.LIZIZ + ", selectPageIndex=" + this.LIZJ + ", showLoading=" + this.LIZLLL + ", updateViewPager=" + this.LJ + ", searchListFooterShow=" + this.LJFF + ", searchListHeaderShow=" + this.LJI + ", searchStickerUpdateModel=" + this.LJII + ", lruStickers=" + this.LJIIIIZZ + ", updateStickerListStateEvent=" + this.LJIIIZ + ", showSearchPanel=" + this.LJIIJ + ", updateCustomStickerList=" + this.LJIIJJI + ')';
    }

    public /* synthetic */ C1380390lus(int i) {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1380390lus(UIEvent<PanelStatus> uIEvent, UIEvent<Pair<Boolean, Boolean>> uIEvent2, UIEvent<Integer> uIEvent3, UIEvent<Boolean> uIEvent4, UIEvent<Pair<List<C1379050lsi>, Integer>> uIEvent5, UIEvent<Boolean> uIEvent6, UIEvent<Boolean> uIEvent7, UIEvent<C777050UTk> uIEvent8, UIEvent<ArrayList<InfoStickerItem>> uIEvent9, UIEvent<C1380240lud> uIEvent10, UIEvent<Boolean> uIEvent11, UIEvent<CustomStickerList> uIEvent12) {
        this.LIZ = uIEvent;
        this.LIZIZ = uIEvent2;
        this.LIZJ = uIEvent3;
        this.LIZLLL = uIEvent4;
        this.LJ = uIEvent5;
        this.LJFF = uIEvent6;
        this.LJI = uIEvent7;
        this.LJII = uIEvent8;
        this.LJIIIIZZ = uIEvent9;
        this.LJIIIZ = uIEvent10;
        this.LJIIJ = uIEvent11;
        this.LJIIJJI = uIEvent12;
    }

    public static C1380390lus LIZ(C1380390lus c1380390lus, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, UIEvent uIEvent5, UIEvent uIEvent6, UIEvent uIEvent7, UIEvent uIEvent8, UIEvent uIEvent9, UIEvent uIEvent10, UIEvent uIEvent11, int i) {
        UIEvent<ArrayList<InfoStickerItem>> uIEvent12;
        UIEvent uIEvent13 = uIEvent11;
        UIEvent uIEvent14 = uIEvent10;
        UIEvent uIEvent15 = uIEvent9;
        UIEvent uIEvent16 = uIEvent8;
        UIEvent uIEvent17 = uIEvent7;
        UIEvent uIEvent18 = uIEvent6;
        UIEvent uIEvent19 = uIEvent5;
        UIEvent uIEvent20 = uIEvent4;
        UIEvent uIEvent21 = uIEvent3;
        UIEvent uIEvent22 = uIEvent2;
        UIEvent uIEvent23 = uIEvent;
        if ((i & 1) != 0) {
            uIEvent23 = c1380390lus.LIZ;
        }
        if ((i & 2) != 0) {
            uIEvent22 = c1380390lus.LIZIZ;
        }
        if ((i & 4) != 0) {
            uIEvent21 = c1380390lus.LIZJ;
        }
        if ((i & 8) != 0) {
            uIEvent20 = c1380390lus.LIZLLL;
        }
        if ((i & 16) != 0) {
            uIEvent19 = c1380390lus.LJ;
        }
        if ((i & 32) != 0) {
            uIEvent18 = c1380390lus.LJFF;
        }
        if ((i & 64) != 0) {
            uIEvent17 = c1380390lus.LJI;
        }
        if ((i & 128) != 0) {
            uIEvent16 = c1380390lus.LJII;
        }
        if ((i & 256) != 0) {
            uIEvent12 = c1380390lus.LJIIIIZZ;
        } else {
            uIEvent12 = null;
        }
        if ((i & 512) != 0) {
            uIEvent15 = c1380390lus.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            uIEvent14 = c1380390lus.LJIIJ;
        }
        if ((i & 2048) != 0) {
            uIEvent13 = c1380390lus.LJIIJJI;
        }
        c1380390lus.getClass();
        return new C1380390lus(uIEvent23, uIEvent22, uIEvent21, uIEvent20, uIEvent19, uIEvent18, uIEvent17, uIEvent16, uIEvent12, uIEvent15, uIEvent14, uIEvent13);
    }
}
