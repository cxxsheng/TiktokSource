package com.bytedance.android.livesdk.dsl.util;

import com.bytedance.android.live.core.log.ALogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DSLLog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(292));

    public static void LIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ALogger.i("DSL_DYNAMIC_LOG", content);
    }
}
