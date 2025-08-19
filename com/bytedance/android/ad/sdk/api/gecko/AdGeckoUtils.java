package com.bytedance.android.ad.sdk.api.gecko;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class AdGeckoUtils {
    public static final String LIZ;
    public static final Lazy LIZIZ;

    public static String LIZ() {
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            return "fcf08185b444066e937c620e1a0d7beb";
        }
        return "bcdd42d938cedc2f1ecff19aa408854b";
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webofflinex");
        String str = File.separator;
        sb.append(str);
        sb.append(".dynamic");
        sb.append(str);
        sb.append("gecko");
        sb.append(str);
        LIZ = StringBuilderCache.release(sb);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(11));
    }
}
