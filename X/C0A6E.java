package X;

import com.bytedance.android.live.base.model.data.LinkerGuestInviteContent;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerBaseInfo;
import com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent;
import com.bytedance.android.livesdk.message.linker.LinkerAnchorStreamSwitchContent;
import com.bytedance.android.livesdk.message.linker.LinkerApplyStrongReminderContent;
import com.bytedance.android.livesdk.message.linker.LinkerChangePlayModeContent;
import com.bytedance.android.livesdk.message.linker.LinkerCloseContent;
import com.bytedance.android.livesdk.message.linker.LinkerDegradeAlertContent;
import com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestApplyContent;
import com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent;
import com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestReplyContent;
import com.bytedance.android.livesdk.message.linker.LinkerLockPositionContent;
import com.bytedance.android.livesdk.message.model.AnchorUpdateLayoutContent;
import com.bytedance.android.livesdk.message.model.CrossRoomRTCInfoContent;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdk.message.model.LinkerMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeForceOpenCameraContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightCancelInviteContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightInviteContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightUpdateContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerAudienceWaitingListChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerAvatarAuditContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerFollowStrongGuideContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInviteContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInvitePrepareContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLinkedListChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLowBalanceForPaidLinkmicContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerRemoveWaitingUserContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeApplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeAudienceContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUILayoutChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeApplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A6E, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6E {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerMessage__ProtoDecoder.META;
    }

    public static LinkerMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerMessage linkerMessage = new LinkerMessage();
        ((ReflectiveFlexDataNode) linkerMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkerMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerMessage__ProtoDecoder.meta_message_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkerMessage.mType = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerMessage__ProtoDecoder.meta_linker_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkerMessage.mLinkerId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkerMessage__ProtoDecoder.meta_scene;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkerMessage.mScene = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkerMessage__ProtoDecoder.meta_invite_content;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkerMessage.mInvite = (LinkerInviteContent) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkerMessage__ProtoDecoder.meta_reply_content;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkerMessage.mReply = (LinkerReplyContent) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkerMessage__ProtoDecoder.meta_create_content;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkerMessage.mCreate = (C0AMG) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LinkerMessage__ProtoDecoder.meta_close_content;
        if (dataNode.contains(interfaceC21252217zR7)) {
            linkerMessage.mClose = (LinkerCloseContent) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LinkerMessage__ProtoDecoder.meta_enter_content;
        if (dataNode.contains(interfaceC21252217zR8)) {
            linkerMessage.mEnter = (LinkerEnterContent) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = LinkerMessage__ProtoDecoder.meta_leave_content;
        if (dataNode.contains(interfaceC21252217zR9)) {
            linkerMessage.mLeave = (LinkerLeaveContent) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = LinkerMessage__ProtoDecoder.meta_kick_out_content;
        if (dataNode.contains(interfaceC21252217zR10)) {
            linkerMessage.mKickOut = (LinkerKickOutContent) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = LinkerMessage__ProtoDecoder.meta_click_screen_content;
        if (dataNode.contains(interfaceC21252217zR11)) {
            linkerMessage.mClickScreen = (C0ANH) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = LinkerMessage__ProtoDecoder.meta_linked_list_change_content;
        if (dataNode.contains(interfaceC21252217zR12)) {
            linkerMessage.mLinkedListChange = (LinkerLinkedListChangeContent) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = LinkerMessage__ProtoDecoder.meta_update_user_content;
        if (dataNode.contains(interfaceC21252217zR13)) {
            linkerMessage.mUpdateUser = (LinkerUpdateUserContent) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = LinkerMessage__ProtoDecoder.meta_sys_kick_out_content;
        if (dataNode.contains(interfaceC21252217zR14)) {
            linkerMessage.mLinkerSysKickOutContent = (LinkerSysKickOutContent) dataNode.get(interfaceC21252217zR14);
        }
        InterfaceC21252217zR interfaceC21252217zR15 = LinkerMessage__ProtoDecoder.meta_violation_reminder_content;
        if (dataNode.contains(interfaceC21252217zR15)) {
            linkerMessage.mLinkerViolationReminderContent = (C262090A8u) dataNode.get(interfaceC21252217zR15);
        }
        InterfaceC21252217zR interfaceC21252217zR16 = LinkerMessage__ProtoDecoder.meta_update_link_type_apply_content;
        if (dataNode.contains(interfaceC21252217zR16)) {
            linkerMessage.mUpdateLinkTypeApplyContent = (LinkerUpdateLinkTypeApplyContent) dataNode.get(interfaceC21252217zR16);
        }
        InterfaceC21252217zR interfaceC21252217zR17 = LinkerMessage__ProtoDecoder.meta_update_link_type_reply_content;
        if (dataNode.contains(interfaceC21252217zR17)) {
            linkerMessage.mUpdateLinkTypeReplyContent = (LinkerUpdateLinkTypeReplyContent) dataNode.get(interfaceC21252217zR17);
        }
        InterfaceC21252217zR interfaceC21252217zR18 = LinkerMessage__ProtoDecoder.meta_apply_strong_reminder_content;
        if (dataNode.contains(interfaceC21252217zR18)) {
            linkerMessage.mApplyStrongReminderContent = (LinkerApplyStrongReminderContent) dataNode.get(interfaceC21252217zR18);
        }
        InterfaceC21252217zR interfaceC21252217zR19 = LinkerMessage__ProtoDecoder.meta_anchor_stream_switch_content;
        if (dataNode.contains(interfaceC21252217zR19)) {
            linkerMessage.mAnchorStreamSwitchContent = (LinkerAnchorStreamSwitchContent) dataNode.get(interfaceC21252217zR19);
        }
        InterfaceC21252217zR interfaceC21252217zR20 = LinkerMessage__ProtoDecoder.meta_guest_invite_content;
        if (dataNode.contains(interfaceC21252217zR20)) {
            linkerMessage.mGuestInviteContent = (LinkerGuestInviteContent) dataNode.get(interfaceC21252217zR20);
        }
        InterfaceC21252217zR interfaceC21252217zR21 = LinkerMessage__ProtoDecoder.meta_exit_cast_screen_content;
        if (dataNode.contains(interfaceC21252217zR21)) {
            linkerMessage.mGuestExitCastScreenContent = (C0A6M) dataNode.get(interfaceC21252217zR21);
        }
        InterfaceC21252217zR interfaceC21252217zR22 = LinkerMessage__ProtoDecoder.meta_follow_strong_guide_content;
        if (dataNode.contains(interfaceC21252217zR22)) {
            linkerMessage.mFollowStrongGuideContent = (LinkerFollowStrongGuideContent) dataNode.get(interfaceC21252217zR22);
        }
        InterfaceC21252217zR interfaceC21252217zR23 = LinkerMessage__ProtoDecoder.meta_lock_position_content;
        if (dataNode.contains(interfaceC21252217zR23)) {
            linkerMessage.mLockPositionContent = (LinkerLockPositionContent) dataNode.get(interfaceC21252217zR23);
        }
        InterfaceC21252217zR interfaceC21252217zR24 = LinkerMessage__ProtoDecoder.meta_low_balance_for_paid_linkmic_content;
        if (dataNode.contains(interfaceC21252217zR24)) {
            linkerMessage.mLowBalanceForPaidLinkContent = (LinkerLowBalanceForPaidLinkmicContent) dataNode.get(interfaceC21252217zR24);
        }
        InterfaceC21252217zR interfaceC21252217zR25 = LinkerMessage__ProtoDecoder.meta_change_play_mode_content;
        if (dataNode.contains(interfaceC21252217zR25)) {
            linkerMessage.mChangePlayModeContent = (LinkerChangePlayModeContent) dataNode.get(interfaceC21252217zR25);
        }
        InterfaceC21252217zR interfaceC21252217zR26 = LinkerMessage__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR26)) {
            linkerMessage.extraStr = (String) dataNode.get(interfaceC21252217zR26);
        }
        InterfaceC21252217zR interfaceC21252217zR27 = LinkerMessage__ProtoDecoder.meta_avatar_audit_content;
        if (dataNode.contains(interfaceC21252217zR27)) {
            linkerMessage.avatarAuditContent = (LinkerAvatarAuditContent) dataNode.get(interfaceC21252217zR27);
        }
        InterfaceC21252217zR interfaceC21252217zR28 = LinkerMessage__ProtoDecoder.meta_degrade_alert_content;
        if (dataNode.contains(interfaceC21252217zR28)) {
            linkerMessage.linkerDegradeAlertContent = (LinkerDegradeAlertContent) dataNode.get(interfaceC21252217zR28);
        }
        InterfaceC21252217zR interfaceC21252217zR29 = LinkerMessage__ProtoDecoder.meta_enlarge_guest_invite_content;
        if (dataNode.contains(interfaceC21252217zR29)) {
            linkerMessage.linkerEnlargeGuestInviteContent = (LinkerEnlargeGuestInviteContent) dataNode.get(interfaceC21252217zR29);
        }
        InterfaceC21252217zR interfaceC21252217zR30 = LinkerMessage__ProtoDecoder.meta_enlarge_guest_reply_content;
        if (dataNode.contains(interfaceC21252217zR30)) {
            linkerMessage.linkerEnlargeGuestReplyContent = (LinkerEnlargeGuestReplyContent) dataNode.get(interfaceC21252217zR30);
        }
        InterfaceC21252217zR interfaceC21252217zR31 = LinkerMessage__ProtoDecoder.meta_enlarge_guest_apply_content;
        if (dataNode.contains(interfaceC21252217zR31)) {
            linkerMessage.linkerEnlargeGuestApplyContent = (LinkerEnlargeGuestApplyContent) dataNode.get(interfaceC21252217zR31);
        }
        InterfaceC21252217zR interfaceC21252217zR32 = LinkerMessage__ProtoDecoder.meta_prepare_apply_content;
        if (dataNode.contains(interfaceC21252217zR32)) {
            linkerMessage.linkerInvitePrepareContent = (LinkerInvitePrepareContent) dataNode.get(interfaceC21252217zR32);
        }
        InterfaceC21252217zR interfaceC21252217zR33 = LinkerMessage__ProtoDecoder.meta_cross_room_update_content;
        if (dataNode.contains(interfaceC21252217zR33)) {
            linkerMessage.linkerCrossRoomUpdateContent = (LinkRoomFightUpdateContent) dataNode.get(interfaceC21252217zR33);
        }
        InterfaceC21252217zR interfaceC21252217zR34 = LinkerMessage__ProtoDecoder.meta_cross_room_link_invite_content;
        if (dataNode.contains(interfaceC21252217zR34)) {
            linkerMessage.linkRoomFightInviteContent = (LinkRoomFightInviteContent) dataNode.get(interfaceC21252217zR34);
        }
        InterfaceC21252217zR interfaceC21252217zR35 = LinkerMessage__ProtoDecoder.meta_cross_room_link_reply_content;
        if (dataNode.contains(interfaceC21252217zR35)) {
            linkerMessage.linkRoomFightReplyContent = (LinkRoomFightReplyContent) dataNode.get(interfaceC21252217zR35);
        }
        InterfaceC21252217zR interfaceC21252217zR36 = LinkerMessage__ProtoDecoder.meta_cross_room_link_cancel_invite_content;
        if (dataNode.contains(interfaceC21252217zR36)) {
            linkerMessage.linkRoomFightCancelInviteContent = (LinkRoomFightCancelInviteContent) dataNode.get(interfaceC21252217zR36);
        }
        InterfaceC21252217zR interfaceC21252217zR37 = LinkerMessage__ProtoDecoder.meta_linker_resume_audience_content;
        if (dataNode.contains(interfaceC21252217zR37)) {
            linkerMessage.linkerResumeAudienceContent = (LinkerResumeAudienceContent) dataNode.get(interfaceC21252217zR37);
        }
        InterfaceC21252217zR interfaceC21252217zR38 = LinkerMessage__ProtoDecoder.meta_cross_room_rtc_info_content;
        if (dataNode.contains(interfaceC21252217zR38)) {
            linkerMessage.crossRoomRTCInfoContent = (CrossRoomRTCInfoContent) dataNode.get(interfaceC21252217zR38);
        }
        InterfaceC21252217zR interfaceC21252217zR39 = LinkerMessage__ProtoDecoder.meta_anchor_update_layout_content;
        if (dataNode.contains(interfaceC21252217zR39)) {
            linkerMessage.anchorUpdateLayoutContent = (AnchorUpdateLayoutContent) dataNode.get(interfaceC21252217zR39);
        }
        InterfaceC21252217zR interfaceC21252217zR40 = LinkerMessage__ProtoDecoder.meta_linker_battle_connect_content;
        if (dataNode.contains(interfaceC21252217zR40)) {
            linkerMessage.linkerBattleConnectContent = (LinkerBattleConnectContent) dataNode.get(interfaceC21252217zR40);
        }
        InterfaceC21252217zR interfaceC21252217zR41 = LinkerMessage__ProtoDecoder.meta_linker_resume_apply_content;
        if (dataNode.contains(interfaceC21252217zR41)) {
            linkerMessage.linkerResumeApplyContent = (LinkerResumeApplyContent) dataNode.get(interfaceC21252217zR41);
        }
        InterfaceC21252217zR interfaceC21252217zR42 = LinkerMessage__ProtoDecoder.meta_apply_rank_change_content;
        if (dataNode.contains(interfaceC21252217zR42)) {
            linkerMessage.linkerApplyRankChangeContent = (C2447009bd) dataNode.get(interfaceC21252217zR42);
        }
        InterfaceC21252217zR interfaceC21252217zR43 = LinkerMessage__ProtoDecoder.meta_change_media_content;
        if (dataNode.contains(interfaceC21252217zR43)) {
            linkerMessage.linkerChangeMediaInfoContent = (LinkerChangeMediaInfoContent) dataNode.get(interfaceC21252217zR43);
        }
        InterfaceC21252217zR interfaceC21252217zR44 = LinkerMessage__ProtoDecoder.meta_linker_ui_layout_change_content;
        if (dataNode.contains(interfaceC21252217zR44)) {
            linkerMessage.linkerUILayoutChangeContent = (LinkerUILayoutChangeContent) dataNode.get(interfaceC21252217zR44);
        }
        InterfaceC21252217zR interfaceC21252217zR45 = LinkerMessage__ProtoDecoder.meta_linker_base_info;
        if (dataNode.contains(interfaceC21252217zR45)) {
            linkerMessage.linkerBaseInfo = (LinkerBaseInfo) dataNode.get(interfaceC21252217zR45);
        }
        InterfaceC21252217zR interfaceC21252217zR46 = LinkerMessage__ProtoDecoder.meta_linker_remove_waiting_user_content;
        if (dataNode.contains(interfaceC21252217zR46)) {
            linkerMessage.linkerRemoveWaitingUserContent = (LinkerRemoveWaitingUserContent) dataNode.get(interfaceC21252217zR46);
        }
        InterfaceC21252217zR interfaceC21252217zR47 = LinkerMessage__ProtoDecoder.meta_linker_prepare_invite_content;
        if (dataNode.contains(interfaceC21252217zR47)) {
            linkerMessage.linkerPrepareInviteContent = (LinkerPrepareInviteContent) dataNode.get(interfaceC21252217zR47);
        }
        InterfaceC21252217zR interfaceC21252217zR48 = LinkerMessage__ProtoDecoder.meta_linker_prepare_reply_content;
        if (dataNode.contains(interfaceC21252217zR48)) {
            linkerMessage.linkerPrepareReplyContent = (LinkerPrepareReplyContent) dataNode.get(interfaceC21252217zR48);
        }
        InterfaceC21252217zR interfaceC21252217zR49 = LinkerMessage__ProtoDecoder.meta_linker_confirm_unsilence_content;
        if (dataNode.contains(interfaceC21252217zR49)) {
            linkerMessage.linkerConfirmUnsilenceContent = (LinkerConfirmUnsilenceContent) dataNode.get(interfaceC21252217zR49);
        }
        InterfaceC21252217zR interfaceC21252217zR50 = LinkerMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR50)) {
            linkerMessage.publicAreaCommon = (PublicAreaCommon) dataNode.get(interfaceC21252217zR50);
        }
        InterfaceC21252217zR interfaceC21252217zR51 = LinkerMessage__ProtoDecoder.meta_rtc_action_content;
        if (dataNode.contains(interfaceC21252217zR51)) {
            linkerMessage.rtcActionContent = (ILinkerRTCActionContent) dataNode.get(interfaceC21252217zR51);
        }
        InterfaceC21252217zR interfaceC21252217zR52 = LinkerMessage__ProtoDecoder.meta_init_chat_room_content;
        if (dataNode.contains(interfaceC21252217zR52)) {
            linkerMessage.linkerInitChatRoomContent = (C0A1S) dataNode.get(interfaceC21252217zR52);
        }
        InterfaceC21252217zR interfaceC21252217zR53 = LinkerMessage__ProtoDecoder.meta_audience_waiting_list_change;
        if (dataNode.contains(interfaceC21252217zR53)) {
            linkerMessage.linkerAudienceWaitingListChangeContent = (LinkerAudienceWaitingListChangeContent) dataNode.get(interfaceC21252217zR53);
        }
        InterfaceC21252217zR interfaceC21252217zR54 = LinkerMessage__ProtoDecoder.meta_update_link_type_force_open_camera_content;
        if (dataNode.contains(interfaceC21252217zR54)) {
            linkerMessage.updateLinkTypeForceOpenCameraContent = (ILinkerUpdateLinkTypeForceOpenCameraContent) dataNode.get(interfaceC21252217zR54);
        }
        InterfaceC21252217zR interfaceC21252217zR55 = LinkerMessage__ProtoDecoder.meta_linker_enlarge_update_content;
        if (dataNode.contains(interfaceC21252217zR55)) {
            linkerMessage.enlargeUpdateContent = (C2496209jZ) dataNode.get(interfaceC21252217zR55);
        }
        InterfaceC21252217zR interfaceC21252217zR56 = LinkerMessage__ProtoDecoder.meta_linker_client_ui_info_change_content;
        if (dataNode.contains(interfaceC21252217zR56)) {
            linkerMessage.linkerClientUIInfoChangeContent = (ILinkerClientUIInfoChangeContent) dataNode.get(interfaceC21252217zR56);
        }
        InterfaceC21252217zR interfaceC21252217zR57 = LinkerMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR57)) {
            linkerMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR57);
        }
        return linkerMessage;
    }
}
