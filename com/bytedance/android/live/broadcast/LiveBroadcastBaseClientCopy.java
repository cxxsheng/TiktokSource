package com.bytedance.android.live.broadcast;

import com.bytedance.android.live.network.LiveClient;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveBroadcastBaseClientCopy {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(300));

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
