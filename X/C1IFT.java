package X;

import com.bytedance.android.gamecp.common.model.live.Ranking__ProtoDecoder;
import com.bytedance.android.gamecp.host_api.model.ImageModelLive;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFT, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFT {
    public static C1IFU LIZ(FlexDataNode dataNode) {
        List<C1IFR> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1IFU c1ifu = new C1IFU();
        Ranking__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = Ranking__ProtoDecoder.meta_background;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1ifu.LJ = (ImageModelLive) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = Ranking__ProtoDecoder.meta_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1ifu.LIZLLL = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = Ranking__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1ifu.LIZIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = Ranking__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1ifu.LIZ = (ImageModelLive) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = Ranking__ProtoDecoder.meta_list;
        if (dataNode.contains(interfaceC21252217zR5)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR5);
        } else {
            if (c1ifu.LIZJ == null) {
                arrayList = new ArrayList<>();
            }
            return c1ifu;
        }
        c1ifu.LIZJ = arrayList;
        return c1ifu;
    }
}
