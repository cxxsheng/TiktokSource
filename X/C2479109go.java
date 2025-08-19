package X;

import com.bytedance.android.livesdk.message.model.WGameXStatusUpdateMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2479109go {
    public static InterfaceC21248117ym LIZIZ() {
        return WGameXStatusUpdateMessage__ProtoDecoder.META;
    }

    public static C2479209gp LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2479209gp c2479209gp = new C2479209gp();
        WGameXStatusUpdateMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = WGameXStatusUpdateMessage__ProtoDecoder.meta_anchor_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2479209gp.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = WGameXStatusUpdateMessage__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2479209gp.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = WGameXStatusUpdateMessage__ProtoDecoder.meta_game_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2479209gp.c = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = WGameXStatusUpdateMessage__ProtoDecoder.meta_game_kind;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2479209gp.d = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = WGameXStatusUpdateMessage__ProtoDecoder.meta_round_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2479209gp.e = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = WGameXStatusUpdateMessage__ProtoDecoder.meta_event_time;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2479209gp.f = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = WGameXStatusUpdateMessage__ProtoDecoder.meta_present_msg_type;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2479209gp.g = ((Integer) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = WGameXStatusUpdateMessage__ProtoDecoder.meta_config_extra;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2479209gp.h = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = WGameXStatusUpdateMessage__ProtoDecoder.meta_play_kind;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c2479209gp.i = ((Long) dataNode.get(interfaceC21252217zR9)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = WGameXStatusUpdateMessage__ProtoDecoder.meta_switch_id;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c2479209gp.j = ((Long) dataNode.get(interfaceC21252217zR10)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = WGameXStatusUpdateMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c2479209gp.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR11);
        }
        return c2479209gp;
    }
}
