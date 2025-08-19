package com.bytedance.android.live.broadcast.network;

import com.bytedance.android.live.broadcast.api.InteractToolsRetrofitApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class InteractToolsNetWorkUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(139));

    public static InteractToolsRetrofitApi LIZ() {
        return (InteractToolsRetrofitApi) LIZ.getValue();
    }
}
