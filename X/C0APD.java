package X;

import com.bytedance.android.livesdkapi.message.HoverInfo;
import com.bytedance.android.livesdkapi.message.HoverInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0APD {
    public static InterfaceC21248117ym LIZIZ() {
        return HoverInfo__ProtoDecoder.META;
    }

    public static HoverInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        HoverInfo hoverInfo = new HoverInfo();
        HoverInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HoverInfo__ProtoDecoder.meta_duration_threshold;
        if (dataNode.contains(interfaceC21252217zR)) {
            hoverInfo.durationThreshold = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = HoverInfo__ProtoDecoder.meta_is_hover;
        if (dataNode.contains(interfaceC21252217zR2)) {
            hoverInfo.isHover = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = HoverInfo__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR3)) {
            hoverInfo.duration = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = HoverInfo__ProtoDecoder.meta_priority;
        if (dataNode.contains(interfaceC21252217zR4)) {
            hoverInfo.priority = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = HoverInfo__ProtoDecoder.meta_duration_involve_display_time;
        if (dataNode.contains(interfaceC21252217zR5)) {
            hoverInfo.durationInvolveDisplayTime = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        return hoverInfo;
    }
}
