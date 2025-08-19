package X;

import com.bytedance.android.livesdk.message.model.QuizResult__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09bx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2449009bx {
    public static InterfaceC21248117ym LIZIZ() {
        return QuizResult__ProtoDecoder.META;
    }

    public static C2449109by LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2449109by c2449109by = new C2449109by();
        QuizResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = QuizResult__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2449109by.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = QuizResult__ProtoDecoder.meta_result;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2449109by.LIZIZ = (Text) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = QuizResult__ProtoDecoder.meta_gain;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2449109by.LIZJ = (Text) dataNode.get(interfaceC21252217zR3);
        }
        return c2449109by;
    }
}
