package X;

import com.bytedance.android.livesdk.gift.model.IGiftSortStrategy;
import com.bytedance.android.livesdk.message.model.GiftSortMessage;
import com.bytedance.android.livesdk.message.model.GiftSortMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09gL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2476209gL {
    public static InterfaceC21248117ym LIZIZ() {
        return GiftSortMessage__ProtoDecoder.META;
    }

    public static GiftSortMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GiftSortMessage giftSortMessage = new GiftSortMessage();
        ((ReflectiveFlexDataNode) giftSortMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        GiftSortMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GiftSortMessage__ProtoDecoder.meta_message_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            giftSortMessage.mMsgType = ((Integer) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GiftSortMessage__ProtoDecoder.meta_min_consume_level;
        if (dataNode.contains(interfaceC21252217zR2)) {
            giftSortMessage.minConsumeLevel = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GiftSortMessage__ProtoDecoder.meta_scene_insert_strategy;
        if (dataNode.contains(interfaceC21252217zR3)) {
            giftSortMessage.sceneInsertStrategy = (IGiftSortStrategy) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GiftSortMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            giftSortMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return giftSortMessage;
    }
}
