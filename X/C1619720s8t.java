package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.RoomStrategyInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619720s8t {
    public static C1619730s8u LIZ(FlexDataNode dataNode) {
        List<C1619770s8y> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619730s8u c1619730s8u = new C1619730s8u();
        RoomStrategyInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomStrategyInfo__ProtoDecoder.meta_room_strategies;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c1619730s8u.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c1619730s8u;
        }
        c1619730s8u.LIZ = arrayList;
        return c1619730s8u;
    }
}
