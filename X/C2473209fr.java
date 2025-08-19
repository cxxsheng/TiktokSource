package X;

import com.bytedance.android.livesdk.message.model.RoomVerifyMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2473209fr {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomVerifyMessage__ProtoDecoder.META;
    }

    public static C2473309fs LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2473309fs c2473309fs = new C2473309fs();
        RoomVerifyMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomVerifyMessage__ProtoDecoder.meta_action;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2473309fs.a = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomVerifyMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2473309fs.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomVerifyMessage__ProtoDecoder.meta_unable_style;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2473309fs.c = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomVerifyMessage__ProtoDecoder.meta_tip_content;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2473309fs.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomVerifyMessage__ProtoDecoder.meta_anchor_switch;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2473309fs.e = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomVerifyMessage__ProtoDecoder.meta_switch_status_tip_msg;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2473309fs.f = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RoomVerifyMessage__ProtoDecoder.meta_switch_status_anchor_tip_msg;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2473309fs.g = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RoomVerifyMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2473309fs.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR8);
        }
        return c2473309fs;
    }
}
