package com.bytedance.android.bcm.api.provider;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public final class BcmDefaultConfigProvider {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(5));

    public static boolean LIZ() {
        IBcmDefaultConfig iBcmDefaultConfig = (IBcmDefaultConfig) LIZ.getValue();
        if (iBcmDefaultConfig != null) {
            return iBcmDefaultConfig.isLazyOpt();
        }
        return false;
    }
}
