package X;

import com.bytedance.android.livesdkapi.depend.model.live.PreviewSwitch;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewSwitch__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AH4, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AH4 {
    public static InterfaceC21248117ym LIZIZ() {
        return PreviewSwitch__ProtoDecoder.META;
    }

    public static PreviewSwitch LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PreviewSwitch previewSwitch = new PreviewSwitch();
        ((ReflectiveFlexDataNode) previewSwitch.getDataNode()).setupFieldValueMapFrom(dataNode);
        PreviewSwitch__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PreviewSwitch__ProtoDecoder.meta_extend_area;
        if (dataNode.contains(interfaceC21252217zR)) {
            previewSwitch.extendArea = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PreviewSwitch__ProtoDecoder.meta_dynamic_label;
        if (dataNode.contains(interfaceC21252217zR2)) {
            previewSwitch.dynamicLabel = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PreviewSwitch__ProtoDecoder.meta_preview_guide;
        if (dataNode.contains(interfaceC21252217zR3)) {
            previewSwitch.previewGuide = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = PreviewSwitch__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR4)) {
            previewSwitch.title = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = PreviewSwitch__ProtoDecoder.meta_assist_label;
        if (dataNode.contains(interfaceC21252217zR5)) {
            previewSwitch.assistLabel = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        return previewSwitch;
    }
}
