package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_Display__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHB {
    public static InterfaceC21248117ym LIZIZ() {
        return LiveCoreSDKData_Display__ProtoDecoder.META;
    }

    public static LiveCoreSDKData.Display LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LiveCoreSDKData.Display display = new LiveCoreSDKData.Display();
        ((ReflectiveFlexDataNode) display.getDataNode()).setupFieldValueMapFrom(dataNode);
        LiveCoreSDKData_Display__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveCoreSDKData_Display__ProtoDecoder.meta_scale_width;
        if (dataNode.contains(interfaceC21252217zR)) {
            display.scaleWidth = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveCoreSDKData_Display__ProtoDecoder.meta_scale_height;
        if (dataNode.contains(interfaceC21252217zR2)) {
            display.scaleHeight = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return display;
    }
}
