package X;

import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import io.reactivex.Observable;

/* renamed from: X.0lEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1354230lEg<CATEGORY, DOWNLOAD_EVENT> {
    ICukaieRawDataFixedIterator<Effect, CategoryEffectModel> LIZIZ(C1354750lFW c1354750lFW);

    Observable<DOWNLOAD_EVENT> LIZJ(Effect effect, boolean z);
}
