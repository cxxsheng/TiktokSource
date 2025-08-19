package X;

import com.bytedance.android.live.broadcastgame.opengame.network.OpenAppStartResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474070oLy {
    public static C1474060oLx LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1474060oLx c1474060oLx = new C1474060oLx();
        OpenAppStartResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OpenAppStartResponse__ProtoDecoder.meta_push_stream_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1474060oLx.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OpenAppStartResponse__ProtoDecoder.meta_stream_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1474060oLx.LIZJ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OpenAppStartResponse__ProtoDecoder.meta_start_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1474060oLx.LIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c1474060oLx;
    }
}
