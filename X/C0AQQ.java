package X;

import com.bytedance.android.livesdk.chatroom.interact.model.BattleRiavlTags__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQQ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQQ {
    public static C0AQR LIZ(FlexDataNode dataNode) {
        List<C0APC> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AQR c0aqr = new C0AQR();
        BattleRiavlTags__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleRiavlTags__ProtoDecoder.meta_tags;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c0aqr.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c0aqr;
        }
        c0aqr.LIZ = arrayList;
        return c0aqr;
    }
}
