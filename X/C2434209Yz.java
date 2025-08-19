package X;

import com.bytedance.android.livesdk.message.model.UserRoom__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2434209Yz {
    public static InterfaceC21248117ym LIZIZ() {
        return UserRoom__ProtoDecoder.META;
    }

    public static C09Z0 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C09Z0 c09z0 = new C09Z0();
        UserRoom__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UserRoom__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c09z0.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UserRoom__ProtoDecoder.meta_room;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c09z0.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = UserRoom__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c09z0.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c09z0;
    }
}
