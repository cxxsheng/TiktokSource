package X;

import Y.AOSubscribeS361S0200000_9;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G2k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413310G2k extends SimpleFetcher<List<? extends String>, EffectListResponse> {
    public final InterfaceC700130RRo LIZ;
    public final C408280Fst LIZIZ;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Object obj) {
        List req = (List) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        Observable observableCreate = Observable.create(new AOSubscribeS361S0200000_9(this, req, 4));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public C413310G2k(InterfaceC700130RRo stickerDataManager, C408280Fst categoryExtStickerFetcherConfig) {
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(categoryExtStickerFetcherConfig, "categoryExtStickerFetcherConfig");
        this.LIZ = stickerDataManager;
        this.LIZIZ = categoryExtStickerFetcherConfig;
    }
}
