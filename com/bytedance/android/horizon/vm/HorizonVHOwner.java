package com.bytedance.android.horizon.vm;

import X.InterfaceC1660220tCD;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStore;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonVHOwner implements InterfaceC1660220tCD {
    public LifecycleRegistry a;
    public final ViewModelStore b;

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return this.b;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        LifecycleRegistry lifecycleRegistry = this.a;
        if (lifecycleRegistry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycle");
        }
        return lifecycleRegistry;
    }

    public HorizonVHOwner(InterfaceC1660220tCD outerOwner) {
        Intrinsics.checkNotNullParameter(outerOwner, "outerOwner");
        this.b = new ViewModelStore();
        this.a = new LifecycleRegistry(this);
        LifecycleRegistry lifecycleRegistry = this.a;
        if (lifecycleRegistry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycle");
        }
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }
}
