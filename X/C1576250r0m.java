package X;

import com.bytedance.android.live.base.model.message.IRichTextMessage;
import com.bytedance.android.livesdk.event.IRichTextSendCommentEvent;
import com.bytedance.android.livesdk.event.ImageRelatedInfo;
import com.bytedance.android.livesdk.event.ImageSendInfo;
import com.bytedance.android.livesdk.event.MentionInfo;
import com.bytedance.android.livesdk.event.MentionSendInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576250r0m {
    public static final void LIZ(IRichTextSendCommentEvent iRichTextSendCommentEvent, IRichTextMessage message, String content) {
        List<ImageSendInfo> arrayList;
        List<MentionSendInfo> arrayList2;
        Intrinsics.checkNotNullParameter(iRichTextSendCommentEvent, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(content, "content");
        ImageRelatedInfo imageRelatedInfo = iRichTextSendCommentEvent.getImageRelatedInfo();
        if (imageRelatedInfo == null || (arrayList = imageRelatedInfo.getInfoList()) == null) {
            arrayList = new ArrayList<>();
        }
        MentionInfo mentionInfo = iRichTextSendCommentEvent.getMentionInfo();
        if (mentionInfo == null || (arrayList2 = mentionInfo.getInfoList()) == null) {
            arrayList2 = new ArrayList<>();
        }
        if ((!arrayList.isEmpty()) || (!arrayList2.isEmpty())) {
            message.setSelfFakeRichContent(new C1576850r1k(content, arrayList, arrayList2));
        }
    }
}
