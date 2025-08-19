package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_CameraHorizontalPosition__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264120AGp {
    public static InterfaceC21248117ym LIZIZ() {
        return LiveCoreSDKData_CameraHorizontalPosition__ProtoDecoder.META;
    }

    public static LiveCoreSDKData.CameraHorizontalPosition LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LiveCoreSDKData.CameraHorizontalPosition cameraHorizontalPosition = new LiveCoreSDKData.CameraHorizontalPosition();
        ((ReflectiveFlexDataNode) cameraHorizontalPosition.getDataNode()).setupFieldValueMapFrom(dataNode);
        LiveCoreSDKData_CameraHorizontalPosition__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveCoreSDKData_CameraHorizontalPosition__ProtoDecoder.meta_y;
        if (dataNode.contains(interfaceC21252217zR)) {
            cameraHorizontalPosition.y = ((Float) dataNode.get(interfaceC21252217zR)).floatValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveCoreSDKData_CameraHorizontalPosition__ProtoDecoder.meta_x;
        if (dataNode.contains(interfaceC21252217zR2)) {
            cameraHorizontalPosition.x = ((Float) dataNode.get(interfaceC21252217zR2)).floatValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LiveCoreSDKData_CameraHorizontalPosition__ProtoDecoder.meta_w;
        if (dataNode.contains(interfaceC21252217zR3)) {
            cameraHorizontalPosition.w = ((Float) dataNode.get(interfaceC21252217zR3)).floatValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LiveCoreSDKData_CameraHorizontalPosition__ProtoDecoder.meta_h;
        if (dataNode.contains(interfaceC21252217zR4)) {
            cameraHorizontalPosition.h = ((Float) dataNode.get(interfaceC21252217zR4)).floatValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LiveCoreSDKData_CameraHorizontalPosition__ProtoDecoder.meta_anchor;
        if (dataNode.contains(interfaceC21252217zR5)) {
            cameraHorizontalPosition.anchor = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        return cameraHorizontalPosition;
    }
}
