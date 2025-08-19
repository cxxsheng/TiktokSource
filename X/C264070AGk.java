package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomTab__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264070AGk {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomTab__ProtoDecoder.META;
    }

    public static C264080AGl LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C264080AGl c264080AGl = new C264080AGl();
        RoomTab__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomTab__ProtoDecoder.meta_tab_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            c264080AGl.LIZJ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomTab__ProtoDecoder.meta_tab_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c264080AGl.LIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomTab__ProtoDecoder.meta_tab_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c264080AGl.LIZIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c264080AGl;
    }
}
