package X;

import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Observable;
import java.util.List;

/* renamed from: X.0lEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1354200lEd {
    Observable<C1368740lc5<EffectCategoryModel, InfoStickerEffect>> LIZ(C1354760lFX c1354760lFX);

    ICukaieRawDataFixedIterator<InfoStickerEffect, CategoryEffectModel> LIZIZ(C1354750lFW c1354750lFW);

    Observable<C1354630lFK> LIZJ(InfoStickerEffect infoStickerEffect);

    Observable<List<AbstractC1354770lFY>> LIZLLL();

    EffectCategoryModel LJ(String str);
}
