package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.data.ScreenChatMessageContentExt;
import com.bytedance.android.live.base.model.data.ScreenOfficialCommentConfig;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.ScreenMessage;
import com.bytedance.android.livesdk.message.model.ScreenMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.MessageIdentity;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09xY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2582909xY {
    public static InterfaceC21248117ym LIZIZ() {
        return ScreenMessage__ProtoDecoder.META;
    }

    public static ScreenMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ScreenMessage screenMessage = new ScreenMessage();
        ((ReflectiveFlexDataNode) screenMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        ScreenMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ScreenMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            screenMessage.content = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ScreenMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR2)) {
            screenMessage.userInfo = (User) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ScreenMessage__ProtoDecoder.meta_screen_chat_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            screenMessage.chatType = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ScreenMessage__ProtoDecoder.meta_public_area_does_not_display;
        if (dataNode.contains(interfaceC21252217zR4)) {
            screenMessage.notShowInPublicScreen = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ScreenMessage__ProtoDecoder.meta_priority;
        if (dataNode.contains(interfaceC21252217zR5)) {
            screenMessage.priority = ((Long) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ScreenMessage__ProtoDecoder.meta_effect_v2;
        if (dataNode.contains(interfaceC21252217zR6)) {
            screenMessage.ceremonyEffect = (C2493509j8) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ScreenMessage__ProtoDecoder.meta_background_image_v2;
        if (dataNode.contains(interfaceC21252217zR7)) {
            screenMessage.background = (ImageModel) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = ScreenMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR8)) {
            screenMessage.publicAreaCommon = (PublicAreaCommon) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = ScreenMessage__ProtoDecoder.meta_official_comment_config;
        if (dataNode.contains(interfaceC21252217zR9)) {
            screenMessage.officialCommentConfig = (ScreenOfficialCommentConfig) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = ScreenMessage__ProtoDecoder.meta_content_ext;
        if (dataNode.contains(interfaceC21252217zR10)) {
            screenMessage.contentExt = (ScreenChatMessageContentExt) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = ScreenMessage__ProtoDecoder.meta_event_time;
        if (dataNode.contains(interfaceC21252217zR11)) {
            screenMessage.eventTime = ((Long) dataNode.get(interfaceC21252217zR11)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = ScreenMessage__ProtoDecoder.meta_send_review;
        if (dataNode.contains(interfaceC21252217zR12)) {
            screenMessage.sendReview = ((Boolean) dataNode.get(interfaceC21252217zR12)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = ScreenMessage__ProtoDecoder.meta_rtf_content_v2;
        if (dataNode.contains(interfaceC21252217zR13)) {
            screenMessage.richDisplayText = (Text) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = ScreenMessage__ProtoDecoder.meta_chat_identity_info;
        if (dataNode.contains(interfaceC21252217zR14)) {
            screenMessage.messageIdentity = (MessageIdentity) dataNode.get(interfaceC21252217zR14);
        }
        InterfaceC21252217zR interfaceC21252217zR15 = ScreenMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR15)) {
            screenMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR15);
        }
        return screenMessage;
    }
}
