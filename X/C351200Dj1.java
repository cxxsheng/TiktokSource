package X;

import Y.AFunctionS441S0100000_7;
import com.bytedance.jedi.model.cache.AbstractListCache;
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

/* renamed from: X.0Dj1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351200Dj1<K, V> extends AbstractC351290DjA<K, List<? extends V>> implements InterfaceC350890DiW<Pair<? extends K, ? extends List<? extends V>>>, InterfaceC350910DiY<Pair<? extends K, ? extends List<? extends V>>> {
    public final /* synthetic */ TraceableObservedImpl<K, List<V>> LIZIZ;
    public final /* synthetic */ C350930Dia<K, List<V>> LIZJ;

    @Override // X.InterfaceC350890DiW
    public final void LIZ(InterfaceC350920DiZ<Pair<K, List<V>>> traceable) {
        Intrinsics.checkNotNullParameter(traceable, "traceable");
        this.LIZIZ.LIZ(traceable);
    }

    @Override // X.InterfaceC350910DiY
    public final void LIZIZ(InterfaceC350920DiZ<Pair<K, List<V>>> traceable) {
        Intrinsics.checkNotNullParameter(traceable, "traceable");
        this.LIZJ.LIZIZ(traceable);
    }

    @Override // X.InterfaceC350890DiW
    public final Observable<InterfaceC350920DiZ<Pair<K, List<V>>>> LIZLLL() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC351220Dj3
    public final Observable<List<Pair<K, List<V>>>> LJFF() {
        ITracePoint<Pair<K, V>> iTracePointLIZJ = LIZJ();
        Intrinsics.checkNotNull(iTracePointLIZJ, "null cannot be cast to non-null type com.bytedance.jedi.model.cache.IListCache<K of com.bytedance.jedi.model.cache.IListCacheKt.toInheritance, V of com.bytedance.jedi.model.cache.IListCacheKt.toInheritance>");
        return ((InterfaceC350960Did) iTracePointLIZJ).getAll();
    }

    @Override // X.InterfaceC351220Dj3
    public final Observable<C0D8K<List<V>>> request(K k) {
        ITracePoint<Pair<K, V>> iTracePointLIZJ = LIZJ();
        Intrinsics.checkNotNull(iTracePointLIZJ, "null cannot be cast to non-null type com.bytedance.jedi.model.cache.IListCache<K of com.bytedance.jedi.model.cache.IListCacheKt.toInheritance, V of com.bytedance.jedi.model.cache.IListCacheKt.toInheritance>");
        return ((InterfaceC350960Did) iTracePointLIZJ).get(k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C351200Dj1(AbstractListCache inheritance) {
        super(inheritance);
        Intrinsics.checkNotNullParameter(inheritance, "inheritance");
        this.LIZIZ = new TraceableObservedImpl<>(inheritance);
        this.LIZJ = new C350930Dia<>(inheritance);
    }

    @Override // X.InterfaceC351220Dj3
    public final Observable LJ(InterfaceC351220Dj3... exclude) {
        Intrinsics.checkNotNullParameter(exclude, "exclude");
        Observable<InterfaceC350920DiZ<Pair<K, List<V>>>> observableLIZLLL = LIZLLL();
        final ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(exclude, (InterfaceC351220Dj3<?, ?>[]) 506);
        Observable<R> map = observableLIZLLL.filter(new Predicate() { // from class: X.0Dj5
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                Function1 tmp0 = aLambdaS891S0100000_7;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                return ((Boolean) tmp0.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(318), 29));
        Intrinsics.checkNotNullExpressionValue(map, "K, V>(inheritance: IList…    .map { it.payload() }");
        Observable observableObserveOn = AbstractC351290DjA.LJI(map).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "K, V>(inheritance: IList…dSchedulers.mainThread())");
        return observableObserveOn;
    }
}
