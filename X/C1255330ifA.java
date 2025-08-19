package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0ifA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255330ifA<T> implements ReadWriteProperty<Object, T> {
    public Function0<? extends T> a;
    public volatile Object b = C1255340ifB.LIZ;

    public C1255330ifA(Function0<? extends T> function0) {
        this.a = function0;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final T getValue(Object obj, KProperty<?> kProperty) {
        T tInvoke;
        T t2 = (T) this.b;
        C1255340ifB c1255340ifB = C1255340ifB.LIZ;
        if (t2 != c1255340ifB) {
            return t2;
        }
        synchronized (this) {
            tInvoke = (T) this.b;
            if (tInvoke == c1255340ifB) {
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
