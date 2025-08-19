package com.bytedance.android.livesdk.config;

import X.C918980Zuf;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveScrollSwitchConfigHelper {
    public static final LiveScrollSwitchConfigHelper INSTANCE = new LiveScrollSwitchConfigHelper();
    public static final String LIZ = "LiveScrollSwitchConfigHelper";
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(473));

    public static C918980Zuf LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C918980Zuf) value;
    }

    public final boolean switchRoom() {
        if (LIZ().LIZJ() && LIZ().LJFF()) {
            return true;
        }
        return false;
    }
}
