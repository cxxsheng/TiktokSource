package com.bytedance.android.ec.window.base.utils.taskmanager;

import X.C358960DvX;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECWindowTaskManager {
    public static final Lazy<ECWindowTaskManager> LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS303S0000000_7.get$arr$(176));

    public ECWindowTaskManager() {
        new LinkedHashMap();
    }

    public static void LIZ(Function0 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        C358960DvX.LIZ.LIZ(WindowExecutorType.IO, runnable);
    }
}
