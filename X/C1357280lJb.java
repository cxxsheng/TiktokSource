package X;

import Y.ACallableS124S0200000_29;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357280lJb extends SimpleFetcher<List<? extends InfoStickerEffect>, List<? extends C1355610lGu>> {
    public final InterfaceC1357220lJV LIZ;
    public final InterfaceC1357340lJh LIZIZ;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Object obj) {
        List req = (List) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        Observable observableFromCallable = Observable.fromCallable(new ACallableS124S0200000_29(req, this, 5));
        Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
        return observableFromCallable;
    }

    public C1357280lJb(C1357980lKj fileService, C1357570lK4 downloader) {
        Intrinsics.checkNotNullParameter(fileService, "fileService");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        this.LIZ = fileService;
        this.LIZIZ = downloader;
    }
}
