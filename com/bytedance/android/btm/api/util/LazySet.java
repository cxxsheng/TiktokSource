package com.bytedance.android.btm.api.util;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class LazySet<T> implements ReadWriteProperty<Object, T> {
    public Function0<? extends T> initializer;
    public volatile Object value = UNINITIALIZED.INSTANCE;

    public LazySet(Function0<? extends T> function0) {
        this.initializer = function0;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public T getValue(Object obj, KProperty<?> kProperty) {
        T tInvoke;
        T t2 = (T) this.value;
        UNINITIALIZED uninitialized = UNINITIALIZED.INSTANCE;
        if (t2 != uninitialized) {
            return t2;
        }
        synchronized (this) {
            tInvoke = (T) this.value;
            if (tInvoke == uninitialized) {
                Function0<? extends T> function0 = this.initializer;
                if (function0 == null) {
                    Intrinsics.throwNpe();
                }
                tInvoke = function0.invoke();
                this.value = tInvoke;
                this.initializer = null;
            }
        }
        return tInvoke;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public void setValue(Object obj, KProperty<?> kProperty, T t2) {
        this.value = t2;
    }
}
