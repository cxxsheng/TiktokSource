package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.CommonMessageData__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.lazy.ITextWrapper;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sC7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621720sC7 {
    public static InterfaceC21248117ym LIZIZ() {
        return CommonMessageData__ProtoDecoder.META;
    }

    public static CommonMessageData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        CommonMessageData commonMessageData = new CommonMessageData();
        ((ReflectiveFlexDataNode) commonMessageData.getDataNode()).setupFieldValueMapFrom(dataNode);
        CommonMessageData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommonMessageData__ProtoDecoder.meta_monitor;
        if (dataNode.contains(interfaceC21252217zR)) {
            commonMessageData.monitor = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommonMessageData__ProtoDecoder.meta_fold_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            commonMessageData.foldType = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CommonMessageData__ProtoDecoder.meta_msg_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            commonMessageData.messageId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = CommonMessageData__ProtoDecoder.meta_msg_process_filter_k;
        if (dataNode.contains(interfaceC21252217zR4)) {
            commonMessageData.msgProcessFilterK = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = CommonMessageData__ProtoDecoder.meta_process_at_sei_time_ms;
        if (dataNode.contains(interfaceC21252217zR5)) {
            commonMessageData.process_at_sei_time_ms = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = CommonMessageData__ProtoDecoder.meta_priority_score;
        if (dataNode.contains(interfaceC21252217zR6)) {
            commonMessageData.priorityScore = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = CommonMessageData__ProtoDecoder.meta_channel_id;
        if (dataNode.contains(interfaceC21252217zR7)) {
            commonMessageData.channelId = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = CommonMessageData__ProtoDecoder.meta_diff_sei2abs_second;
        if (dataNode.contains(interfaceC21252217zR8)) {
            commonMessageData.diffSei2absSecond = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = CommonMessageData__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR9)) {
            commonMessageData.user = (IBaseUser) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = CommonMessageData__ProtoDecoder.meta_create_time;
        if (dataNode.contains(interfaceC21252217zR10)) {
            commonMessageData.createTime = ((Long) dataNode.get(interfaceC21252217zR10)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = CommonMessageData__ProtoDecoder.meta_random_dispatch_ms;
        if (dataNode.contains(interfaceC21252217zR11)) {
            commonMessageData.randomDispatchMs = ((Long) dataNode.get(interfaceC21252217zR11)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = CommonMessageData__ProtoDecoder.meta_anchor_fold_type_v2;
        if (dataNode.contains(interfaceC21252217zR12)) {
            commonMessageData.anchorFoldTypeV2 = ((Long) dataNode.get(interfaceC21252217zR12)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = CommonMessageData__ProtoDecoder.meta_method;
        if (dataNode.contains(interfaceC21252217zR13)) {
            commonMessageData.method = (String) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = CommonMessageData__ProtoDecoder.meta_anchor_fold_type;
        if (dataNode.contains(interfaceC21252217zR14)) {
            commonMessageData.anchorFoldType = ((Long) dataNode.get(interfaceC21252217zR14)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR15 = CommonMessageData__ProtoDecoder.meta_is_dispatch;
        if (dataNode.contains(interfaceC21252217zR15)) {
            commonMessageData.isDispatch = ((Boolean) dataNode.get(interfaceC21252217zR15)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR16 = CommonMessageData__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR16)) {
            commonMessageData.roomId = ((Long) dataNode.get(interfaceC21252217zR16)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR17 = CommonMessageData__ProtoDecoder.meta_anchor_fold_duration;
        if (dataNode.contains(interfaceC21252217zR17)) {
            commonMessageData.anchorFoldDuration = ((Long) dataNode.get(interfaceC21252217zR17)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR18 = CommonMessageData__ProtoDecoder.meta_describe;
        if (dataNode.contains(interfaceC21252217zR18)) {
            commonMessageData.describe = (String) dataNode.get(interfaceC21252217zR18);
        }
        InterfaceC21252217zR interfaceC21252217zR19 = CommonMessageData__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR19)) {
            commonMessageData.displayText = (ITextWrapper) dataNode.get(interfaceC21252217zR19);
        }
        InterfaceC21252217zR interfaceC21252217zR20 = CommonMessageData__ProtoDecoder.meta_is_show_msg;
        if (dataNode.contains(interfaceC21252217zR20)) {
            commonMessageData.showMsg = ((Boolean) dataNode.get(interfaceC21252217zR20)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR21 = CommonMessageData__ProtoDecoder.meta_log_id;
        if (dataNode.contains(interfaceC21252217zR21)) {
            commonMessageData.logId = (String) dataNode.get(interfaceC21252217zR21);
        }
        InterfaceC21252217zR interfaceC21252217zR22 = CommonMessageData__ProtoDecoder.meta_msg_process_filter_v;
        if (dataNode.contains(interfaceC21252217zR22)) {
            commonMessageData.msgProcessFilterV = (String) dataNode.get(interfaceC21252217zR22);
        }
        return commonMessageData;
    }
}
