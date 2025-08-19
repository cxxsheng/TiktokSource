package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0ijD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1257840ijD<T> implements ReadWriteProperty<Object, T> {
    public Function0<? extends T> a;
    public volatile Object b;

    public C1257840ijD(Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.a = initializer;
        this.b = C1257850ijE.LIZ;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final T getValue(Object thisRef, KProperty<?> property) {
        T tInvoke;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        T t2 = (T) this.b;
        C1257850ijE c1257850ijE = C1257850ijE.LIZ;
        if (t2 != c1257850ijE) {
            return t2;
        }
        synchronized (this) {
            tInvoke = (T) this.b;
            if (tInvoke == c1257850ijE) {
                Function0<? extends T> function0 = this.a;
                Intrinsics.checkNotNull(function0);
                tInvoke = function0.invoke();
                this.b = tInvoke;
                this.a = null;
            }
        }
        return tInvoke;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty<?> property, T t2) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        this.b = t2;
    }
}
