package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.livesdk.chatroom.model.ApplyResult;
import com.bytedance.android.livesdk.chatroom.model.ApplyResult__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.model.EarlyInitRtcInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267030ARu {
    public static ApplyResult LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ApplyResult applyResult = new ApplyResult();
        ((ReflectiveFlexDataNode) applyResult.getDataNode()).setupFieldValueMapFrom(dataNode);
        ApplyResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ApplyResult__ProtoDecoder.meta_mic_pos_tag_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            applyResult.micPosTagInfo = (MicPosTagInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ApplyResult__ProtoDecoder.meta_vendor;
        if (dataNode.contains(interfaceC21252217zR2)) {
            applyResult.vendor = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ApplyResult__ProtoDecoder.meta_sub_rtc_ext_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            applyResult.subRtcToken = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ApplyResult__ProtoDecoder.meta_waiting_list_offset;
        if (dataNode.contains(interfaceC21252217zR4)) {
            applyResult.waitingListOffset = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ApplyResult__ProtoDecoder.meta_silence_status;
        if (dataNode.contains(interfaceC21252217zR5)) {
            applyResult.silenceStatus = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ApplyResult__ProtoDecoder.meta_early_init_rtc_engine_data;
        if (dataNode.contains(interfaceC21252217zR6)) {
            applyResult.earlyInitRtInfo = (EarlyInitRtcInfo) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ApplyResult__ProtoDecoder.meta_linker_session_id;
        if (dataNode.contains(interfaceC21252217zR7)) {
            applyResult.linkerSessionId = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = ApplyResult__ProtoDecoder.meta_fast_match_display_text;
        if (dataNode.contains(interfaceC21252217zR8)) {
            applyResult.displayText = (IText) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = ApplyResult__ProtoDecoder.meta_auto_join_full;
        if (dataNode.contains(interfaceC21252217zR9)) {
            applyResult.autoJoinFull = ((Boolean) dataNode.get(interfaceC21252217zR9)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = ApplyResult__ProtoDecoder.meta_prompts;
        if (dataNode.contains(interfaceC21252217zR10)) {
            applyResult.prompts = (String) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = ApplyResult__ProtoDecoder.meta_linkmic_id_str;
        if (dataNode.contains(interfaceC21252217zR11)) {
            applyResult.linkMicIdStr = (String) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = ApplyResult__ProtoDecoder.meta_link_type;
        if (dataNode.contains(interfaceC21252217zR12)) {
            applyResult.linkType = ((Integer) dataNode.get(interfaceC21252217zR12)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = ApplyResult__ProtoDecoder.meta_linkmic_id;
        if (dataNode.contains(interfaceC21252217zR13)) {
            applyResult.linkMicId = ((Long) dataNode.get(interfaceC21252217zR13)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR14 = ApplyResult__ProtoDecoder.meta_auto_join;
        if (dataNode.contains(interfaceC21252217zR14)) {
            applyResult.autoJoin = ((Boolean) dataNode.get(interfaceC21252217zR14)).booleanValue();
        }
        return applyResult;
    }
}
