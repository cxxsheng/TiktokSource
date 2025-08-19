package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCreateContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AMF {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerCreateContent__ProtoDecoder.META;
    }

    public static C0AMG LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AMG c0amg = new C0AMG();
        LinkerCreateContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerCreateContent__ProtoDecoder.meta_owner_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0amg.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerCreateContent__ProtoDecoder.meta_owner_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0amg.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkerCreateContent__ProtoDecoder.meta_owner_room_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0amg.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkerCreateContent__ProtoDecoder.meta_link_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0amg.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        return c0amg;
    }
}
