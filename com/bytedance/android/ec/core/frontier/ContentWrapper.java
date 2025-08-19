package com.bytedance.android.ec.core.frontier;

import com.bytedance.android.ec.core.frontier.messageType.SceneReceiveMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ContentWrapper {
    public final SceneReceiveMessage LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final String getBizMsgID() {
        return this.LIZJ;
    }

    public final String getContentType() {
        return this.LIZIZ;
    }

    public final SceneReceiveMessage getMessage() {
        return this.LIZ;
    }

    public ContentWrapper(SceneReceiveMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
        this.LIZIZ = message.LIZIZ();
        this.LIZJ = message.LIZ();
    }
}
