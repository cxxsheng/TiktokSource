package com.bytedance.android.live.multilink.service.base;

import X.InterfaceC314490CEi;
import com.bytedance.android.live.multilink.MultiLinkInitializer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class MultiLinkExposedWrapperBase<T extends InterfaceC314490CEi> {
    public final Lazy realInstance$delegate;

    public final T getRealInstance() {
        return (T) this.realInstance$delegate.getValue();
    }

    public MultiLinkExposedWrapperBase(Class<T> instanceClass) {
        Intrinsics.checkNotNullParameter(instanceClass, "instanceClass");
        this.realInstance$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30((Class) instanceClass, 570));
        MultiLinkInitializer.INSTANCE.ensureInitialized();
    }
}
