package X;

import com.bytedance.android.live.base.model.CateCell__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AG0, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AG0 {
    public static InterfaceC21248117ym LIZIZ() {
        return CateCell__ProtoDecoder.META;
    }

    public static C0AG1 LIZ(FlexDataNode dataNode) {
        List<C0AG3> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AG1 c0ag1 = new C0AG1();
        CateCell__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CateCell__ProtoDecoder.meta_category;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c0ag1.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c0ag1;
        }
        c0ag1.LIZ = arrayList;
        return c0ag1;
    }
}
