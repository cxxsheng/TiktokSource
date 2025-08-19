package X;

import Y.ACallableS124S0200000_29;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357290lJc extends SimpleFetcher<List<? extends Effect>, List<? extends CommonDataState>> {
    public final InterfaceC1357230lJW LIZ;
    public final InterfaceC1357350lJi LIZIZ;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Object obj) {
        List req = (List) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        Observable observableFromCallable = Observable.fromCallable(new ACallableS124S0200000_29(req, this, 3));
        Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
        return observableFromCallable;
    }

    public C1357290lJc(C1357400lJn filterService, C1357600lK7 downloader) {
        Intrinsics.checkNotNullParameter(filterService, "filterService");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        this.LIZ = filterService;
        this.LIZIZ = downloader;
    }
}
