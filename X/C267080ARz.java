package X;

import com.bytedance.android.livesdk.chatroom.interact.model.BattleRivalTab__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267080ARz {
    public static C0AS0 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AS0 c0as0 = new C0AS0();
        BattleRivalTab__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleRivalTab__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0as0.LIZIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleRivalTab__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0as0.LIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c0as0;
    }
}
