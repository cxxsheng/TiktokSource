package X;

import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2595309zY {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicGuideMessage__ProtoDecoder.META;
    }

    public static LinkMicGuideMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicGuideMessage linkMicGuideMessage = new LinkMicGuideMessage();
        ((ReflectiveFlexDataNode) linkMicGuideMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicGuideMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicGuideMessage__ProtoDecoder.meta_anchor_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicGuideMessage.anchorGuideInfo = (LinkMicGuideMessage.AnchorGuideInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicGuideMessage__ProtoDecoder.meta_cue_threshold;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicGuideMessage.audienceLimit = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicGuideMessage__ProtoDecoder.meta_guideline_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicGuideMessage.guidelineType = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicGuideMessage__ProtoDecoder.meta_call_to_linkmic_content;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicGuideMessage.callToLinkMicContent = (C2591009yr) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicGuideMessage__ProtoDecoder.meta_ktv_add_song_guide_content;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicGuideMessage.ktvAddSongGuideContent = (C2591109ys) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkMicGuideMessage__ProtoDecoder.meta_create_group_chat_guide_content;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkMicGuideMessage.createGroupChatGuideContent = (LinkMicGuideMessage.CreateGroupChatGuideContent) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LinkMicGuideMessage__ProtoDecoder.meta_join_group_chat_guide_content;
        if (dataNode.contains(interfaceC21252217zR7)) {
            linkMicGuideMessage.joinGroupChatGuideContent = (LinkMicGuideMessage.JoinGroupChatGuideContent) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LinkMicGuideMessage__ProtoDecoder.meta_guest_battle_bubble_guide_content;
        if (dataNode.contains(interfaceC21252217zR8)) {
            linkMicGuideMessage.guestBattleBubbleGuideContent = (LinkMicGuideMessage.GuestBattleBubbleGuideContent) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = LinkMicGuideMessage__ProtoDecoder.meta_normal_paid_linkmic_explain_card_content;
        if (dataNode.contains(interfaceC21252217zR9)) {
            linkMicGuideMessage.normalPaidLinkmicExplainCardContent = (LinkMicGuideMessage.NormalPaidLinkmicExplainCardContent) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = LinkMicGuideMessage__ProtoDecoder.meta_normal_paid_linkmic_migrate_to_play_content;
        if (dataNode.contains(interfaceC21252217zR10)) {
            linkMicGuideMessage.normalPaidLinkmicMigrateToPlayContent = (LinkMicGuideMessage.NormalPaidLinkmicMigrateToPlayContent) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = LinkMicGuideMessage__ProtoDecoder.meta_create_teamfight_guide_content;
        if (dataNode.contains(interfaceC21252217zR11)) {
            linkMicGuideMessage.teamFightBubbleGuideContent = (LinkMicGuideMessage.TeamFightBubbleGuideContent) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = LinkMicGuideMessage__ProtoDecoder.meta_play_mode_guide_bubble_content;
        if (dataNode.contains(interfaceC21252217zR12)) {
            linkMicGuideMessage.playModeGuideBubbleContent = (LinkMicGuideMessage.PlayModeGuideBubbleContent) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = LinkMicGuideMessage__ProtoDecoder.meta_linkmic_follow_effect_content;
        if (dataNode.contains(interfaceC21252217zR13)) {
            linkMicGuideMessage.linkmicFollowEffectContent = (C2595809zd) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = LinkMicGuideMessage__ProtoDecoder.meta_pk_link_bubble_content;
        if (dataNode.contains(interfaceC21252217zR14)) {
            linkMicGuideMessage.pkLinkBubbleContent = (LinkMicGuideMessage.PKLinkBubbleContent) dataNode.get(interfaceC21252217zR14);
        }
        InterfaceC21252217zR interfaceC21252217zR15 = LinkMicGuideMessage__ProtoDecoder.meta_cross_link_guide_bubble_content;
        if (dataNode.contains(interfaceC21252217zR15)) {
            linkMicGuideMessage.crossLinkGuideBubbleContent = (C259940A0n) dataNode.get(interfaceC21252217zR15);
        }
        InterfaceC21252217zR interfaceC21252217zR16 = LinkMicGuideMessage__ProtoDecoder.meta_cross_link_guide_audio_bubble_animation_content;
        if (dataNode.contains(interfaceC21252217zR16)) {
            linkMicGuideMessage.crossLinkGuideAudioBubbleAnimationContent = (C259920A0l) dataNode.get(interfaceC21252217zR16);
        }
        InterfaceC21252217zR interfaceC21252217zR17 = LinkMicGuideMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR17)) {
            linkMicGuideMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR17);
        }
        return linkMicGuideMessage;
    }
}
