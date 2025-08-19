package com.bytedance.als.ui.state;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class UIEvent<T> {
    public final T LIZ;
    public boolean LIZIZ;

    public final T LIZ() {
        if (this.LIZIZ) {
            return null;
        }
        this.LIZIZ = true;
        return this.LIZ;
    }

    public UIEvent(T _value) {
        Intrinsics.checkNotNullParameter(_value, "_value");
        this.LIZ = _value;
    }
}
