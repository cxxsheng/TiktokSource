package X;

import com.bytedance.android.livesdk.message.model.LinkMicBattleTeamTaskAskMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09a0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2436909a0 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattleTeamTaskAskMessage__ProtoDecoder.META;
    }

    public static C2437009a1 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2437009a1 c2437009a1 = new C2437009a1();
        LinkMicBattleTeamTaskAskMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattleTeamTaskAskMessage__ProtoDecoder.meta_team_task_json;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2437009a1.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicBattleTeamTaskAskMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2437009a1.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c2437009a1;
    }
}
