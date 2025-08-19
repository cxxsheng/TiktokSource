package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarBizSkin;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarBizSkin__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AEO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AEO {
    public static InterfaceC21248117ym LIZIZ() {
        return ToolbarBizSkin__ProtoDecoder.META;
    }

    public static ToolbarBizSkin LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ToolbarBizSkin toolbarBizSkin = new ToolbarBizSkin();
        ((ReflectiveFlexDataNode) toolbarBizSkin.getDataNode()).setupFieldValueMapFrom(dataNode);
        ToolbarBizSkin__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ToolbarBizSkin__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            toolbarBizSkin.icon = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        return toolbarBizSkin;
    }
}
