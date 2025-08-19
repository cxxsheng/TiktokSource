package X;

import com.bytedance.android.live.liveinteract.plantform.model.MCUContent;
import com.bytedance.android.livesdk.chatroom.model.interact.AudienceLinkReplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.AudienceLinkReplyResult__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.model.interact.EarlyJoinChannelData;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A6V, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6V {
    public static AudienceLinkReplyResult LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AudienceLinkReplyResult audienceLinkReplyResult = new AudienceLinkReplyResult();
        ((ReflectiveFlexDataNode) audienceLinkReplyResult.getDataNode()).setupFieldValueMapFrom(dataNode);
        AudienceLinkReplyResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AudienceLinkReplyResult__ProtoDecoder.meta_join_channel_response;
        if (dataNode.contains(interfaceC21252217zR)) {
            audienceLinkReplyResult.earlyJoinChannelData = (EarlyJoinChannelData) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AudienceLinkReplyResult__ProtoDecoder.meta_anchor_linkmic_id_str;
        if (dataNode.contains(interfaceC21252217zR2)) {
            audienceLinkReplyResult.anchorLinkMicIdStr = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AudienceLinkReplyResult__ProtoDecoder.meta_vendor;
        if (dataNode.contains(interfaceC21252217zR3)) {
            audienceLinkReplyResult.vendor = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AudienceLinkReplyResult__ProtoDecoder.meta_multi_live_core_info;
        if (dataNode.contains(interfaceC21252217zR4)) {
            audienceLinkReplyResult.multiLiveCoreInfo = (MultiLiveCoreInfo) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AudienceLinkReplyResult__ProtoDecoder.meta_rtc_app_sign;
        if (dataNode.contains(interfaceC21252217zR5)) {
            audienceLinkReplyResult.rtcAppSign = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = AudienceLinkReplyResult__ProtoDecoder.meta_multi_channel_info;
        if (dataNode.contains(interfaceC21252217zR6)) {
            audienceLinkReplyResult.multiChannelInfo = (MultiChannelInfo) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = AudienceLinkReplyResult__ProtoDecoder.meta_multi_rtc_info;
        if (dataNode.contains(interfaceC21252217zR7)) {
            audienceLinkReplyResult.multiRtcInfo = (MultiRtcInfo) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = AudienceLinkReplyResult__ProtoDecoder.meta_access_key;
        if (dataNode.contains(interfaceC21252217zR8)) {
            audienceLinkReplyResult.accessKey = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = AudienceLinkReplyResult__ProtoDecoder.meta_rtc_ext_info;
        if (dataNode.contains(interfaceC21252217zR9)) {
            audienceLinkReplyResult.rtcExtInfo = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = AudienceLinkReplyResult__ProtoDecoder.meta_mcu_content;
        if (dataNode.contains(interfaceC21252217zR10)) {
            audienceLinkReplyResult.mcuContent = (MCUContent) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = AudienceLinkReplyResult__ProtoDecoder.meta_rtc_app_id;
        if (dataNode.contains(interfaceC21252217zR11)) {
            audienceLinkReplyResult.rtcAppId = (String) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = AudienceLinkReplyResult__ProtoDecoder.meta_linkmic_id_str;
        if (dataNode.contains(interfaceC21252217zR12)) {
            audienceLinkReplyResult.linkMicIdStr = (String) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = AudienceLinkReplyResult__ProtoDecoder.meta_linkmic_id;
        if (dataNode.contains(interfaceC21252217zR13)) {
            audienceLinkReplyResult.linkMicId = ((Long) dataNode.get(interfaceC21252217zR13)).intValue();
        }
        return audienceLinkReplyResult;
    }
}
