package com.bytedance.android.live.browser.jsbridge.state.annieStatic;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class QueryFailedException extends IllegalArgumentException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueryFailedException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
