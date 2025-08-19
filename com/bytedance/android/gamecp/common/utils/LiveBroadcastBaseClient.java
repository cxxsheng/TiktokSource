package com.bytedance.android.gamecp.common.utils;

import X.C12CK;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LiveBroadcastBaseClient {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(11));

    public static Object LIZ(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Lazy lazy = LIZ;
        if (!((ConcurrentHashMap) lazy.getValue()).contains(cls)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) lazy.getValue();
            Object objLIZIZ = C12CK.LIZ().LIZIZ(cls);
            Intrinsics.checkNotNull(objLIZIZ);
            concurrentHashMap.putIfAbsent(cls, objLIZIZ);
        }
        return ((ConcurrentHashMap) lazy.getValue()).get(cls);
    }
}
