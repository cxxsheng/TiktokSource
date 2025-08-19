package X;

import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkAutoMatchActivityTime__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARP, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARP {
    public static C0ARO LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ARO c0aro = new C0ARO();
        AnchorLinkAutoMatchActivityTime__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorLinkAutoMatchActivityTime__ProtoDecoder.meta_end_time;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0aro.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorLinkAutoMatchActivityTime__ProtoDecoder.meta_start_time;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0aro.LIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c0aro;
    }
}
