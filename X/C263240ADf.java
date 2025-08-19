package X;

import com.bytedance.android.live.broadcastgame.api.model.EntranceItems__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263240ADf {
    public static C263250ADg LIZ(FlexDataNode dataNode) {
        List<C263350ADq> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C263250ADg c263250ADg = new C263250ADg();
        EntranceItems__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EntranceItems__ProtoDecoder.meta_items;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c263250ADg.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c263250ADg;
        }
        c263250ADg.LIZ = arrayList;
        return c263250ADg;
    }
}
