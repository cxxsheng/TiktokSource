package X;

import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0qB6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1544210qB6<T> implements ReadWriteProperty<Object, T> {
    public T a;
    public volatile boolean b;

    public abstract InterfaceC1541270q6M LIZ();

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final T getValue(Object obj, KProperty<?> kProperty) {
        if (!this.b && this.a == null) {
            synchronized (this) {
                if (!this.b && this.a == null) {
                    this.a = (T) LIZ();
                    this.b = true;
                    return this.a;
                }
                return this.a;
            }
        }
        return this.a;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object obj, KProperty<?> kProperty, T t2) {
        synchronized (this) {
            this.a = t2;
            this.b = true;
        }
    }
}
