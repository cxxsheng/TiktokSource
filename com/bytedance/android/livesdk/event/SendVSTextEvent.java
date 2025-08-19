package com.bytedance.android.livesdk.event;

import com.bytedance.android.livesdk.event.ISendCommentEvent;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SendVSTextEvent extends SendTextEvent {
    public SendVSTextEvent() {
        throw null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SendVSTextEvent(String vsContent, ISendCommentEvent.Sender vsSender, Map map, ImageRelatedInfo imageRelatedInfo, MentionInfo mentionInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        ImageRelatedInfo imageRelatedInfo2 = imageRelatedInfo;
        Map vsArgs = map;
        vsArgs = (i & 4) != 0 ? MapsKt__MapsKt.emptyMap() : vsArgs;
        imageRelatedInfo2 = (i & 8) != 0 ? null : imageRelatedInfo2;
        MentionInfo mentionInfo2 = (i & 16) == 0 ? mentionInfo : null;
        Intrinsics.checkNotNullParameter(vsContent, "vsContent");
        Intrinsics.checkNotNullParameter(vsSender, "vsSender");
        Intrinsics.checkNotNullParameter(vsArgs, "vsArgs");
        super(vsContent, vsSender, vsArgs, imageRelatedInfo2, mentionInfo2, false, 32);
    }
}
