package com.bytedance.android.livesdk.linkvideo;

import X.InterfaceC1429805bx;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;

/* loaded from: classes25.dex */
public final class DialogLifecycleOwner implements InterfaceC1429805bx {
    public final Lazy a;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return (Lifecycle) this.a.getValue();
    }

    public DialogLifecycleOwner() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 688));
        this.a = lazy;
        ((LifecycleRegistry) lazy.getValue()).handleLifecycleEvent(Lifecycle.Event.ON_START);
    }
}
