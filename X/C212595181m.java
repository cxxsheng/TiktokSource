package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.181m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212595181m<T> implements ReadWriteProperty<Object, T> {
    public Function0<? extends T> a;
    public volatile Object b = C212596181n.LIZ;

    public C212595181m(Function0<? extends T> function0) {
        this.a = function0;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final T getValue(Object obj, KProperty<?> kProperty) {
        T tInvoke;
        T t2 = (T) this.b;
        C212596181n c212596181n = C212596181n.LIZ;
        if (t2 != c212596181n) {
            return t2;
        }
        synchronized (this) {
            tInvoke = (T) this.b;
            if (tInvoke == c212596181n) {
                Function0<? extends T> function0 = this.a;
                if (function0 == null) {
                    Intrinsics.throwNpe();
                }
                tInvoke = function0.invoke();
                this.b = tInvoke;
                this.a = null;
            }
        }
        return tInvoke;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object obj, KProperty<?> kProperty, T t2) {
        this.b = t2;
    }
}
