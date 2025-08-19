package com.bytedance.android.livesdk.config.setting;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;

/* loaded from: classes8.dex */
public final class NewBroadcastSharedConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(132));

    public static boolean LIZ() {
        if (NewShellFragmentConfig.LIZ() && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
