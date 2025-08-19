package X;

import com.bytedance.android.livesdk.chatroom.interact.model.BattleRivalInviteButton__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARA, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARA {
    public static C0ARB LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ARB c0arb = new C0ARB();
        BattleRivalInviteButton__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleRivalInviteButton__ProtoDecoder.meta_forbidden;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0arb.LIZIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleRivalInviteButton__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0arb.LIZJ = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BattleRivalInviteButton__ProtoDecoder.meta_description;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0arb.LIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c0arb;
    }
}
