package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_Clip__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHH {
    public static InterfaceC21248117ym LIZIZ() {
        return LiveCoreSDKData_Clip__ProtoDecoder.META;
    }

    public static LiveCoreSDKData.Clip LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LiveCoreSDKData.Clip clip = new LiveCoreSDKData.Clip();
        ((ReflectiveFlexDataNode) clip.getDataNode()).setupFieldValueMapFrom(dataNode);
        LiveCoreSDKData_Clip__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveCoreSDKData_Clip__ProtoDecoder.meta_y;
        if (dataNode.contains(interfaceC21252217zR)) {
            clip.y = ((Float) dataNode.get(interfaceC21252217zR)).floatValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveCoreSDKData_Clip__ProtoDecoder.meta_x;
        if (dataNode.contains(interfaceC21252217zR2)) {
            clip.x = ((Float) dataNode.get(interfaceC21252217zR2)).floatValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LiveCoreSDKData_Clip__ProtoDecoder.meta_w;
        if (dataNode.contains(interfaceC21252217zR3)) {
            clip.w = ((Float) dataNode.get(interfaceC21252217zR3)).floatValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LiveCoreSDKData_Clip__ProtoDecoder.meta_h;
        if (dataNode.contains(interfaceC21252217zR4)) {
            clip.h = ((Float) dataNode.get(interfaceC21252217zR4)).floatValue();
        }
        return clip;
    }
}
