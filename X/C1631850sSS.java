package X;

import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.Function;
import java.util.Map;

/* renamed from: X.0sSS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631850sSS<K, V, T> implements BiConsumer<Map<K, V>, T> {
    public final Function<? super T, ? extends V> a;
    public final Function<? super T, ? extends K> b;

    public C1631850sSS(Function<? super T, ? extends V> function, Function<? super T, ? extends K> function2) {
        this.a = function;
        this.b = function2;
    }

    @Override // io.reactivex.functions.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ((Map) obj).put(this.b.apply(obj2), this.a.apply(obj2));
    }
}
