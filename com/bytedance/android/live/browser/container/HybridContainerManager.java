package com.bytedance.android.live.browser.container;

import X.InterfaceC1413200mln;
import com.bytedance.android.anniex.assemble.AnnieX;
import java.lang.ref.Reference;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class HybridContainerManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS328S0000000_30.get$arr$(251));

    public static boolean LIZ(String containerId) {
        InterfaceC1413200mln interfaceC1413200mln;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Reference reference = (Reference) ((HashMap) LIZ.getValue()).get(containerId);
        if (reference != null && (interfaceC1413200mln = (InterfaceC1413200mln) reference.get()) != null) {
            interfaceC1413200mln.close();
            return true;
        }
        if (AnnieX.INSTANCE.closeContainerById(containerId)) {
            return true;
        }
        return false;
    }
}
