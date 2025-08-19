package X;

import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IEmojiChatMessage;
import com.bytedance.android.livesdk.chatroom.model.IChatResult;
import com.bytedance.android.livesdkapi.message.MessageIdentity;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576280r0p {
    public static final IEmojiChatMessage LIZ(long j, IChatResult chatResult) {
        Intrinsics.checkNotNullParameter(chatResult, "chatResult");
        IEmojiChatMessage iEmojiChatMessage = (IEmojiChatMessage) ((FlexModel) C21248617yr.LIZLLL(IEmojiChatMessage.class));
        ICommonMessageData iCommonMessageData = (ICommonMessageData) ((FlexModel) C21248617yr.LIZLLL(ICommonMessageData.class));
        iCommonMessageData.setRoomId(j);
        iCommonMessageData.setShowMsg(true);
        iCommonMessageData.setMessageId(chatResult.getMsgId());
        iCommonMessageData.setMethod("WebcastEmojiChatMessage");
        iCommonMessageData.setDisplayText(chatResult.getDisplayText());
        iEmojiChatMessage.setBaseMessage(iCommonMessageData);
        iEmojiChatMessage.setEmojiContent(chatResult.getDisplayText());
        iEmojiChatMessage.setDefaultContent(chatResult.getContent());
        iEmojiChatMessage.setUserInfo(chatResult.getUser());
        iEmojiChatMessage.setMessageMethod("WebcastEmojiChatMessage");
        MessageIdentity messageIdentity = new MessageIdentity();
        messageIdentity.setShowIdentity(chatResult.getShowIdentity());
        messageIdentity.setIdentityLabel(chatResult.getIdentityLabel());
        iEmojiChatMessage.setMessageIdentity(messageIdentity);
        return iEmojiChatMessage;
    }
}
