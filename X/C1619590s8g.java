package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.MapNode__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619590s8g {
    public static C1619600s8h LIZ(FlexDataNode dataNode) {
        List<C1619290s8C> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619600s8h c1619600s8h = new C1619600s8h();
        MapNode__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MapNode__ProtoDecoder.meta_pairs;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c1619600s8h.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c1619600s8h;
        }
        c1619600s8h.LIZ = arrayList;
        return c1619600s8h;
    }
}
