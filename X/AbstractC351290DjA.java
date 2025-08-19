package X;

import Y.AFunctionS441S0100000_7;
import com.bytedance.jedi.model.datasource.AbstractDataSource$batchEmit$2;
import com.bytedance.jedi.model.traceable.ITracePoint;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DjA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC351290DjA<K, V> implements InterfaceC351220Dj3<K, V> {
    public final WeakReference<ITracePoint<Pair<K, V>>> LIZ;

    @Override // X.InterfaceC351220Dj3
    public final ITracePoint<Pair<K, V>> LIZJ() {
        return this.LIZ.get();
    }

    public AbstractC351290DjA(ITracePoint<Pair<K, V>> point) {
        Intrinsics.checkNotNullParameter(point, "point");
        this.LIZ = new WeakReference<>(point);
    }

    public static Observable LJI(Observable observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable serialized = PublishSubject.create().toSerialized();
        observable.groupBy(new AFunctionS441S0100000_7((Function1) AFLambdaS353S0000000_1.get$arr$(37), 38)).flatMap(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(319), 39)).subscribeWith(serialized);
        Observable observableBuffer = serialized.buffer(100L, TimeUnit.MILLISECONDS);
        final AbstractDataSource$batchEmit$2 abstractDataSource$batchEmit$2 = (AbstractDataSource$batchEmit$2) new Function1<List<Pair<Object, Object>>, Boolean>() { // from class: com.bytedance.jedi.model.datasource.AbstractDataSource$batchEmit$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(List<Pair<Object, Object>> list) {
                boolean z;
                List<Pair<Object, Object>> it = list;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.size() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        Observable observableFilter = observableBuffer.filter(new Predicate() { // from class: X.0DjB
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                Function1 tmp0 = abstractDataSource$batchEmit$2;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                return ((Boolean) tmp0.invoke(obj)).booleanValue();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFilter, "create<Pair<K, V?>>().to…S).filter { it.size > 0 }");
        return observableFilter;
    }
}
