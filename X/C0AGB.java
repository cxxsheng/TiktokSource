package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration_TextComposeOption__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGB {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomDecoration_TextComposeOption__ProtoDecoder.META;
    }

    public static C0AGC LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AGC c0agc = new C0AGC();
        RoomDecoration_TextComposeOption__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomDecoration_TextComposeOption__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0agc.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomDecoration_TextComposeOption__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0agc.LIZJ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomDecoration_TextComposeOption__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0agc.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return c0agc;
    }
}
