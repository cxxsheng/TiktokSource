package com.bytedance.android.live.broadcast.utils;

import com.bytedance.android.live.network.LiveClient;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveBroadcastBaseClient {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(7));

    @JvmStatic
    public static final <T> T LIZ(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Lazy lazy = LIZ;
        if (!((ConcurrentHashMap) lazy.getValue()).contains(cls)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) lazy.getValue();
            Object service = LiveClient.get().getService(cls);
            Intrinsics.checkNotNull(service);
            concurrentHashMap.putIfAbsent(cls, service);
        }
        return (T) ((ConcurrentHashMap) lazy.getValue()).get(cls);
    }
}
