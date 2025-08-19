package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomUserAttr__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGS, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGS {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomUserAttr__ProtoDecoder.META;
    }

    public static C0AGT LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AGT c0agt = new C0AGT();
        RoomUserAttr__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomUserAttr__ProtoDecoder.meta_rank;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0agt.LJ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomUserAttr__ProtoDecoder.meta_room_id_str;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0agt.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomUserAttr__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0agt.LIZ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomUserAttr__ProtoDecoder.meta_silence_flag;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0agt.LIZJ = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomUserAttr__ProtoDecoder.meta_admin_flag;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0agt.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        return c0agt;
    }
}
