package X;

import com.bytedance.android.livesdk.message.model.ToolbarItemMessage_ToolbarItemBehaviourParam__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09W7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09W7 {
    public static InterfaceC21248117ym LIZIZ() {
        return ToolbarItemMessage_ToolbarItemBehaviourParam__ProtoDecoder.META;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.01dB, X.09W8] */
    public static C09W8 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ?? r2 = new C418201dB() { // from class: X.09W8
        };
        ToolbarItemMessage_ToolbarItemBehaviourParam__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ToolbarItemMessage_ToolbarItemBehaviourParam__ProtoDecoder.meta_behaviour_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            r2.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ToolbarItemMessage_ToolbarItemBehaviourParam__ProtoDecoder.meta_values;
        if (dataNode.contains(interfaceC21252217zR2)) {
            r2.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return r2;
    }
}
