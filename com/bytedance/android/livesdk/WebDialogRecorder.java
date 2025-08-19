package com.bytedance.android.livesdk;

import java.util.HashSet;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;

/* loaded from: classes34.dex */
public final class WebDialogRecorder {
    public static final Lazy<WebDialogRecorder> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS299S0000000_3.get$arr$(51));
    public final Stack<String> LIZ = new Stack<>();
    public final HashSet<String> LIZIZ = new HashSet<>();
}
