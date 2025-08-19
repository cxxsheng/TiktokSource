package X;

import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.tools.infosticker.view.api.StickerViewEventType;
import com.ss.android.ugc.tools.infosticker.view.api.StickerViewLoadState;
import com.ss.android.ugc.tools.infosticker.view.api.StickerViewPageType;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lNI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359570lNI {
    public final StickerViewEventType LIZ;
    public final StickerViewPageType LIZIZ;
    public final List<InfoStickerEffect> LIZJ;
    public final List<ProviderEffect> LIZLLL;
    public final List<InfoStickerEffect> LJ;
    public final int LJFF;
    public final EffectCategoryModel LJI;
    public final Integer LJII;
    public final CommonDataState LJIIIIZZ;
    public final String LJIIIZ;
    public final EffectCategoryModel LJIIJ;
    public final int LJIIJJI;
    public final List<Pair<InfoStickerEffect, Integer>> LJIIL;
    public final StickerViewLoadState LJIILIIL;

    public C1359570lNI() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1359570lNI)) {
            return false;
        }
        C1359570lNI c1359570lNI = (C1359570lNI) obj;
        return this.LIZ == c1359570lNI.LIZ && this.LIZIZ == c1359570lNI.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1359570lNI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1359570lNI.LIZLLL) && Intrinsics.areEqual(this.LJ, c1359570lNI.LJ) && this.LJFF == c1359570lNI.LJFF && Intrinsics.areEqual(this.LJI, c1359570lNI.LJI) && Intrinsics.areEqual(this.LJII, c1359570lNI.LJII) && this.LJIIIIZZ == c1359570lNI.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1359570lNI.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1359570lNI.LJIIJ) && this.LJIIJJI == c1359570lNI.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1359570lNI.LJIIL) && this.LJIILIIL == c1359570lNI.LJIILIIL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        StickerViewPageType stickerViewPageType = this.LIZIZ;
        int iHashCode2 = (iHashCode + (stickerViewPageType == null ? 0 : stickerViewPageType.hashCode())) * 31;
        List<InfoStickerEffect> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<ProviderEffect> list2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<InfoStickerEffect> list3 = this.LJ;
        int iHashCode5 = (((iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.LJFF) * 31;
        EffectCategoryModel effectCategoryModel = this.LJI;
        int iHashCode6 = (iHashCode5 + (effectCategoryModel == null ? 0 : effectCategoryModel.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        CommonDataState commonDataState = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (commonDataState == null ? 0 : commonDataState.hashCode())) * 31;
        String str = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        EffectCategoryModel effectCategoryModel2 = this.LJIIJ;
        int iHashCode10 = (((iHashCode9 + (effectCategoryModel2 == null ? 0 : effectCategoryModel2.hashCode())) * 31) + this.LJIIJJI) * 31;
        List<Pair<InfoStickerEffect, Integer>> list4 = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (list4 == null ? 0 : list4.hashCode())) * 31;
        StickerViewLoadState stickerViewLoadState = this.LJIILIIL;
        return iHashCode11 + (stickerViewLoadState != null ? stickerViewLoadState.hashCode() : 0);
    }

    public final String toString() {
        return "StickerNewViewEvent(eventType=" + this.LIZ + ", pageType=" + this.LIZIZ + ", effects=" + this.LIZJ + ", providerEffects=" + this.LIZLLL + ", infoStickerEffects=" + this.LJ + ", firstVisibleEffectPosition=" + this.LJFF + ", category=" + this.LJI + ", stickerPosition=" + this.LJII + ", stickerState=" + this.LJIIIIZZ + ", providerKeyWord=" + this.LJIIIZ + ", tabCategory=" + this.LJIIJ + ", tabIndex=" + this.LJIIJJI + ", effectAndPositionList=" + this.LJIIL + ", stickerViewLoadState=" + this.LJIILIIL + ')';
    }

    public C1359570lNI(StickerViewEventType eventType, StickerViewPageType stickerViewPageType, List list, List list2, List list3, int i, EffectCategoryModel effectCategoryModel, Integer num, CommonDataState commonDataState, String str, EffectCategoryModel effectCategoryModel2, int i2, List list4, StickerViewLoadState stickerViewLoadState, int i3) {
        List list5 = list;
        List list6 = list2;
        List list7 = list3;
        int i4 = i;
        EffectCategoryModel effectCategoryModel3 = effectCategoryModel;
        Integer num2 = num;
        CommonDataState commonDataState2 = commonDataState;
        String str2 = str;
        EffectCategoryModel effectCategoryModel4 = effectCategoryModel2;
        List list8 = list4;
        StickerViewPageType stickerViewPageType2 = (i3 & 2) != 0 ? null : stickerViewPageType;
        list5 = (i3 & 4) != 0 ? null : list5;
        list6 = (i3 & 8) != 0 ? null : list6;
        list7 = (i3 & 16) != 0 ? null : list7;
        i4 = (i3 & 32) != 0 ? 0 : i4;
        effectCategoryModel3 = (i3 & 64) != 0 ? null : effectCategoryModel3;
        num2 = (i3 & 128) != 0 ? null : num2;
        commonDataState2 = (i3 & 256) != 0 ? null : commonDataState2;
        str2 = (i3 & 512) != 0 ? null : str2;
        effectCategoryModel4 = (i3 & 1024) != 0 ? null : effectCategoryModel4;
        int i5 = (i3 & 2048) == 0 ? i2 : 0;
        list8 = (i3 & 4096) != 0 ? null : list8;
        StickerViewLoadState stickerViewLoadState2 = (i3 & 8192) == 0 ? stickerViewLoadState : null;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
        this.LIZIZ = stickerViewPageType2;
        this.LIZJ = list5;
        this.LIZLLL = list6;
        this.LJ = list7;
        this.LJFF = i4;
        this.LJI = effectCategoryModel3;
        this.LJII = num2;
        this.LJIIIIZZ = commonDataState2;
        this.LJIIIZ = str2;
        this.LJIIJ = effectCategoryModel4;
        this.LJIIJJI = i5;
        this.LJIIL = list8;
        this.LJIILIIL = stickerViewLoadState2;
    }
}
