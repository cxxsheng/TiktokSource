package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.14uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20459314uq<K, V> implements ReadOnlyProperty<Object, V> {
    public final Function0<K> a;
    public final Function1<K, V> b;
    public V c;
    public K d;

    /* JADX WARN: Multi-variable type inference failed */
    public C20459314uq(Function0<? extends K> key, Function1<? super K, ? extends V> initializer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.a = key;
        this.b = initializer;
        this.c = (V) initializer.invoke(key.invoke());
        this.d = (K) key.invoke();
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final V getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.d != this.a.invoke()) {
            this.d = this.a.invoke();
            this.c = (V) this.b.invoke(this.a.invoke());
        }
        return this.c;
    }
}
