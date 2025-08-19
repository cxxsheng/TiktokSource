package X;

import Y.ACallableS124S0200000_29;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357300lJd extends SimpleFetcher<List<? extends ProviderEffect>, List<? extends C1355590lGs>> {
    public final InterfaceC1357320lJf LIZ;
    public final InterfaceC1357240lJX LIZIZ;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Object obj) {
        List req = (List) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        Observable observableFromCallable = Observable.fromCallable(new ACallableS124S0200000_29(req, this, 7));
        Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
        return observableFromCallable;
    }

    public C1357300lJd(C1357590lK6 downloader, C1357990lKk fileService) {
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        Intrinsics.checkNotNullParameter(fileService, "fileService");
        this.LIZ = downloader;
        this.LIZIZ = fileService;
    }
}
