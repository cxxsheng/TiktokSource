package X;

import com.bytedance.android.livesdkapi.depend.model.live.BattlePrecisionMatcher__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265760AMx {
    public static InterfaceC21248117ym LIZIZ() {
        return BattlePrecisionMatcher__ProtoDecoder.META;
    }

    public static C265770AMy LIZ(FlexDataNode dataNode) {
        List<C0APC> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C265770AMy c265770AMy = new C265770AMy();
        BattlePrecisionMatcher__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattlePrecisionMatcher__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c265770AMy.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattlePrecisionMatcher__ProtoDecoder.meta_room;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c265770AMy.LIZIZ = (Room) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BattlePrecisionMatcher__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c265770AMy.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BattlePrecisionMatcher__ProtoDecoder.meta_tags;
        if (dataNode.contains(interfaceC21252217zR4)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR4);
        } else {
            if (c265770AMy.LIZLLL == null) {
                arrayList = new ArrayList<>();
            }
            return c265770AMy;
        }
        c265770AMy.LIZLLL = arrayList;
        return c265770AMy;
    }
}
