package X;

import Y.AOSubscribeS361S0200000_9;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413980G4z extends SimpleFetcher<C0G50, FetchFavoriteListResponse> {
    public final String LIZ;
    public final C0GDR LIZIZ;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Object obj) {
        C0G50 req = (C0G50) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        Observable observableCreate = Observable.create(new AOSubscribeS361S0200000_9(this, req, 3));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public C413980G4z(C0GDR effectPlatform, String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        this.LIZ = panel;
        this.LIZIZ = effectPlatform;
    }
}
