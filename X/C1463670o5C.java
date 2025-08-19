package X;

import com.bytedance.android.live.broadcast.api.model.BroadcastConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o5C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463670o5C {
    public static C1463680o5D LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1463680o5D c1463680o5D = new C1463680o5D();
        BroadcastConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BroadcastConfig__ProtoDecoder.meta_enable_live_audio;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1463680o5D.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BroadcastConfig__ProtoDecoder.meta_enable_live_third_party;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1463680o5D.LIZIZ = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BroadcastConfig__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1463680o5D.LIZLLL = (C1463650o5A) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BroadcastConfig__ProtoDecoder.meta_enable_live_screenshot;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1463680o5D.LIZJ = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        return c1463680o5D;
    }
}
