package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0e4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078920e4d<V> extends ObservableProperty<V> {
    public final Function2<V, V, Unit> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1078920e4d(V v, Function2<? super V, ? super V, Unit> onRealChange) {
        super(v);
        Intrinsics.checkNotNullParameter(onRealChange, "onRealChange");
        this.a = onRealChange;
    }

    @Override // kotlin.properties.ObservableProperty
    public final void afterChange(KProperty<?> property, V v, V v2) {
        Intrinsics.checkNotNullParameter(property, "property");
        if (!Intrinsics.areEqual(v, v2)) {
            this.a.invoke(v, v2);
        }
    }
}
