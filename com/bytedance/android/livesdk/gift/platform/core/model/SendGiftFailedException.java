package com.bytedance.android.livesdk.gift.platform.core.model;

import X.AbstractC1644770snI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SendGiftFailedException extends Exception {
    public final String message;
    public final AbstractC1644770snI type;

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public final AbstractC1644770snI getType() {
        return this.type;
    }

    public SendGiftFailedException(AbstractC1644770snI type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.message = str;
    }
}
