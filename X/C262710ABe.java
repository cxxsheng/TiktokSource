package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ToolbarBackgroundConfig;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ToolbarBackgroundConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262710ABe {
    public static ToolbarBackgroundConfig LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ToolbarBackgroundConfig toolbarBackgroundConfig = new ToolbarBackgroundConfig();
        ToolbarBackgroundConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ToolbarBackgroundConfig__ProtoDecoder.meta_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            toolbarBackgroundConfig.background = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ToolbarBackgroundConfig__ProtoDecoder.meta_switch;
        if (dataNode.contains(interfaceC21252217zR2)) {
            toolbarBackgroundConfig.needSwitch = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ToolbarBackgroundConfig__ProtoDecoder.meta_color;
        if (dataNode.contains(interfaceC21252217zR3)) {
            toolbarBackgroundConfig.color = (String) dataNode.get(interfaceC21252217zR3);
        }
        return toolbarBackgroundConfig;
    }
}
