package X;

import com.bytedance.android.live.broadcast.api.model.BroadcastConfig_BroadcastGuideConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o5B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463660o5B {
    public static C1463650o5A LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1463650o5A c1463650o5A = new C1463650o5A();
        BroadcastConfig_BroadcastGuideConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BroadcastConfig_BroadcastGuideConfig__ProtoDecoder.meta_new_anchor;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1463650o5A.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        return c1463650o5A;
    }
}
