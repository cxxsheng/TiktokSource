package X;

import Y.AFunctionS443S0100000_9;
import Y.AOSubscribeS361S0200000_9;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413860G4n extends AbstractFetcher<Unit, CategoryPageModel, C413880G4p, CategoryPageModel> {
    public final String LIZ;
    public final C0GDR LIZIZ;
    public final Lazy<InterfaceC414560G7f> LIZJ;
    public final Lazy<InterfaceC413960G4x> LIZLLL;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertKeyActual(Object req) {
        Intrinsics.checkNotNullParameter(req, "req");
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable<CategoryPageModel> requestActual(C413880G4p c413880G4p) {
        InterfaceC413460G2z interfaceC413460G2zLJ;
        C413880G4p req = c413880G4p;
        Intrinsics.checkNotNullParameter(req, "req");
        ICustomStickerCategory iCustomStickerCategory = this.LIZLLL.getValue().LIZLLL().get(req.LIZ);
        if (iCustomStickerCategory != null && (interfaceC413460G2zLJ = iCustomStickerCategory.LJ()) != null) {
            Observable map = interfaceC413460G2zLJ.LIZLLL(req).map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(412), 10));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }
        Observable<CategoryPageModel> observableCreate = Observable.create(new AOSubscribeS361S0200000_9(this, req, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertValActual(Object req, Object resp) {
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(resp, "resp");
        return resp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C413860G4n(String panel, C0GDR effectPlatform, Lazy<? extends InterfaceC414560G7f> preProcessor, Lazy<? extends InterfaceC413960G4x> postProcessor) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(preProcessor, "preProcessor");
        Intrinsics.checkNotNullParameter(postProcessor, "postProcessor");
        this.LIZ = panel;
        this.LIZIZ = effectPlatform;
        this.LIZJ = preProcessor;
        this.LIZLLL = postProcessor;
    }
}
