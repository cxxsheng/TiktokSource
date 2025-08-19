package X;

import com.bytedance.android.livesdk.message.model.UpdateFanTicketMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09i6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2487109i6 {
    public static InterfaceC21248117ym LIZIZ() {
        return UpdateFanTicketMessage__ProtoDecoder.META;
    }

    public static C2487209i7 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2487209i7 c2487209i7 = new C2487209i7();
        UpdateFanTicketMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UpdateFanTicketMessage__ProtoDecoder.meta_room_fan_ticket_count_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2487209i7.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UpdateFanTicketMessage__ProtoDecoder.meta_room_fan_ticket_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2487209i7.b = (Long) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = UpdateFanTicketMessage__ProtoDecoder.meta_force_update;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2487209i7.c = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = UpdateFanTicketMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2487209i7.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return c2487209i7;
    }
}
