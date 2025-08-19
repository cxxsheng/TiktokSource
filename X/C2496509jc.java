package X;

import com.bytedance.android.livesdk.message.model.RoomTicketMessage_ToolBar__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2496509jc {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomTicketMessage_ToolBar__ProtoDecoder.META;
    }

    public static C2496609jd LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2496609jd c2496609jd = new C2496609jd();
        RoomTicketMessage_ToolBar__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomTicketMessage_ToolBar__ProtoDecoder.meta_panel_jump_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2496609jd.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomTicketMessage_ToolBar__ProtoDecoder.meta_six_jump_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2496609jd.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomTicketMessage_ToolBar__ProtoDecoder.meta_nine_jump_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2496609jd.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c2496609jd;
    }
}
