package com.bytedance.android.ec.base.log;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECBaseExceptionMonitor {
    public static final ECBaseExceptionMonitor INSTANCE = new ECBaseExceptionMonitor();

    public final void ensureNotReachHere(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        EnsureManager.ensureNotReachHere(throwable, "EC_SDK ");
    }

    public final void ensureNotReachHere(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EC_SDK ");
        sb.append(msg);
        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
    }

    public final void ensureNotReachHere(Throwable throwable, String msg) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EC_SDK ");
        sb.append(msg);
        EnsureManager.ensureNotReachHere(throwable, StringBuilderCache.release(sb));
    }
}
