package com.bytedance.android.live.ai.impl.recognition.vision.reporter;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class UploadImageFeatureException extends Exception {
    public final int code;

    public final int getCode() {
        return this.code;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadImageFeatureException(String message, int i) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
    }
}
