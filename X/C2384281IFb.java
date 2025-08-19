package X;

import com.bytedance.android.gamecp.common.model.live.RoomStats_UserComposition__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384281IFb {
    public static C2384291IFc LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2384291IFc c2384291IFc = new C2384291IFc();
        RoomStats_UserComposition__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomStats_UserComposition__ProtoDecoder.meta_city;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2384291IFc.LIZ = ((Double) dataNode.get(interfaceC21252217zR)).doubleValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomStats_UserComposition__ProtoDecoder.meta_my_follow;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2384291IFc.LIZJ = ((Double) dataNode.get(interfaceC21252217zR2)).doubleValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomStats_UserComposition__ProtoDecoder.meta_video_detail;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2384291IFc.LIZIZ = ((Double) dataNode.get(interfaceC21252217zR3)).doubleValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomStats_UserComposition__ProtoDecoder.meta_other;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2384291IFc.LIZLLL = ((Double) dataNode.get(interfaceC21252217zR4)).doubleValue();
        }
        return c2384291IFc;
    }
}
