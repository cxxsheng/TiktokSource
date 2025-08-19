package X;

import com.bytedance.android.live.base.model.data.DisplayControlInfo;
import com.bytedance.android.live.base.model.data.DisplayControlInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A07, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A07 {
    public static InterfaceC21248117ym LIZIZ() {
        return DisplayControlInfo__ProtoDecoder.META;
    }

    public static DisplayControlInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        DisplayControlInfo displayControlInfo = new DisplayControlInfo();
        DisplayControlInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DisplayControlInfo__ProtoDecoder.meta_show_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            displayControlInfo.showText = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DisplayControlInfo__ProtoDecoder.meta_show_icons;
        if (dataNode.contains(interfaceC21252217zR2)) {
            displayControlInfo.showIcons = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        return displayControlInfo;
    }
}
