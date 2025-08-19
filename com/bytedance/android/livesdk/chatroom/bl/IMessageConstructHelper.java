package com.bytedance.android.livesdk.chatroom.bl;

import X.C21248617yr;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;

/* loaded from: classes8.dex */
public class IMessageConstructHelper {
    public static DynamicEmojiCoreInfo getDynamicEmojiCoreMsg(ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage) {
        return new DynamicEmojiCoreInfo(iLinkMicDynamicEmojiMessage.getFromUser(), (TalkRoomBaseDynamicEmoji) ModelXCastToKt.getFlexOriginInstance(iLinkMicDynamicEmojiMessage.getDynamicEmojiFlex()), iLinkMicDynamicEmojiMessage.getRandomEmojiImage(), iLinkMicDynamicEmojiMessage.getBaseMessage());
    }

    public static ILinkMicDynamicEmojiMessage getLinkMicDynamicEmojiMessage(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
        ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage = (ILinkMicDynamicEmojiMessage) C21248617yr.LIZLLL(ILinkMicDynamicEmojiMessage.class);
        ICommonMessageData baseMessage = dynamicEmojiCoreInfo.getBaseMessage();
        if (baseMessage != null) {
            baseMessage.setMethod(MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE.getWsMethod());
        }
        iLinkMicDynamicEmojiMessage.setMessageMethod(MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE.getWsMethod());
        iLinkMicDynamicEmojiMessage.setFromUser(dynamicEmojiCoreInfo.LIZ);
        iLinkMicDynamicEmojiMessage.setDynamicEmojiFlex(dynamicEmojiCoreInfo.LIZIZ);
        iLinkMicDynamicEmojiMessage.setRandomEmojiImage(dynamicEmojiCoreInfo.LIZJ);
        iLinkMicDynamicEmojiMessage.setBaseMessage(dynamicEmojiCoreInfo.getBaseMessage());
        if (iLinkMicDynamicEmojiMessage instanceof IPublicScreenMessage) {
            ((IPublicScreenMessage) iLinkMicDynamicEmojiMessage).getOrInitPublicAreaCommon().setActionType(1);
        }
        return iLinkMicDynamicEmojiMessage;
    }

    public static IRoomMessage getRoomMessage(long j, String str) {
        IRoomMessage iRoomMessage = (IRoomMessage) C21248617yr.LIZLLL(IRoomMessage.class);
        MessageType messageType = MessageType.ROOM;
        iRoomMessage.setMessageMethod(messageType.getWsMethod());
        ICommonMessageData iCommonMessageData = (ICommonMessageData) C21248617yr.LIZLLL(ICommonMessageData.class);
        iCommonMessageData.setRoomId(j);
        iCommonMessageData.setShowMsg(true);
        iCommonMessageData.setMethod(messageType.getWsMethod());
        iRoomMessage.setBaseMessage(iCommonMessageData);
        iRoomMessage.setContent(str);
        return iRoomMessage;
    }
}
