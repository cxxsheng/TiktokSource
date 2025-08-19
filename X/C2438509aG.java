package X;

import com.bytedance.android.livesdk.message.model.ToolBarExclusionComponent;
import com.bytedance.android.livesdk.message.model.ToolBarExclusionComponent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09aG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2438509aG {
    public static InterfaceC21248117ym LIZIZ() {
        return ToolBarExclusionComponent__ProtoDecoder.META;
    }

    public static ToolBarExclusionComponent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ToolBarExclusionComponent toolBarExclusionComponent = new ToolBarExclusionComponent();
        ((ReflectiveFlexDataNode) toolBarExclusionComponent.getDataNode()).setupFieldValueMapFrom(dataNode);
        ToolBarExclusionComponent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ToolBarExclusionComponent__ProtoDecoder.meta_component_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            toolBarExclusionComponent.id = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ToolBarExclusionComponent__ProtoDecoder.meta_op_type_anchor;
        if (dataNode.contains(interfaceC21252217zR2)) {
            toolBarExclusionComponent.anchorOpType = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ToolBarExclusionComponent__ProtoDecoder.meta_op_type_audience;
        if (dataNode.contains(interfaceC21252217zR3)) {
            toolBarExclusionComponent.audienceOpType = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return toolBarExclusionComponent;
    }
}
