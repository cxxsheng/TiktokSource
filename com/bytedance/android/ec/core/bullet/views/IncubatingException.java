package com.bytedance.android.ec.core.bullet.views;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class IncubatingException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncubatingException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
