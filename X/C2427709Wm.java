package X;

import com.bytedance.android.livesdk.message.model.IntentRecognitionResult__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Wm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2427709Wm {
    public static InterfaceC21248117ym LIZIZ() {
        return IntentRecognitionResult__ProtoDecoder.META;
    }

    public static C2427809Wn LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2427809Wn c2427809Wn = new C2427809Wn();
        IntentRecognitionResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = IntentRecognitionResult__ProtoDecoder.meta_intent;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2427809Wn.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = IntentRecognitionResult__ProtoDecoder.meta_result;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2427809Wn.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c2427809Wn;
    }
}
