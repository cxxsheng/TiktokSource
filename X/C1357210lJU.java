package X;

import Y.ACallableS14S0210000_29;
import Y.AOSubscribeS370S0200000_29;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.tools.repository.internal.list.AbstractCukaieListRepository;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357210lJU extends AbstractCukaieListRepository<EffectCategoryResponse, C1354640lFL> implements InterfaceC1354390lEw {
    public final InterfaceC1357350lJi LIZLLL;
    public final InterfaceC1357230lJW LJ;

    @Override // X.InterfaceC1354230lEg
    public final Observable<C1354640lFL> LIZJ(Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Observable<C1354640lFL> observableSwitchIfEmpty = Observable.create(new AOSubscribeS370S0200000_29(this, effect, 5)).subscribeOn(Schedulers.io()).switchIfEmpty(Observable.defer(new ACallableS14S0210000_29(this, effect, z, 1)));
        Intrinsics.checkNotNullExpressionValue(observableSwitchIfEmpty, "switchIfEmpty(...)");
        return observableSwitchIfEmpty;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1357210lJU(InterfaceC413950G4w listMetaFetcher, C1354800lFb panelFetcher, C416230GDq listIterableSource, C1357290lJc stateFetcher, C1357600lK7 downloader, C1357400lJn fileService) {
        super(listMetaFetcher, panelFetcher, listIterableSource, stateFetcher);
        Intrinsics.checkNotNullParameter(listMetaFetcher, "listMetaFetcher");
        Intrinsics.checkNotNullParameter(panelFetcher, "panelFetcher");
        Intrinsics.checkNotNullParameter(listIterableSource, "listIterableSource");
        Intrinsics.checkNotNullParameter(stateFetcher, "stateFetcher");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        Intrinsics.checkNotNullParameter(fileService, "fileService");
        this.LIZLLL = downloader;
        this.LJ = fileService;
    }
}
