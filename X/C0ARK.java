package X;

import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkAutoMatchActivityTimeConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARK {
    public static C0ARL LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ARL c0arl = new C0ARL();
        AnchorLinkAutoMatchActivityTimeConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorLinkAutoMatchActivityTimeConfig__ProtoDecoder.meta_activity_time_tomorrow;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0arl.LIZIZ = (C0ARO) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorLinkAutoMatchActivityTimeConfig__ProtoDecoder.meta_activity_time_today;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0arl.LIZ = (C0ARO) dataNode.get(interfaceC21252217zR2);
        }
        return c0arl;
    }
}
