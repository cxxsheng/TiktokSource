package X;

import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkmicUserSettings;
import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkmicUserSettings__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266680AQl {
    public static InterfaceC21248117ym LIZIZ() {
        return AnchorLinkmicUserSettings__ProtoDecoder.META;
    }

    public static AnchorLinkmicUserSettings LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AnchorLinkmicUserSettings anchorLinkmicUserSettings = new AnchorLinkmicUserSettings();
        ((ReflectiveFlexDataNode) anchorLinkmicUserSettings.getDataNode()).setupFieldValueMapFrom(dataNode);
        AnchorLinkmicUserSettings__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorLinkmicUserSettings__ProtoDecoder.meta_is_turn_on;
        if (dataNode.contains(interfaceC21252217zR)) {
            anchorLinkmicUserSettings.isTurnOn = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorLinkmicUserSettings__ProtoDecoder.meta_accept_multi_linkmic;
        if (dataNode.contains(interfaceC21252217zR2)) {
            anchorLinkmicUserSettings.acceptMultiAnchorLink = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorLinkmicUserSettings__ProtoDecoder.meta_accept_not_follower_invite;
        if (dataNode.contains(interfaceC21252217zR3)) {
            anchorLinkmicUserSettings.acceptNotFollowerInvite = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AnchorLinkmicUserSettings__ProtoDecoder.meta_allow_gift_to_other_anchors;
        if (dataNode.contains(interfaceC21252217zR4)) {
            anchorLinkmicUserSettings.allowGiftToOtherAnchors = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        return anchorLinkmicUserSettings;
    }
}
