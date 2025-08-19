package com.bytedance.android.anniex.base.depend;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class AnnieXRuntime {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(46));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(44));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(45));

    public static ApplicationDepend LIZ() {
        return (ApplicationDepend) LIZIZ.getValue();
    }

    public static DeviceDepend LIZIZ() {
        return (DeviceDepend) LIZJ.getValue();
    }
}
