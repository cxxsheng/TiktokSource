package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0TrT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764120TrT<T> implements ReadWriteProperty<Object, T> {
    public final Function1<T, Unit> a;
    public final Function0<T> b;

    /* JADX WARN: Multi-variable type inference failed */
    public C764120TrT(Function1<? super T, Unit> setter, Function0<? extends T> getter) {
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(getter, "getter");
        this.a = setter;
        this.b = getter;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final T getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        return this.b.invoke();
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty<?> property, T t2) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        this.a.invoke(t2);
    }
}
