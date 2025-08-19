package X;

import Y.ACallableS124S0200000_29;
import Y.AOSubscribeS370S0200000_29;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffectModel;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357260lJZ implements InterfaceC1354150lEY {
    public final InterfaceC416220GDp LIZ;
    public final InterfaceC1357320lJf LIZIZ;
    public final InterfaceC1357240lJX LIZJ;

    @Override // X.InterfaceC1354150lEY
    public final ICukaieRawDataFixedIterator<ProviderEffect, ProviderEffectModel> LIZJ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC1354150lEY
    public final ICukaieRawDataFixedIterator<ProviderEffect, ProviderEffectModel> LIZ(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return this.LIZ.search(query);
    }

    @Override // X.InterfaceC1354150lEY
    public final Observable<C1354620lFJ> LIZIZ(ProviderEffect sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Observable<C1354620lFJ> observableSwitchIfEmpty = Observable.create(new AOSubscribeS370S0200000_29(this, sticker, 7)).subscribeOn(Schedulers.io()).switchIfEmpty(Observable.defer(new ACallableS124S0200000_29(this, sticker, 6)));
        Intrinsics.checkNotNullExpressionValue(observableSwitchIfEmpty, "switchIfEmpty(...)");
        return observableSwitchIfEmpty;
    }

    public C1357260lJZ(C416210GDo dataSource, C1357300lJd stateFetcher, C1357590lK6 downloader, C1357990lKk fileService) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(stateFetcher, "stateFetcher");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        Intrinsics.checkNotNullParameter(fileService, "fileService");
        this.LIZ = dataSource;
        this.LIZIZ = downloader;
        this.LIZJ = fileService;
    }
}
