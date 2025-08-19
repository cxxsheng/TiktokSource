package X;

import cn.everphoto.model.EpTemplate;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377920lqt {
    public final Function0<Unit> LIZ;
    public final IEffectNetWorker LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final ArrayList<EpTemplate> LJIIIIZZ;
    public final EpTemplate LJIIIZ;
    public final List<MediaItem> LJIIJ;
    public final List<TextItem> LJIIJJI;
    public final boolean LJIIL;
    public final Function0<Boolean> LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final int LJIILLIIL;
    public final boolean LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1377920lqt)) {
            return false;
        }
        C1377920lqt c1377920lqt = (C1377920lqt) obj;
        return Intrinsics.areEqual(this.LIZ, c1377920lqt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1377920lqt.LIZIZ) && this.LIZJ == c1377920lqt.LIZJ && this.LIZLLL == c1377920lqt.LIZLLL && this.LJ == c1377920lqt.LJ && this.LJFF == c1377920lqt.LJFF && this.LJI == c1377920lqt.LJI && this.LJII == c1377920lqt.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1377920lqt.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1377920lqt.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1377920lqt.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1377920lqt.LJIIJJI) && this.LJIIL == c1377920lqt.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1377920lqt.LJIILIIL) && this.LJIILJJIL == c1377920lqt.LJIILJJIL && this.LJIILL == c1377920lqt.LJIILL && this.LJIILLIIL == c1377920lqt.LJIILLIIL && this.LJIIZILJ == c1377920lqt.LJIIZILJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        ArrayList<EpTemplate> arrayList = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        EpTemplate epTemplate = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (epTemplate == null ? 0 : epTemplate.hashCode())) * 31;
        List<MediaItem> list = this.LJIIJ;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<TextItem> list2 = this.LJIIJJI;
        return ((((((((((((iHashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + this.LJIILIIL.hashCode()) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + this.LJIILLIIL) * 31) + (this.LJIIZILJ ? 1231 : 1237);
    }

    public final String toString() {
        return "CutSameConfig(initOneKeySDK=" + this.LIZ + ", effectNetworkWorker=" + this.LIZIZ + ", withTemplatePanel=" + this.LIZJ + ", withMaterialPanel=" + this.LIZLLL + ", withNoneTemplate=" + this.LJ + ", withLegalHint=" + this.LJFF + ", templateWithClickEdit=" + this.LJI + ", withBubble=" + this.LJII + ", extraTemplateList=" + this.LJIIIIZZ + ", savedTemplate=" + this.LJIIIZ + ", savedMediaItems=" + this.LJIIJ + ", savedTextItems=" + this.LJIIJJI + ", enablePreDownload=" + this.LJIIL + ", isWifiConnected=" + this.LJIILIIL + ", banTextEdit=" + this.LJIILJJIL + ", templateWithNewUi=" + this.LJIILL + ", bottomBarSceneHeight=" + this.LJIILLIIL + ", isHideTextEditBtn=" + this.LJIIZILJ + ')';
    }

    public C1377920lqt(Function0 initOneKeySDK, C19785612Mp effectNetworkWorker, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, ArrayList arrayList, EpTemplate epTemplate, List list, List list2, Function0 isWifiConnected, boolean z6, boolean z7, int i, boolean z8) {
        Intrinsics.checkNotNullParameter(initOneKeySDK, "initOneKeySDK");
        Intrinsics.checkNotNullParameter(effectNetworkWorker, "effectNetworkWorker");
        Intrinsics.checkNotNullParameter(isWifiConnected, "isWifiConnected");
        this.LIZ = initOneKeySDK;
        this.LIZIZ = effectNetworkWorker;
        this.LIZJ = z;
        this.LIZLLL = true;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = z5;
        this.LJIIIIZZ = arrayList;
        this.LJIIIZ = epTemplate;
        this.LJIIJ = list;
        this.LJIIJJI = list2;
        this.LJIIL = true;
        this.LJIILIIL = isWifiConnected;
        this.LJIILJJIL = z6;
        this.LJIILL = z7;
        this.LJIILLIIL = i;
        this.LJIIZILJ = z8;
    }
}
