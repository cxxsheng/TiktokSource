package X;

import com.bytedance.android.livesdk.chatroom.interact.model.BattleRecordsResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AP9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AP9 {
    public static C0APA LIZ(FlexDataNode dataNode) {
        List<C0AP8> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0APA c0apa = new C0APA();
        BattleRecordsResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleRecordsResponse__ProtoDecoder.meta_consecutive_record;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0apa.LIZ = (C0AP6) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleRecordsResponse__ProtoDecoder.meta_no_record_tip;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0apa.LIZJ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BattleRecordsResponse__ProtoDecoder.meta_records;
        if (dataNode.contains(interfaceC21252217zR3)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR3);
        } else {
            if (c0apa.LIZIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c0apa;
        }
        c0apa.LIZIZ = arrayList;
        return c0apa;
    }
}
