package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0gnk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183770gnk<T> implements ReadOnlyProperty<Object, T>, InterfaceC1183780gnl<T> {
    public final Function0<T> a;
    public Object b;

    @Override // X.InterfaceC1183780gnl
    public final T LIZ() {
        if (Intrinsics.areEqual(this.b, C1183830gnq.LIZ)) {
            this.b = this.a.invoke();
        }
        T t2 = (T) this.b;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.utils.BackingFieldDelegate.NonNullLazyFieldDelegate");
        return t2;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final T getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        return LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1183770gnk(C1183750gni c1183750gni, String serializedName, Function0<? extends T> getter) {
        Intrinsics.checkNotNullParameter(serializedName, "serializedName");
        Intrinsics.checkNotNullParameter(getter, "getter");
        this.a = getter;
        this.b = C1183830gnq.LIZ;
        c1183750gni.LIZIZ.put(serializedName, this);
    }
}
