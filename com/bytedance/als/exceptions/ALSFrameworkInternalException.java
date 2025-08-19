package com.bytedance.als.exceptions;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ALSFrameworkInternalException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALSFrameworkInternalException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
