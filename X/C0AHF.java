package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkerUsers__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHF {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomLinkerUsers__ProtoDecoder.META;
    }

    public static C0AHG LIZ(FlexDataNode dataNode) {
        List<User> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AHG c0ahg = new C0AHG();
        RoomLinkerUsers__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomLinkerUsers__ProtoDecoder.meta_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ahg.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomLinkerUsers__ProtoDecoder.meta_users_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR2);
        } else {
            if (c0ahg.LIZIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c0ahg;
        }
        c0ahg.LIZIZ = arrayList;
        return c0ahg;
    }
}
