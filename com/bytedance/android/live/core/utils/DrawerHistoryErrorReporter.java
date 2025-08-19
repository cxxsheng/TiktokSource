package com.bytedance.android.live.core.utils;

import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DrawerHistoryErrorReporter {
    public static final DrawerHistoryErrorReporter INSTANCE = new DrawerHistoryErrorReporter();

    public final void reportException(String message, Throwable error) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(error, "error");
        Ensure.ensureNotReachHere(error, message);
    }
}
