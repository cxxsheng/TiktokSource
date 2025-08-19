package X;

import com.bytedance.android.livesdk.chatroom.model.interact.TeamFightConfig_ScoreInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AL5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AL5 {
    public static InterfaceC21248117ym LIZIZ() {
        return TeamFightConfig_ScoreInfo__ProtoDecoder.META;
    }

    public static C0AL6 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AL6 c0al6 = new C0AL6();
        TeamFightConfig_ScoreInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TeamFightConfig_ScoreInfo__ProtoDecoder.meta_intro;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0al6.LIZJ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TeamFightConfig_ScoreInfo__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0al6.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TeamFightConfig_ScoreInfo__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0al6.LIZ = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return c0al6;
    }
}
