package X;

import Y.ACallableS124S0200000_29;
import Y.AOSubscribeS370S0200000_29;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357270lJa implements InterfaceC1354160lEZ {
    public final InterfaceC416200GDn LIZ;
    public final InterfaceC1357330lJg LIZIZ;
    public final InterfaceC1357250lJY LIZJ;

    @Override // X.InterfaceC1354160lEZ
    public final Observable<C1354610lFI> LIZJ(InfoStickerEffect sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Observable<C1354610lFI> observableSwitchIfEmpty = Observable.create(new AOSubscribeS370S0200000_29(this, sticker, 8)).subscribeOn(Schedulers.io()).switchIfEmpty(Observable.defer(new ACallableS124S0200000_29(this, sticker, 8)));
        Intrinsics.checkNotNullExpressionValue(observableSwitchIfEmpty, "switchIfEmpty(...)");
        return observableSwitchIfEmpty;
    }

    @Override // X.InterfaceC1354160lEZ
    public final ICukaieRawDataFixedIterator<InfoStickerEffect, InfoStickerListModel> LIZ(String creationId, String imageUri, String query) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(query, "query");
        return this.LIZ.LIZ(creationId, imageUri, query);
    }

    @Override // X.InterfaceC1354160lEZ
    public final ICukaieRawDataFixedIterator<InfoStickerEffect, InfoStickerListModel> LIZIZ(int i, String creationId, String imageUri) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        return this.LIZ.LIZIZ(i, creationId, imageUri);
    }

    public C1357270lJa(C416190GDm dataSource, C1357310lJe stateFetcher, C1357580lK5 downloader, C1358000lKl fileService) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(stateFetcher, "stateFetcher");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        Intrinsics.checkNotNullParameter(fileService, "fileService");
        this.LIZ = dataSource;
        this.LIZIZ = downloader;
        this.LIZJ = fileService;
    }
}
