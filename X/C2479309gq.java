package X;

import com.bytedance.android.livesdk.message.model.GameInviteMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2479309gq {
    public static InterfaceC21248117ym LIZIZ() {
        return GameInviteMessage__ProtoDecoder.META;
    }

    public static C2479409gr LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2479409gr c2479409gr = new C2479409gr();
        GameInviteMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameInviteMessage__ProtoDecoder.meta_invite_item;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2479409gr.a = (C2518909nE) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameInviteMessage__ProtoDecoder.meta_invitation_switch;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2479409gr.b = (C2479009gn) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GameInviteMessage__ProtoDecoder.meta_config_extra;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2479409gr.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GameInviteMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2479409gr.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return c2479409gr;
    }
}
