package com.bytedance.android.ecom.bcm.track.api.provider;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public final class EcomDefaultConfigProvider {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(217));

    public static boolean LIZ() {
        IEcomDefaultConfig iEcomDefaultConfig = (IEcomDefaultConfig) LIZ.getValue();
        if (iEcomDefaultConfig != null) {
            return iEcomDefaultConfig.isLazyOpt();
        }
        return false;
    }
}
