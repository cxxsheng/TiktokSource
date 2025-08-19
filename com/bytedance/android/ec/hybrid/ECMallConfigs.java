package com.bytedance.android.ec.hybrid;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class ECMallConfigs {
    public static final ECMallConfigs INSTANCE = new ECMallConfigs();
    public static final Lazy legouPrefetchFlowOptEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(25));
    public static final Lazy legouBuiltinResourceEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(24));
    public static final Lazy legouRestrictCDNVersionEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(26));

    public final boolean getLegouBuiltinResourceEnable() {
        return ((Boolean) legouBuiltinResourceEnable$delegate.getValue()).booleanValue();
    }

    public final boolean getLegouPrefetchFlowOptEnable() {
        return ((Boolean) legouPrefetchFlowOptEnable$delegate.getValue()).booleanValue();
    }

    public final boolean getLegouRestrictCDNVersionEnable() {
        return ((Boolean) legouRestrictCDNVersionEnable$delegate.getValue()).booleanValue();
    }
}
