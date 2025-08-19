package X;

import com.bytedance.android.livesdk.message.model.LotteryCandidateEventMessage;
import com.bytedance.android.livesdk.message.model.LotteryCandidateEventMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09cO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2451709cO {
    public static InterfaceC21248117ym LIZIZ() {
        return LotteryCandidateEventMessage__ProtoDecoder.META;
    }

    public static LotteryCandidateEventMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LotteryCandidateEventMessage lotteryCandidateEventMessage = new LotteryCandidateEventMessage();
        ((ReflectiveFlexDataNode) lotteryCandidateEventMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LotteryCandidateEventMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LotteryCandidateEventMessage__ProtoDecoder.meta_user_openid;
        if (dataNode.contains(interfaceC21252217zR)) {
            lotteryCandidateEventMessage.UserOpenid = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LotteryCandidateEventMessage__ProtoDecoder.meta_lottery_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            lotteryCandidateEventMessage.lotteryId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LotteryCandidateEventMessage__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            lotteryCandidateEventMessage.userId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LotteryCandidateEventMessage__ProtoDecoder.meta_participate_success;
        if (dataNode.contains(interfaceC21252217zR4)) {
            lotteryCandidateEventMessage.isParticipateSuccess = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LotteryCandidateEventMessage__ProtoDecoder.meta_version;
        if (dataNode.contains(interfaceC21252217zR5)) {
            lotteryCandidateEventMessage.version = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LotteryCandidateEventMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            lotteryCandidateEventMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return lotteryCandidateEventMessage;
    }
}
