package com.bytedance.android.live.revenue.platform.hybrid.api.shareview;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ShareViewLoadError extends Error {
    public final LoadFailCode code;

    public final LoadFailCode getCode() {
        return this.code;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareViewLoadError(LoadFailCode code, String message) {
        super(message);
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = code;
    }
}
