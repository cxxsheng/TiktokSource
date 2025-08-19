package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0a1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923290a1c<T> implements ReadOnlyProperty<Object, T> {
    public final Function0<T> a;
    public T b;

    /* JADX WARN: Multi-variable type inference failed */
    public C923290a1c(Function0<? extends T> getValue) {
        Intrinsics.checkNotNullParameter(getValue, "getValue");
        this.a = getValue;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final T getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.b == null) {
            this.b = this.a.invoke();
        }
        return this.b;
    }
}
