package cn.ever.cloud.sdk.entity;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class EcResponse {
    public final ByteBuffer body;
    public final int httpCode;
    public final String message;

    public final ByteBuffer getBody() {
        return this.body;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public EcResponse(int i, String message, ByteBuffer body) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(body, "body");
        this.httpCode = i;
        this.message = message;
        this.body = body;
    }
}
