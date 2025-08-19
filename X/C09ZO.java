package X;

import com.bytedance.android.livesdk.message.model.GuestBattleMessage;
import com.bytedance.android.livesdk.message.model.GuestBattleMessage_GuestBattleFinishContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ZO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09ZO {
    public static InterfaceC21248117ym LIZIZ() {
        return GuestBattleMessage_GuestBattleFinishContent__ProtoDecoder.META;
    }

    public static GuestBattleMessage.GuestBattleFinishContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GuestBattleMessage.GuestBattleFinishContent guestBattleFinishContent = new GuestBattleMessage.GuestBattleFinishContent();
        ((ReflectiveFlexDataNode) guestBattleFinishContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        GuestBattleMessage_GuestBattleFinishContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GuestBattleMessage_GuestBattleFinishContent__ProtoDecoder.meta_reason;
        if (dataNode.contains(interfaceC21252217zR)) {
            guestBattleFinishContent.finishReason = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GuestBattleMessage_GuestBattleFinishContent__ProtoDecoder.meta_finish_user_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            guestBattleFinishContent.finishUserId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GuestBattleMessage_GuestBattleFinishContent__ProtoDecoder.meta_finish_open_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            guestBattleFinishContent.finishOpenUserId = (String) dataNode.get(interfaceC21252217zR3);
        }
        return guestBattleFinishContent;
    }
}
