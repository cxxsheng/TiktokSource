package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2593209zD {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage linkMicBigEventMessage = new LinkMicBigEventMessage();
        ((ReflectiveFlexDataNode) linkMicBigEventMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage__ProtoDecoder.meta_msg_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicBigEventMessage.msg_type = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicBigEventMessage__ProtoDecoder.meta_init_linkmic_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicBigEventMessage.init_linkmic_content = (LinkMicBigEventMessage.InitLinkmicContent) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicBigEventMessage__ProtoDecoder.meta_switch_scene_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicBigEventMessage.switch_scene_content = (LinkMicBigEventMessage.SwitchSceneContent) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicBigEventMessage__ProtoDecoder.meta_switch_earphone_monitor_content;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicBigEventMessage.switch_earphone_monitor_content = (LinkMicBigEventMessage.SwitchEarphoneMonitorContent) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicBigEventMessage__ProtoDecoder.meta_switch_ktv_mode_content;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicBigEventMessage.switch_ktv_mode_content = (LinkMicBigEventMessage.SwitchKtvModeContent) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkMicBigEventMessage__ProtoDecoder.meta_switch_lyric_status_content;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkMicBigEventMessage.switch_lyric_status_content = (LinkMicBigEventMessage.SwitchLyricStatusContent) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LinkMicBigEventMessage__ProtoDecoder.meta_switch_full_song_status_content;
        if (dataNode.contains(interfaceC21252217zR7)) {
            linkMicBigEventMessage.switch_full_song_status_content = (LinkMicBigEventMessage.SwitchFullSongStatusContent) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LinkMicBigEventMessage__ProtoDecoder.meta_switch_tuning_effect_content;
        if (dataNode.contains(interfaceC21252217zR8)) {
            linkMicBigEventMessage.switch_tuning_effect_content = (LinkMicBigEventMessage.SwitchTuningEffectContent) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = LinkMicBigEventMessage__ProtoDecoder.meta_switch_song_volume_content;
        if (dataNode.contains(interfaceC21252217zR9)) {
            linkMicBigEventMessage.switch_song_volume_content = (LinkMicBigEventMessage.SwitchSongVolumeContent) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = LinkMicBigEventMessage__ProtoDecoder.meta_ktv_effect_degrade_content;
        if (dataNode.contains(interfaceC21252217zR10)) {
            linkMicBigEventMessage.ktv_effect_degrade_content = (LinkMicBigEventMessage.KtvEffectDegradeContent) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = LinkMicBigEventMessage__ProtoDecoder.meta_prepare_download_song_materials_content;
        if (dataNode.contains(interfaceC21252217zR11)) {
            linkMicBigEventMessage.prepareDownloadSongMaterialsContent = (LinkMicBigEventMessage.PrepareDownloadSongMaterialsContent) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = LinkMicBigEventMessage__ProtoDecoder.meta_switch_avatar_content;
        if (dataNode.contains(interfaceC21252217zR12)) {
            linkMicBigEventMessage.switch_avatar_content = (LinkMicBigEventMessage.SwitchAvatarContent) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = LinkMicBigEventMessage__ProtoDecoder.meta_switch_avatar_action_content;
        if (dataNode.contains(interfaceC21252217zR13)) {
            linkMicBigEventMessage.switch_avatar_action_content = (LinkMicBigEventMessage.SwitchAvatarActionContent) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = LinkMicBigEventMessage__ProtoDecoder.meta_switch_avatar_vad_mode_content;
        if (dataNode.contains(interfaceC21252217zR14)) {
            linkMicBigEventMessage.switch_avatar_vad_mode_content = (LinkMicBigEventMessage.SwitchAvatarVADModeContent) dataNode.get(interfaceC21252217zR14);
        }
        InterfaceC21252217zR interfaceC21252217zR15 = LinkMicBigEventMessage__ProtoDecoder.meta_switch_user_status_content;
        if (dataNode.contains(interfaceC21252217zR15)) {
            linkMicBigEventMessage.switch_user_status_content = (LinkMicBigEventMessage.SwitchUserStatusContent) dataNode.get(interfaceC21252217zR15);
        }
        InterfaceC21252217zR interfaceC21252217zR16 = LinkMicBigEventMessage__ProtoDecoder.meta_switch_concert_volume_content;
        if (dataNode.contains(interfaceC21252217zR16)) {
            linkMicBigEventMessage.switchConcertVolumeContent = (LinkMicBigEventMessage.SwitchConcertVolumeContent) dataNode.get(interfaceC21252217zR16);
        }
        InterfaceC21252217zR interfaceC21252217zR17 = LinkMicBigEventMessage__ProtoDecoder.meta_turn_over_camera_content;
        if (dataNode.contains(interfaceC21252217zR17)) {
            linkMicBigEventMessage.turnOverCameraContent = (C2590709yo) dataNode.get(interfaceC21252217zR17);
        }
        InterfaceC21252217zR interfaceC21252217zR18 = LinkMicBigEventMessage__ProtoDecoder.meta_send_signal_content;
        if (dataNode.contains(interfaceC21252217zR18)) {
            linkMicBigEventMessage.sendSignalContent = (C2593809zJ) dataNode.get(interfaceC21252217zR18);
        }
        InterfaceC21252217zR interfaceC21252217zR19 = LinkMicBigEventMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR19)) {
            linkMicBigEventMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR19);
        }
        return linkMicBigEventMessage;
    }
}
