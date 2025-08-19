package X;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318460kIz<K, V> {
    public final V LIZ;
    public final Lazy LIZIZ;

    public final Map<K, V> LIZ() {
        return (Map) this.LIZIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1318460kIz(V v, Map<K, ? extends V> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = v;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(257));
        LIZ().putAll(from);
    }
}
