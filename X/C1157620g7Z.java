package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0g7Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157620g7Z<T> implements ReadWriteProperty<Object, T> {
    public final Function0<T> a;
    public Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public C1157620g7Z(Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.a = initializer;
        this.b = C1157630g7a.LIZ;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final T getValue(Object obj, KProperty<?> property) {
        T tInvoke;
        Intrinsics.checkNotNullParameter(property, "property");
        Object obj2 = this.b;
        C1157630g7a c1157630g7a = C1157630g7a.LIZ;
        if (Intrinsics.areEqual(obj2, c1157630g7a)) {
            synchronized (this) {
                if (Intrinsics.areEqual(this.b, c1157630g7a)) {
                    tInvoke = this.a.invoke();
                    this.b = tInvoke;
                } else {
                    tInvoke = (T) this.b;
                }
            }
            return tInvoke;
        }
        return (T) this.b;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object obj, KProperty<?> property, T t2) {
        Intrinsics.checkNotNullParameter(property, "property");
        synchronized (this) {
            this.b = t2;
        }
    }
}
