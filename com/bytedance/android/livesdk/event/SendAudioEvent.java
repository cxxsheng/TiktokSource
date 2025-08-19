package com.bytedance.android.livesdk.event;

import X.C1951307ds;
import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SendAudioEvent implements ISendCommentEvent {
    public final String LIZ;
    public final ISendCommentEvent.Sender LIZIZ;
    public final Map<String, Object> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SendAudioEvent) {
            return CheckNpe.checkEqual(((SendAudioEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendAudioEvent:%s,%s,%s", LIZ());
    }

    @Override // com.bytedance.android.livesdk.event.ISendCommentEvent
    public final Map<String, Object> getArgs() {
        return this.LIZJ;
    }

    public <T> T getNonNullArg(String str, T t2) {
        return (T) C1951307ds.LIZ(this, str, t2);
    }

    public SendAudioEvent(String filePath, ISendCommentEvent.Sender sender, Map<String, ? extends Object> args) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(args, "args");
        this.LIZ = filePath;
        this.LIZIZ = sender;
        this.LIZJ = args;
    }
}
