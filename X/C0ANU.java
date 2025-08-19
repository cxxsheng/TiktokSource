package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.rank.SimpleRoom__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANU, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANU {
    public static InterfaceC21248117ym LIZIZ() {
        return SimpleRoom__ProtoDecoder.META;
    }

    public static C0ANV LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ANV c0anv = new C0ANV();
        SimpleRoom__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SimpleRoom__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0anv.LIZ = (Long) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = SimpleRoom__ProtoDecoder.meta_id_str;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0anv.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = SimpleRoom__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0anv.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = SimpleRoom__ProtoDecoder.meta_user_count;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0anv.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = SimpleRoom__ProtoDecoder.meta_cover;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0anv.LJ = (ImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = SimpleRoom__ProtoDecoder.meta_challenge_info;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0anv.LJFF = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = SimpleRoom__ProtoDecoder.meta_content_label;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c0anv.LJI = (ImageModel) dataNode.get(interfaceC21252217zR7);
        }
        return c0anv;
    }
}
