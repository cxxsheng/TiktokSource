package com.bytedance.android.livesdk.chatroom.bl;

import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;

/* loaded from: classes8.dex */
public final class MessageConstructHelperKt {
    public static final MessageConstructHelperKt INSTANCE = new MessageConstructHelperKt();

    public final ILinkMicDynamicEmojiMessage getLinkMicDynamicEmojiMessage(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
        IBaseUser iBaseUser;
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji;
        IImageModel iImageModel;
        IPublicAreaCommon orInitPublicAreaCommon;
        ICommonMessageData baseMessage;
        ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage = (ILinkMicDynamicEmojiMessage) C21248617yr.LIZLLL(ILinkMicDynamicEmojiMessage.class);
        ICommonMessageData baseMessage2 = null;
        if (dynamicEmojiCoreInfo != null && (baseMessage = dynamicEmojiCoreInfo.getBaseMessage()) != null) {
            baseMessage.setMethod(MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE.getWsMethod());
        }
        iLinkMicDynamicEmojiMessage.setMessageMethod(MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE.getWsMethod());
        if (dynamicEmojiCoreInfo != null) {
            iBaseUser = dynamicEmojiCoreInfo.LIZ;
        } else {
            iBaseUser = null;
        }
        iLinkMicDynamicEmojiMessage.setFromUser(iBaseUser);
        if (dynamicEmojiCoreInfo != null) {
            talkRoomBaseDynamicEmoji = dynamicEmojiCoreInfo.LIZIZ;
        } else {
            talkRoomBaseDynamicEmoji = null;
        }
        iLinkMicDynamicEmojiMessage.setDynamicEmojiFlex(talkRoomBaseDynamicEmoji);
        if (dynamicEmojiCoreInfo != null) {
            iImageModel = dynamicEmojiCoreInfo.LIZJ;
        } else {
            iImageModel = null;
        }
        iLinkMicDynamicEmojiMessage.setRandomEmojiImage(iImageModel);
        if (dynamicEmojiCoreInfo != null) {
            baseMessage2 = dynamicEmojiCoreInfo.getBaseMessage();
        }
        iLinkMicDynamicEmojiMessage.setBaseMessage(baseMessage2);
        IPublicScreenMessage iPublicScreenMessage = (IPublicScreenMessage) ModelXCastToKt.toModel(iLinkMicDynamicEmojiMessage);
        if (iPublicScreenMessage != null && (orInitPublicAreaCommon = iPublicScreenMessage.getOrInitPublicAreaCommon()) != null) {
            orInitPublicAreaCommon.setActionType(1);
        }
        return iLinkMicDynamicEmojiMessage;
    }
}
