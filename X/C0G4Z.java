package X;

import Y.AOSubscribeS361S0200000_9;
import Y.AOSubscribeS762S0100000_9;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.ss.android.ugc.aweme.sticker.repository.params.StickerPanelInfoFetcherRequest;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G4Z, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G4Z extends AbstractFetcher<Unit, PanelInfoModel, StickerPanelInfoFetcherRequest, PanelInfoModel> {
    public final String LIZ;
    public final C0GDR LIZIZ;
    public final Function0<List<EffectCategoryModel>> LIZJ;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertKeyActual(Object req) {
        Intrinsics.checkNotNullParameter(req, "req");
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable<PanelInfoModel> requestActual(StickerPanelInfoFetcherRequest stickerPanelInfoFetcherRequest) {
        StickerPanelInfoFetcherRequest req = stickerPanelInfoFetcherRequest;
        Intrinsics.checkNotNullParameter(req, "req");
        List<EffectCategoryModel> listInvoke = this.LIZJ.invoke();
        if (listInvoke != null && !listInvoke.isEmpty()) {
            Observable<PanelInfoModel> observableCreate = Observable.create(new AOSubscribeS762S0100000_9(listInvoke, 24));
            Intrinsics.checkNotNull(observableCreate);
            return observableCreate;
        }
        Observable<PanelInfoModel> observableCreate2 = Observable.create(new AOSubscribeS361S0200000_9(this, req, 7));
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        return observableCreate2;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertValActual(Object req, Object resp) {
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(resp, "resp");
        return resp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0G4Z(String panel, C0GDR effectPlatform, Function0<? extends List<? extends EffectCategoryModel>> fetchCategories) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(fetchCategories, "fetchCategories");
        this.LIZ = panel;
        this.LIZIZ = effectPlatform;
        this.LIZJ = fetchCategories;
    }
}
