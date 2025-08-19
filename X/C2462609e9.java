package X;

import com.bytedance.android.livesdk.message.model.BattleMatchCancelMessage;
import com.bytedance.android.livesdk.message.model.BattleMatchCancelMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09e9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2462609e9 {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleMatchCancelMessage__ProtoDecoder.META;
    }

    public static BattleMatchCancelMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BattleMatchCancelMessage battleMatchCancelMessage = new BattleMatchCancelMessage();
        ((ReflectiveFlexDataNode) battleMatchCancelMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        BattleMatchCancelMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleMatchCancelMessage__ProtoDecoder.meta_from_open_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            battleMatchCancelMessage.fromOpenUserId = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleMatchCancelMessage__ProtoDecoder.meta_to_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            battleMatchCancelMessage.toOpenUserId = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BattleMatchCancelMessage__ProtoDecoder.meta_from_user_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            battleMatchCancelMessage.fromUserId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BattleMatchCancelMessage__ProtoDecoder.meta_to_user_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            battleMatchCancelMessage.toUserId = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = BattleMatchCancelMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            battleMatchCancelMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return battleMatchCancelMessage;
    }
}
