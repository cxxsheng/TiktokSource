package X;

import Y.ACallableS124S0200000_29;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357310lJe extends SimpleFetcher<List<? extends InfoStickerEffect>, List<? extends C1355600lGt>> {
    public final InterfaceC1357250lJY LIZ;
    public final InterfaceC1357330lJg LIZIZ;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Object obj) {
        List req = (List) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        Observable observableFromCallable = Observable.fromCallable(new ACallableS124S0200000_29(req, this, 9));
        Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
        return observableFromCallable;
    }

    public C1357310lJe(C1358000lKl fileService, C1357580lK5 downloader) {
        Intrinsics.checkNotNullParameter(fileService, "fileService");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        this.LIZ = fileService;
        this.LIZIZ = downloader;
    }
}
