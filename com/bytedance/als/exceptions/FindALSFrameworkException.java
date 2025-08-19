package com.bytedance.als.exceptions;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FindALSFrameworkException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindALSFrameworkException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
