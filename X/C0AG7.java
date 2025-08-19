package X;

import com.bytedance.android.livesdkapi.depend.model.live.QuizExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AG7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AG7 {
    public static InterfaceC21248117ym LIZIZ() {
        return QuizExtra__ProtoDecoder.META;
    }

    public static C0AG8 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AG8 c0ag8 = new C0AG8();
        QuizExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = QuizExtra__ProtoDecoder.meta_quiz_infos;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ag8.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c0ag8;
    }
}
