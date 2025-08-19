package X;

import com.bytedance.android.live.base.model.dynamic.FoldHistoryData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AM3, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AM3 {
    public static InterfaceC21248117ym LIZIZ() {
        return FoldHistoryData__ProtoDecoder.META;
    }

    public static C0AM4 LIZ(FlexDataNode dataNode) {
        List<C2384501IFx> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AM4 c0am4 = new C0AM4();
        FoldHistoryData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FoldHistoryData__ProtoDecoder.meta_history_data;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c0am4.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c0am4;
        }
        c0am4.LIZ = arrayList;
        return c0am4;
    }
}
