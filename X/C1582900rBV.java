package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunction__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582900rBV {
    public static InputFunction LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        InputFunction inputFunction = new InputFunction();
        InputFunction__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InputFunction__ProtoDecoder.meta_carrier_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            inputFunction.functionId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = InputFunction__ProtoDecoder.meta_priority;
        if (dataNode.contains(interfaceC21252217zR2)) {
            inputFunction.priority = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = InputFunction__ProtoDecoder.meta_carrier_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            inputFunction.type = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return inputFunction;
    }
}
