package X;

import com.bytedance.android.livesdkapi.depend.model.live.LinkMicBattleScore;
import com.bytedance.android.livesdkapi.depend.model.live.LinkMicBattleScore__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AM6, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AM6 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattleScore__ProtoDecoder.META;
    }

    public static LinkMicBattleScore LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBattleScore linkMicBattleScore = new LinkMicBattleScore();
        LinkMicBattleScore__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattleScore__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicBattleScore.userId = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicBattleScore__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicBattleScore.score = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return linkMicBattleScore;
    }
}
