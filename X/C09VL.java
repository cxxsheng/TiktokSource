package X;

import com.bytedance.android.livesdk.message.model.GuestBattleMessage;
import com.bytedance.android.livesdk.message.model.GuestBattleMessage_GuestBattleUpdateContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09VL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VL {
    public static InterfaceC21248117ym LIZIZ() {
        return GuestBattleMessage_GuestBattleUpdateContent__ProtoDecoder.META;
    }

    public static GuestBattleMessage.GuestBattleUpdateContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GuestBattleMessage.GuestBattleUpdateContent guestBattleUpdateContent = new GuestBattleMessage.GuestBattleUpdateContent();
        ((ReflectiveFlexDataNode) guestBattleUpdateContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        GuestBattleMessage_GuestBattleUpdateContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GuestBattleMessage_GuestBattleUpdateContent__ProtoDecoder.meta_crown_upgrade;
        if (dataNode.contains(interfaceC21252217zR)) {
            guestBattleUpdateContent.crownUpgrade = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        return guestBattleUpdateContent;
    }
}
