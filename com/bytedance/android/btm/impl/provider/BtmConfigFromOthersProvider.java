package com.bytedance.android.btm.impl.provider;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public final class BtmConfigFromOthersProvider {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(168));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(169));

    public static IBtmConfigFromBcm LIZ() {
        return (IBtmConfigFromBcm) LIZ.getValue();
    }
}
