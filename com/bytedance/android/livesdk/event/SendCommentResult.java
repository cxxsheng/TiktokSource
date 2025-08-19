package com.bytedance.android.livesdk.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SendCommentResult implements ICommentEvent {
    public final ISendCommentEvent LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SendCommentResult) {
            return CheckNpe.checkEqual(((SendCommentResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendCommentResult:%s,%s", LIZ());
    }

    public final ISendCommentEvent getSubject() {
        return this.LIZ;
    }

    public final boolean getSuccess() {
        return this.LIZIZ;
    }

    public SendCommentResult(ISendCommentEvent subject, boolean z) {
        Intrinsics.checkNotNullParameter(subject, "subject");
        this.LIZ = subject;
        this.LIZIZ = z;
    }
}
