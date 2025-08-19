package com.bytedance.android.livesdk.event;

import X.C1951307ds;
import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SendBarrageEvent implements ISendCommentEvent, IRichTextSendCommentEvent {
    public final String LIZ;
    public final int LIZIZ;
    public final ISendCommentEvent.Sender LIZJ;
    public final Map<String, Object> LIZLLL;
    public final ImageRelatedInfo LJ;
    public final MentionInfo LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SendBarrageEvent)) {
            return false;
        }
        SendBarrageEvent sendBarrageEvent = (SendBarrageEvent) obj;
        return Intrinsics.areEqual(this.LIZ, sendBarrageEvent.LIZ) && this.LIZIZ == sendBarrageEvent.LIZIZ && this.LIZJ == sendBarrageEvent.LIZJ && Intrinsics.areEqual(this.LIZLLL, sendBarrageEvent.LIZLLL) && Intrinsics.areEqual(this.LJ, sendBarrageEvent.LJ) && Intrinsics.areEqual(this.LJFF, sendBarrageEvent.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        ImageRelatedInfo imageRelatedInfo = this.LJ;
        int iHashCode2 = (iHashCode + (imageRelatedInfo == null ? 0 : imageRelatedInfo.hashCode())) * 31;
        MentionInfo mentionInfo = this.LJFF;
        return iHashCode2 + (mentionInfo != null ? mentionInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendBarrageEvent(content=");
        sb.append(this.LIZ);
        sb.append(", style=");
        sb.append(this.LIZIZ);
        sb.append(", sender=");
        sb.append(this.LIZJ);
        sb.append(", args=");
        sb.append(this.LIZLLL);
        sb.append(", imageRelatedInfo=");
        sb.append(this.LJ);
        sb.append(", mentionInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.event.ISendCommentEvent
    public Map<String, Object> getArgs() {
        return this.LIZLLL;
    }

    public String getContent() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdk.event.IRichTextSendCommentEvent
    public ImageRelatedInfo getImageRelatedInfo() {
        return this.LJ;
    }

    @Override // com.bytedance.android.livesdk.event.IRichTextSendCommentEvent
    public MentionInfo getMentionInfo() {
        return this.LJFF;
    }

    public ISendCommentEvent.Sender getSender() {
        return this.LIZJ;
    }

    public final int getStyle() {
        return this.LIZIZ;
    }

    public <T> T getNonNullArg(String str, T t2) {
        return (T) C1951307ds.LIZ(this, str, t2);
    }

    public SendBarrageEvent(String content, int i, ISendCommentEvent.Sender sender, Map<String, ? extends Object> args, ImageRelatedInfo imageRelatedInfo, MentionInfo mentionInfo) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(args, "args");
        this.LIZ = content;
        this.LIZIZ = i;
        this.LIZJ = sender;
        this.LIZLLL = args;
        this.LJ = imageRelatedInfo;
        this.LJFF = mentionInfo;
    }
}
