package com.bytedance.android.live.ai.impl.recognition.vision.task;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DetectTaskException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectTaskException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
