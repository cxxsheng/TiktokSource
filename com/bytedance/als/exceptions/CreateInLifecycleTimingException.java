package com.bytedance.als.exceptions;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class CreateInLifecycleTimingException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateInLifecycleTimingException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
