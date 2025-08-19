package com.bytedance.android.livesdk.event;

import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SendSubscribeEmojiEvent implements ISendCommentEvent {
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final ISendCommentEvent.Sender LJ;
    public final Map<String, Object> LJFF;
    public final Object LJI;
    public final Map<String, String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SendSubscribeEmojiEvent)) {
            return false;
        }
        SendSubscribeEmojiEvent sendSubscribeEmojiEvent = (SendSubscribeEmojiEvent) obj;
        return this.LIZ == sendSubscribeEmojiEvent.LIZ && this.LIZIZ == sendSubscribeEmojiEvent.LIZIZ && this.LIZJ == sendSubscribeEmojiEvent.LIZJ && this.LIZLLL == sendSubscribeEmojiEvent.LIZLLL && this.LJ == sendSubscribeEmojiEvent.LJ && Intrinsics.areEqual(this.LJFF, sendSubscribeEmojiEvent.LJFF) && Intrinsics.areEqual(this.LJI, sendSubscribeEmojiEvent.LJI) && Intrinsics.areEqual(this.LJII, sendSubscribeEmojiEvent.LJII);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        Object obj = this.LJI;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendSubscribeEmojiEvent(emojiId=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", ratioType=");
        sb.append(this.LIZJ);
        sb.append(", isNew=");
        sb.append(this.LIZLLL);
        sb.append(", sender=");
        sb.append(this.LJ);
        sb.append(", args=");
        sb.append(this.LJFF);
        sb.append(", commentFlowContext=");
        sb.append(this.LJI);
        sb.append(", extraLogMap=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.event.ISendCommentEvent
    public Map<String, Object> getArgs() {
        return this.LJFF;
    }

    public final Object getCommentFlowContext() {
        return this.LJI;
    }

    public final long getEmojiId() {
        return this.LIZ;
    }

    public final Map<String, String> getExtraLogMap() {
        return this.LJII;
    }

    public final int getRatioType() {
        return this.LIZJ;
    }

    public final int getType() {
        return this.LIZIZ;
    }

    public final boolean isNew() {
        return this.LIZLLL;
    }

    public SendSubscribeEmojiEvent(long j, int i, int i2, boolean z, ISendCommentEvent.Sender sender, Map<String, Object> args, Object obj, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(args, "args");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = sender;
        this.LJFF = args;
        this.LJI = obj;
        this.LJII = map;
    }
}
