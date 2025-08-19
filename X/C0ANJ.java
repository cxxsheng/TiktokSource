package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.BattleLinkerInviteMessageExtra_GameInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANJ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANJ {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleLinkerInviteMessageExtra_GameInfo__ProtoDecoder.META;
    }

    public static C0ANK LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ANK c0ank = new C0ANK();
        BattleLinkerInviteMessageExtra_GameInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleLinkerInviteMessageExtra_GameInfo__ProtoDecoder.meta_game_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ank.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c0ank;
    }
}
