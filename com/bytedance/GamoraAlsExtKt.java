package com.bytedance;

import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class GamoraAlsExtKt {
    public static final <T extends InterfaceC383470Ety> Lazy<T> LIZ(InterfaceC680210QfQ interfaceC680210QfQ, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(interfaceC680210QfQ, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS541S0200000_16(interfaceC680210QfQ, (InterfaceC680210QfQ) clazz, 0));
    }

    public static final <T extends InterfaceC383470Ety> Lazy<T> LIZIZ(InterfaceC680210QfQ interfaceC680210QfQ, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(interfaceC680210QfQ, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS541S0200000_16(interfaceC680210QfQ, (InterfaceC680210QfQ) clazz, 1));
    }
}
