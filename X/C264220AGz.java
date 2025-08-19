package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.live.Ranking__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264220AGz {
    public static InterfaceC21248117ym LIZIZ() {
        return Ranking__ProtoDecoder.META;
    }

    public static C0AH0 LIZ(FlexDataNode dataNode) {
        List<C264140AGr> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AH0 c0ah0 = new C0AH0();
        Ranking__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = Ranking__ProtoDecoder.meta_background;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ah0.LJ = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = Ranking__ProtoDecoder.meta_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ah0.LIZLLL = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = Ranking__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0ah0.LIZIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = Ranking__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0ah0.LIZ = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = Ranking__ProtoDecoder.meta_list;
        if (dataNode.contains(interfaceC21252217zR5)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR5);
        } else {
            if (c0ah0.LIZJ == null) {
                arrayList = new ArrayList<>();
            }
            return c0ah0;
        }
        c0ah0.LIZJ = arrayList;
        return c0ah0;
    }
}
