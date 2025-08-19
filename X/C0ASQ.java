package X;

import com.bytedance.android.livesdk.gift.model.GameGiftData_RangeData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASQ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASQ {
    public static C0ASR LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ASR c0asr = new C0ASR();
        GameGiftData_RangeData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameGiftData_RangeData__ProtoDecoder.meta_result;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0asr.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameGiftData_RangeData__ProtoDecoder.meta_min;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0asr.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GameGiftData_RangeData__ProtoDecoder.meta_max;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0asr.LIZ = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return c0asr;
    }
}
