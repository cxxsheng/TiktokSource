package X;

import com.bytedance.android.livesdk.message.model.QuizBeginMessage_QuizInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2429809Xh {
    public static InterfaceC21248117ym LIZIZ() {
        return QuizBeginMessage_QuizInfo__ProtoDecoder.META;
    }

    public static C2429909Xi LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2429909Xi c2429909Xi = new C2429909Xi();
        QuizBeginMessage_QuizInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = QuizBeginMessage_QuizInfo__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2429909Xi.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = QuizBeginMessage_QuizInfo__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2429909Xi.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = QuizBeginMessage_QuizInfo__ProtoDecoder.meta_startTime;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2429909Xi.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = QuizBeginMessage_QuizInfo__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2429909Xi.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = QuizBeginMessage_QuizInfo__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2429909Xi.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        return c2429909Xi;
    }
}
