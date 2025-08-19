package X;

import com.bytedance.android.livesdkapi.depend.model.live.UserHealthScoreInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263840AFn {
    public static InterfaceC21248117ym LIZIZ() {
        return UserHealthScoreInfo__ProtoDecoder.META;
    }

    public static C263850AFo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C263850AFo c263850AFo = new C263850AFo();
        UserHealthScoreInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UserHealthScoreInfo__ProtoDecoder.meta_jump_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            c263850AFo.LIZJ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UserHealthScoreInfo__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c263850AFo.LIZ = ((Double) dataNode.get(interfaceC21252217zR2)).doubleValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = UserHealthScoreInfo__ProtoDecoder.meta_bubble_message;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c263850AFo.LIZIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c263850AFo;
    }
}
