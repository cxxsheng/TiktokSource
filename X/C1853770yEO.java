package X;

import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yEO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853770yEO implements InterfaceC2397151Ily<Object, Object> {
    public final List<InterfaceC2397151Ily<?, ?>> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1853770yEO(List<? extends InterfaceC2397151Ily<?, ?>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
    }

    @Override // X.InterfaceC2397151Ily
    public final Observable<Object> LIZ(Object input, final C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        List<InterfaceC2397151Ily<?, ?>> list = this.LIZ;
        Observable<Object> observableJust = Observable.just(input);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            final InterfaceC2397151Ily interfaceC2397151Ily = (InterfaceC2397151Ily) it.next();
            observableJust = observableJust.flatMap(new Function() { // from class: X.0yEP
                @Override // io.reactivex.functions.Function
                public final Object apply(Object it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    InterfaceC2397151Ily<?, ?> interfaceC2397151Ily2 = interfaceC2397151Ily;
                    Intrinsics.checkNotNull(interfaceC2397151Ily2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.PipeLine<kotlin.Any, kotlin.Any>");
                    return interfaceC2397151Ily2.LIZ(it2, shareContext);
                }
            });
        }
        Intrinsics.checkNotNullExpressionValue(observableJust, "fold(...)");
        return observableJust;
    }
}
