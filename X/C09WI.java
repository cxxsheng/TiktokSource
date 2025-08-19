package X;

import com.bytedance.android.livesdk.message.model.QuizChangeData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09WI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WI {
    public static InterfaceC21248117ym LIZIZ() {
        return QuizChangeData__ProtoDecoder.META;
    }

    public static C09WJ LIZ(FlexDataNode dataNode) {
        List<C2438109aC> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C09WJ c09wj = new C09WJ();
        QuizChangeData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = QuizChangeData__ProtoDecoder.meta_quiz_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c09wj.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = QuizChangeData__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c09wj.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = QuizChangeData__ProtoDecoder.meta_options;
        if (dataNode.contains(interfaceC21252217zR3)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR3);
        } else {
            if (c09wj.LIZJ == null) {
                arrayList = new ArrayList<>();
            }
            return c09wj;
        }
        c09wj.LIZJ = arrayList;
        return c09wj;
    }
}
