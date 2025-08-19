package com.bytedance.android.live.revenue.service.base;

import X.InterfaceC1610706Cg;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class RevenueExposedWrapperBase<T extends InterfaceC1610706Cg> {
    public final Lazy realInstance$delegate;

    public final T getRealInstance() {
        return (T) this.realInstance$delegate.getValue();
    }

    public RevenueExposedWrapperBase(Class<T> instanceClass) {
        Intrinsics.checkNotNullParameter(instanceClass, "instanceClass");
        this.realInstance$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(instanceClass, 48));
    }
}
