package X;

import com.bytedance.android.livesdk.feed.tab.model.NewTabItemConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFE, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFE {
    public static C1IFF LIZ(FlexDataNode dataNode) {
        List<C2284351EMs> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1IFF c1iff = new C1IFF();
        NewTabItemConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = NewTabItemConfig__ProtoDecoder.meta_live_entrance;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1iff.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = NewTabItemConfig__ProtoDecoder.meta_tab_item_list;
        if (dataNode.contains(interfaceC21252217zR2)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR2);
        } else {
            if (c1iff.LIZIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c1iff;
        }
        c1iff.LIZIZ = arrayList;
        return c1iff;
    }
}
