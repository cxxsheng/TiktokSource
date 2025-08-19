package X;

import com.bytedance.android.livesdk.message.model.RoomAuthInterventionVerifyMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2473009fp {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomAuthInterventionVerifyMessage__ProtoDecoder.META;
    }

    public static C2473109fq LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2473109fq c2473109fq = new C2473109fq();
        RoomAuthInterventionVerifyMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomAuthInterventionVerifyMessage__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2473109fq.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomAuthInterventionVerifyMessage__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2473109fq.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomAuthInterventionVerifyMessage__ProtoDecoder.meta_unableStyle;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2473109fq.c = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomAuthInterventionVerifyMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2473109fq.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomAuthInterventionVerifyMessage__ProtoDecoder.meta_switch_status_tip_msg;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2473109fq.e = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomAuthInterventionVerifyMessage__ProtoDecoder.meta_switch_status_anchor_tip_msg;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2473109fq.f = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RoomAuthInterventionVerifyMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2473109fq.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return c2473109fq;
    }
}
