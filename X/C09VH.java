package X;

import com.bytedance.android.livesdk.message.model.ToolbarItemMessage_ToolbarItemBehaviourParams__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09VH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VH {
    public static InterfaceC21248117ym LIZIZ() {
        return ToolbarItemMessage_ToolbarItemBehaviourParams__ProtoDecoder.META;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.09VP, X.09VT] */
    public static C09VT LIZ(FlexDataNode dataNode) {
        List<C09W8> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ?? r2 = new C09VP() { // from class: X.09VT
        };
        ToolbarItemMessage_ToolbarItemBehaviourParams__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ToolbarItemMessage_ToolbarItemBehaviourParams__ProtoDecoder.meta_key;
        if (dataNode.contains(interfaceC21252217zR)) {
            r2.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ToolbarItemMessage_ToolbarItemBehaviourParams__ProtoDecoder.meta_params;
        if (dataNode.contains(interfaceC21252217zR2)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR2);
        } else {
            if (r2.LIZIZ == null) {
                arrayList = new ArrayList<>();
            }
            return r2;
        }
        r2.LIZIZ = arrayList;
        return r2;
    }
}
