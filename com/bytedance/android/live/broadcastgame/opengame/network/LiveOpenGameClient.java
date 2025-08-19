package com.bytedance.android.live.broadcastgame.opengame.network;

import com.bytedance.android.live.IRetrofitProvider;
import com.bytedance.android.live.network.impl.utils.RetrofitProvider;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveOpenGameClient {
    public static final Lazy<LiveOpenGameClient> LIZLLL;
    public static final Lazy<LiveOpenGameClient> LJ;
    public final IRetrofitProvider LIZ;
    public final ConcurrentHashMap<Class<?>, Object> LIZIZ = new ConcurrentHashMap<>();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(217));

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS328S0000000_30.get$arr$(216));
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS328S0000000_30.get$arr$(215));
    }

    public LiveOpenGameClient(RetrofitProvider retrofitProvider) {
        this.LIZ = retrofitProvider;
    }

    public final <T> T LIZ(Class<T> cls) throws SecurityException {
        Intrinsics.checkNotNullParameter(cls, "cls");
        if (!this.LIZIZ.contains(cls)) {
            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = this.LIZIZ;
            Object objCreate = this.LIZ.getRetrofitInstance().create(cls);
            Intrinsics.checkNotNull(objCreate, "null cannot be cast to non-null type kotlin.Any");
            concurrentHashMap.putIfAbsent(cls, objCreate);
        }
        return (T) this.LIZIZ.get(cls);
    }
}
