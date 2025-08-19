package X;

import com.bytedance.android.livesdk.message.model.BattleMatchInviteMessage;
import com.bytedance.android.livesdk.message.model.BattleMatchInviteMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09dW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2458709dW {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleMatchInviteMessage__ProtoDecoder.META;
    }

    public static BattleMatchInviteMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BattleMatchInviteMessage battleMatchInviteMessage = new BattleMatchInviteMessage();
        ((ReflectiveFlexDataNode) battleMatchInviteMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        BattleMatchInviteMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleMatchInviteMessage__ProtoDecoder.meta_from_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            battleMatchInviteMessage.fromUid = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleMatchInviteMessage__ProtoDecoder.meta_from_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            battleMatchInviteMessage.fromOpenUid = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BattleMatchInviteMessage__ProtoDecoder.meta_to_user_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            battleMatchInviteMessage.toUid = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BattleMatchInviteMessage__ProtoDecoder.meta_to_open_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            battleMatchInviteMessage.toOpenUid = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = BattleMatchInviteMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            battleMatchInviteMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return battleMatchInviteMessage;
    }
}
