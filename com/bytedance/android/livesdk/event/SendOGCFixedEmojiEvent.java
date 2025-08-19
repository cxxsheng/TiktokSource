package com.bytedance.android.livesdk.event;

import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SendOGCFixedEmojiEvent implements ISendCommentEvent {
    public final long LIZ;
    public final int LIZIZ;
    public final ISendCommentEvent.Sender LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Object LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SendOGCFixedEmojiEvent)) {
            return false;
        }
        SendOGCFixedEmojiEvent sendOGCFixedEmojiEvent = (SendOGCFixedEmojiEvent) obj;
        return this.LIZ == sendOGCFixedEmojiEvent.LIZ && this.LIZIZ == sendOGCFixedEmojiEvent.LIZIZ && this.LIZJ == sendOGCFixedEmojiEvent.LIZJ && Intrinsics.areEqual(this.LIZLLL, sendOGCFixedEmojiEvent.LIZLLL) && Intrinsics.areEqual(this.LJ, sendOGCFixedEmojiEvent.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Object obj = this.LJ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendOGCFixedEmojiEvent(emojiId=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", sender=");
        sb.append(this.LIZJ);
        sb.append(", args=");
        sb.append(this.LIZLLL);
        sb.append(", commentFlowContext=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.event.ISendCommentEvent
    public final Map<String, Object> getArgs() {
        return this.LIZLLL;
    }

    public final long getEmojiId() {
        return this.LIZ;
    }

    public SendOGCFixedEmojiEvent(long j, int i, ISendCommentEvent.Sender sender, Map<String, Object> args, Object obj) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(args, "args");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = sender;
        this.LIZLLL = args;
        this.LJ = obj;
    }
}
