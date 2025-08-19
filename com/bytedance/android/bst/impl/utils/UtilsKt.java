package com.bytedance.android.bst.impl.utils;

import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public final class UtilsKt {
    public static long LIZIZ;
    public static final Object LIZ = new Object();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(63));
    public static final Gson LIZLLL = new Gson();

    public static final long LIZ() {
        long j;
        synchronized (LIZ) {
            j = LIZIZ;
            LIZIZ = 1 + j;
        }
        return j;
    }
}
