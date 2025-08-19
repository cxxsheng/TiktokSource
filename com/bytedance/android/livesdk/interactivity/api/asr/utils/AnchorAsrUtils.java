package com.bytedance.android.livesdk.interactivity.api.asr.utils;

import X.C1580720r7z;
import X.InterfaceC1578800r4t;
import X.InterfaceC1578810r4u;
import X.InterfaceC1579380r5p;
import X.InterfaceC1580710r7y;
import X.InterfaceC1702406ep;
import com.bytedance.android.livesdk.interactivity.api.ext.DataContextExtKt;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AnchorAsrUtils {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final InterfaceC1579380r5p LIZIZ() {
        InterfaceC1702406ep<InterfaceC1578800r4t> interfaceC1702406epRY0;
        InterfaceC1578800r4t value;
        InterfaceC1580710r7y interfaceC1580710r7yLIZIZ = C1580720r7z.LIZIZ();
        if (interfaceC1580710r7yLIZIZ != null && (interfaceC1702406epRY0 = interfaceC1580710r7yLIZIZ.RY0()) != null && (value = interfaceC1702406epRY0.getValue()) != null) {
            return value.zO0();
        }
        return null;
    }

    @JvmStatic
    @CheckReturnValue
    public static final Disposable LIZ(Function1<? super InterfaceC1578810r4u, Unit> action) {
        InterfaceC1702406ep<InterfaceC1578800r4t> interfaceC1702406epRY0;
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC1580710r7y interfaceC1580710r7yLIZIZ = C1580720r7z.LIZIZ();
        if (interfaceC1580710r7yLIZIZ != null && (interfaceC1702406epRY0 = interfaceC1580710r7yLIZIZ.RY0()) != null) {
            return DataContextExtKt.LIZ(interfaceC1702406epRY0, new ALambdaS916S0100000_32((Function1) action, 478));
        }
        return null;
    }
}
