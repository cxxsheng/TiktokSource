package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.FreeCellGiftMessage;
import com.bytedance.android.livesdk.message.model.FreeCellGiftMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2564609ub {
    public static InterfaceC21248117ym LIZIZ() {
        return FreeCellGiftMessage__ProtoDecoder.META;
    }

    public static FreeCellGiftMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        FreeCellGiftMessage freeCellGiftMessage = new FreeCellGiftMessage();
        ((ReflectiveFlexDataNode) freeCellGiftMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        FreeCellGiftMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FreeCellGiftMessage__ProtoDecoder.meta_gift_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            freeCellGiftMessage.mGiftId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FreeCellGiftMessage__ProtoDecoder.meta_fan_ticket_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            freeCellGiftMessage.mFanTicketCount = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FreeCellGiftMessage__ProtoDecoder.meta_room_fan_ticket_count;
        if (dataNode.contains(interfaceC21252217zR3)) {
            freeCellGiftMessage.mRoomFanTicketCount = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = FreeCellGiftMessage__ProtoDecoder.meta_group_count;
        if (dataNode.contains(interfaceC21252217zR4)) {
            freeCellGiftMessage.mGroupCount = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = FreeCellGiftMessage__ProtoDecoder.meta_repeat_count;
        if (dataNode.contains(interfaceC21252217zR5)) {
            freeCellGiftMessage.mRepeatCount = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = FreeCellGiftMessage__ProtoDecoder.meta_combo_count;
        if (dataNode.contains(interfaceC21252217zR6)) {
            freeCellGiftMessage.mComboCount = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = FreeCellGiftMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR7)) {
            freeCellGiftMessage.mUser = (User) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = FreeCellGiftMessage__ProtoDecoder.meta_to_user;
        if (dataNode.contains(interfaceC21252217zR8)) {
            freeCellGiftMessage.mToUser = (User) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = FreeCellGiftMessage__ProtoDecoder.meta_log_id;
        if (dataNode.contains(interfaceC21252217zR9)) {
            freeCellGiftMessage.logId = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = FreeCellGiftMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR10)) {
            freeCellGiftMessage.publicAreaCommon = (PublicAreaCommon) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = FreeCellGiftMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR11)) {
            freeCellGiftMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR11);
        }
        return freeCellGiftMessage;
    }
}
