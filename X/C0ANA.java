package X;

import com.bytedance.android.livesdkapi.depend.model.live.PkActivePushMatcher__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANA, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANA {
    public static InterfaceC21248117ym LIZIZ() {
        return PkActivePushMatcher__ProtoDecoder.META;
    }

    public static C0ANB LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ANB c0anb = new C0ANB();
        PkActivePushMatcher__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PkActivePushMatcher__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0anb.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PkActivePushMatcher__ProtoDecoder.meta_open_user_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0anb.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PkActivePushMatcher__ProtoDecoder.meta_room;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0anb.LIZJ = (Room) dataNode.get(interfaceC21252217zR3);
        }
        return c0anb;
    }
}
