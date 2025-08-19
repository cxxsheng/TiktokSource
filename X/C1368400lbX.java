package X;

import Y.ACallableS124S0200000_29;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368400lbX extends SimpleFetcher<List<? extends C1368780lc9>, List<? extends C1368230lbG>> implements InterfaceC1368490lbg {
    public final InterfaceC1368380lbV LIZ;
    public final InterfaceC1368470lbe LIZIZ;
    public final InterfaceC1368480lbf LIZJ;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Object obj) {
        List req = (List) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        Observable observableFromCallable = Observable.fromCallable(new ACallableS124S0200000_29(req, this, 0));
        Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
        return observableFromCallable;
    }

    public C1368400lbX(C1368420lbZ filterDownloader, InterfaceC1368480lbf filterFiler) {
        C1368370lbU localFilterManager = C1368360lbT.LIZ;
        Intrinsics.checkNotNullParameter(localFilterManager, "localFilterManager");
        Intrinsics.checkNotNullParameter(filterDownloader, "filterDownloader");
        Intrinsics.checkNotNullParameter(filterFiler, "filterFiler");
        this.LIZ = localFilterManager;
        this.LIZIZ = filterDownloader;
        this.LIZJ = filterFiler;
    }
}
