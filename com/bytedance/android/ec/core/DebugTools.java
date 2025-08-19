package com.bytedance.android.ec.core;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DebugTools {
    public static final DebugTools INSTANCE = new DebugTools();

    public final String getTag(String module) {
        Intrinsics.checkNotNullParameter(module, "module");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shopping-debug-");
        sb.append(module);
        return StringBuilderCache.release(sb);
    }
}
