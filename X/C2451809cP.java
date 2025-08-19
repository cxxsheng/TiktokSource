package X;

import com.bytedance.android.livesdk.message.model.LotteryStatusUgSyncMessage;
import com.bytedance.android.livesdk.message.model.LotteryStatusUgSyncMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09cP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2451809cP {
    public static InterfaceC21248117ym LIZIZ() {
        return LotteryStatusUgSyncMessage__ProtoDecoder.META;
    }

    public static LotteryStatusUgSyncMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LotteryStatusUgSyncMessage lotteryStatusUgSyncMessage = new LotteryStatusUgSyncMessage();
        ((ReflectiveFlexDataNode) lotteryStatusUgSyncMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LotteryStatusUgSyncMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LotteryStatusUgSyncMessage__ProtoDecoder.meta_lottery_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            lotteryStatusUgSyncMessage.lotteryId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LotteryStatusUgSyncMessage__ProtoDecoder.meta_lottery_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            lotteryStatusUgSyncMessage.lotteryType = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LotteryStatusUgSyncMessage__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR3)) {
            lotteryStatusUgSyncMessage.icon = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LotteryStatusUgSyncMessage__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR4)) {
            lotteryStatusUgSyncMessage.title = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LotteryStatusUgSyncMessage__ProtoDecoder.meta_schema;
        if (dataNode.contains(interfaceC21252217zR5)) {
            lotteryStatusUgSyncMessage.schema = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LotteryStatusUgSyncMessage__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR6)) {
            lotteryStatusUgSyncMessage.toast = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LotteryStatusUgSyncMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            lotteryStatusUgSyncMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return lotteryStatusUgSyncMessage;
    }
}
