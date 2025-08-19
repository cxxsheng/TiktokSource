package X;

import com.bytedance.android.livesdk.message.model.VerifyDecisionMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09i8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2487309i8 {
    public static InterfaceC21248117ym LIZIZ() {
        return VerifyDecisionMessage__ProtoDecoder.META;
    }

    public static C2487409i9 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2487409i9 c2487409i9 = new C2487409i9();
        VerifyDecisionMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VerifyDecisionMessage__ProtoDecoder.meta_decision_conf;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2487409i9.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VerifyDecisionMessage__ProtoDecoder.meta_check_reason;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2487409i9.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VerifyDecisionMessage__ProtoDecoder.meta_pop_time;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2487409i9.c = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = VerifyDecisionMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2487409i9.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return c2487409i9;
    }
}
