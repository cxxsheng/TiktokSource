package X;

import com.bytedance.android.livesdkapi.depend.model.live.CornerMarkReach__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264000AGd {
    public static InterfaceC21248117ym LIZIZ() {
        return CornerMarkReach__ProtoDecoder.META;
    }

    public static C264010AGe LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C264010AGe c264010AGe = new C264010AGe();
        CornerMarkReach__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CornerMarkReach__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR)) {
            c264010AGe.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CornerMarkReach__ProtoDecoder.meta_elem_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c264010AGe.LIZJ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CornerMarkReach__ProtoDecoder.meta_need_reach;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c264010AGe.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        return c264010AGe;
    }
}
