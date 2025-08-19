package X;

import com.bytedance.android.livesdkapi.depend.model.live.OfficialRoomInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1J, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A1J {
    public static InterfaceC21248117ym LIZIZ() {
        return OfficialRoomInfo__ProtoDecoder.META;
    }

    public static C0A1K LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0A1K c0a1k = new C0A1K();
        OfficialRoomInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OfficialRoomInfo__ProtoDecoder.meta_server_subtitle;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0a1k.LIZJ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OfficialRoomInfo__ProtoDecoder.meta_is_use_server_subtitle;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0a1k.LIZIZ = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OfficialRoomInfo__ProtoDecoder.meta_is_show_more_anchor;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0a1k.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        return c0a1k;
    }
}
