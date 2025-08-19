package X;

import Y.AFunctionS441S0100000_7;
import com.bytedance.jedi.model.cache.AbstractCache;
import com.bytedance.jedi.model.cache.ICache;
import com.bytedance.jedi.model.traceable.ITracePoint;
import com.bytedance.jedi.model.traceable.TraceableObservedImpl;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dj2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351210Dj2<K, V> extends AbstractC351290DjA<K, V> implements InterfaceC350890DiW<Pair<? extends K, ? extends V>>, InterfaceC350910DiY<Pair<? extends K, ? extends V>> {
    public final /* synthetic */ TraceableObservedImpl<K, V> LIZIZ;
    public final /* synthetic */ C350930Dia<K, V> LIZJ;

    @Override // X.InterfaceC350890DiW
    public final void LIZ(InterfaceC350920DiZ<Pair<K, V>> traceable) {
        Intrinsics.checkNotNullParameter(traceable, "traceable");
        this.LIZIZ.LIZ(traceable);
    }

    @Override // X.InterfaceC350910DiY
    public final void LIZIZ(InterfaceC350920DiZ<Pair<K, V>> traceable) {
        Intrinsics.checkNotNullParameter(traceable, "traceable");
        this.LIZJ.LIZIZ(traceable);
    }

    @Override // X.InterfaceC350890DiW
    public final Observable<InterfaceC350920DiZ<Pair<K, V>>> LIZLLL() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC351220Dj3
    public final Observable<List<Pair<K, V>>> LJFF() {
        ITracePoint<Pair<K, V>> iTracePointLIZJ = LIZJ();
        Intrinsics.checkNotNull(iTracePointLIZJ, "null cannot be cast to non-null type com.bytedance.jedi.model.cache.ICache<K of com.bytedance.jedi.model.cache.ICacheKt.toInheritance, V of com.bytedance.jedi.model.cache.ICacheKt.toInheritance>");
        return ((ICache) iTracePointLIZJ).getAll();
    }

    @Override // X.InterfaceC351220Dj3
    public final Observable<C0D8K<V>> request(K k) {
        ITracePoint<Pair<K, V>> iTracePointLIZJ = LIZJ();
        Intrinsics.checkNotNull(iTracePointLIZJ, "null cannot be cast to non-null type com.bytedance.jedi.model.cache.ICache<K of com.bytedance.jedi.model.cache.ICacheKt.toInheritance, V of com.bytedance.jedi.model.cache.ICacheKt.toInheritance>");
        return ((ICache) iTracePointLIZJ).get(k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C351210Dj2(AbstractCache inheritance) {
        super(inheritance);
        Intrinsics.checkNotNullParameter(inheritance, "inheritance");
        this.LIZIZ = new TraceableObservedImpl<>(inheritance);
        this.LIZJ = new C350930Dia<>(inheritance);
    }

    @Override // X.InterfaceC351220Dj3
    public final Observable LJ(InterfaceC351220Dj3... exclude) {
        Intrinsics.checkNotNullParameter(exclude, "exclude");
        Observable<InterfaceC350920DiZ<Pair<K, V>>> observableLIZLLL = LIZLLL();
        final ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(exclude, (InterfaceC351220Dj3<?, ?>[]) 505);
        Observable<R> map = observableLIZLLL.filter(new Predicate() { // from class: X.0Dj4
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                Function1 tmp0 = aLambdaS891S0100000_7;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                return ((Boolean) tmp0.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(317), 28));
        Intrinsics.checkNotNullExpressionValue(map, "K, V>(inheritance: ICach…    .map { it.payload() }");
        Observable observableObserveOn = AbstractC351290DjA.LJI(map).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "K, V>(inheritance: ICach…dSchedulers.mainThread())");
        return observableObserveOn;
    }
}
