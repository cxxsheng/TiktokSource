package X;

import com.bytedance.android.livesdk.message.model.QuizResultMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09WN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WN {
    public static InterfaceC21248117ym LIZIZ() {
        return QuizResultMessage__ProtoDecoder.META;
    }

    public static C09WO LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C09WO c09wo = new C09WO();
        QuizResultMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = QuizResultMessage__ProtoDecoder.meta_quiz_result;
        if (dataNode.contains(interfaceC21252217zR)) {
            c09wo.a = (C2449109by) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = QuizResultMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c09wo.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c09wo;
    }
}
