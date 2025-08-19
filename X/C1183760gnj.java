package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0gnj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183760gnj<T> implements ReadOnlyProperty<Object, T>, InterfaceC1183780gnl<T> {
    public final Function0<T> a;
    public Object b;

    @Override // X.InterfaceC1183780gnl
    public final T LIZ() {
        if (Intrinsics.areEqual(this.b, C1183830gnq.LIZ)) {
            this.b = this.a.invoke();
        }
        return (T) this.b;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final T getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        return LIZ();
    }

    public C1183760gnj(C1183750gni c1183750gni, Function0 getter) {
        Intrinsics.checkNotNullParameter(getter, "getter");
        this.a = getter;
        this.b = C1183830gnq.LIZ;
        c1183750gni.LIZIZ.put("search_rerank_info", this);
    }
}
