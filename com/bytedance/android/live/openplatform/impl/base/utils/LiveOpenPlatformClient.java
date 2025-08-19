package com.bytedance.android.live.openplatform.impl.base.utils;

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
public final class LiveOpenPlatformClient {
    public static final Lazy<LiveOpenPlatformClient> LIZJ;
    public static final Lazy<LiveOpenPlatformClient> LIZLLL;
    public final IRetrofitProvider LIZ;
    public final ConcurrentHashMap<Class<?>, Object> LIZIZ = new ConcurrentHashMap<>();

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS328S0000000_30.get$arr$(321));
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS328S0000000_30.get$arr$(320));
    }

    public LiveOpenPlatformClient(RetrofitProvider retrofitProvider) {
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
