package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FcQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398070FcQ extends IMMobEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C398070FcQ(Message msg, String enterFrom) {
        String str;
        super("share_or_album_content_click", enterFrom, null, 4);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        String conversationId = msg.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        LJ(iChatRoomServiceLIZIZ.LJFF(conversationId));
        LJ(C1754270vdu.LIZIZ().LJJLIIIIJ(msg));
        int msgType = msg.getMsgType();
        if (C575280MaZ.LIZ.contains(Integer.valueOf(msgType))) {
            str = "click_share_video";
        } else if (msgType != 27 && msgType != 2 && msgType != 111 && msgType != 153 && msgType != 141) {
            if (msgType != 30 && msgType != 116) {
                str = "";
            } else {
                str = "click_video";
            }
        } else {
            str = "click_pic";
        }
        this.LIZJ = str;
    }
}
