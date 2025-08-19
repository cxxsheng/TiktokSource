package com.bytedance.als.exceptions;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ComponentNotImplementException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentNotImplementException(String message, Throwable throwable) {
        super(message, throwable);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }
}
