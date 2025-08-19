package com.bytedance.android.livesdk.event;

import X.C1951307ds;
import com.bytedance.android.livesdk.event.ISendCommentEvent;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class SendTextEvent implements ISendCommentEvent, IRichTextSendCommentEvent {
    public final String LIZ;
    public final ISendCommentEvent.Sender LIZIZ;
    public final Map<String, Object> LIZJ;
    public final ImageRelatedInfo LIZLLL;
    public final MentionInfo LJ;

    @Override // com.bytedance.android.livesdk.event.ISendCommentEvent
    public Map<String, Object> getArgs() {
        return this.LIZJ;
    }

    public String getContent() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdk.event.IRichTextSendCommentEvent
    public ImageRelatedInfo getImageRelatedInfo() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.livesdk.event.IRichTextSendCommentEvent
    public MentionInfo getMentionInfo() {
        return this.LJ;
    }

    public ISendCommentEvent.Sender getSender() {
        return this.LIZIZ;
    }

    public <T> T getNonNullArg(String str, T t2) {
        return (T) C1951307ds.LIZ(this, str, t2);
    }

    public SendTextEvent(String content, ISendCommentEvent.Sender sender, Map<String, ? extends Object> args, ImageRelatedInfo imageRelatedInfo, MentionInfo mentionInfo, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(args, "args");
        this.LIZ = content;
        this.LIZIZ = sender;
        this.LIZJ = args;
        this.LIZLLL = imageRelatedInfo;
        this.LJ = mentionInfo;
    }

    public /* synthetic */ SendTextEvent(String str, ISendCommentEvent.Sender sender, Map map, ImageRelatedInfo imageRelatedInfo, MentionInfo mentionInfo, boolean z, int i) {
        this(str, sender, (i & 4) != 0 ? MapsKt__MapsKt.emptyMap() : map, (i & 8) != 0 ? null : imageRelatedInfo, (i & 16) == 0 ? mentionInfo : null, (i & 32) != 0 ? false : z);
    }
}
