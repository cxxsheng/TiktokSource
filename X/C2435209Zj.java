package X;

import com.bytedance.android.livesdk.message.model.QuizStartMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Zj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2435209Zj {
    public static InterfaceC21248117ym LIZIZ() {
        return QuizStartMessage__ProtoDecoder.META;
    }

    public static C2435309Zk LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2435309Zk c2435309Zk = new C2435309Zk();
        QuizStartMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = QuizStartMessage__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2435309Zk.a = (Text) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = QuizStartMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2435309Zk.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c2435309Zk;
    }
}
