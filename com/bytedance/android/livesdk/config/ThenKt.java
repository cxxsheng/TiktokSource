package com.bytedance.android.livesdk.config;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ThenKt {
    public static final <T> T then(Boolean bool, T t2) {
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return null;
        }
        return t2;
    }
}
