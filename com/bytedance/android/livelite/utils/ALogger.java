package com.bytedance.android.livelite.utils;

import X.InterfaceC280400As7;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;

/* loaded from: classes52.dex */
public final class ALogger {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(209));

    public static InterfaceC280400As7 LIZIZ() {
        return (InterfaceC280400As7) LIZ.getValue();
    }

    @JvmStatic
    public static final void LIZ(String str, String str2) {
        LIZIZ().e(str, str2);
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2) {
        LIZIZ().i(str, str2);
    }
}
