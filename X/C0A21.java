package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.ChatMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.CommonMessageData;

/* renamed from: X.0A21, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A21 {
    public static ChatMessage LIZ(long j, User user, String str) {
        ChatMessage chatMessage = new ChatMessage();
        MessageType messageType = MessageType.CHAT;
        chatMessage.setMessageMethod(messageType.getWsMethod());
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.messageId = -1L;
        commonMessageData.showMsg = true;
        commonMessageData.method = messageType.getWsMethod();
        chatMessage.setBaseMessage(commonMessageData);
        chatMessage.setContent(str);
        chatMessage.setUserInfo(user);
        return chatMessage;
    }
}
