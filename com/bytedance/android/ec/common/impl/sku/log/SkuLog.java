package com.bytedance.android.ec.common.impl.sku.log;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuLog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(7));

    public static void LIZ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        ECLogService eCLogService = ECLogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuOnlineLog_");
        sb.append(tag);
        eCLogService.tag(StringBuilderCache.release(sb)).i(message);
    }
}
