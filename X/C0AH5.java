package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_ResolutionParams__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AH5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AH5 {
    public static InterfaceC21248117ym LIZIZ() {
        return LiveCoreSDKData_ResolutionParams__ProtoDecoder.META;
    }

    public static LiveCoreSDKData.ResolutionParams LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LiveCoreSDKData.ResolutionParams resolutionParams = new LiveCoreSDKData.ResolutionParams();
        ((ReflectiveFlexDataNode) resolutionParams.getDataNode()).setupFieldValueMapFrom(dataNode);
        LiveCoreSDKData_ResolutionParams__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveCoreSDKData_ResolutionParams__ProtoDecoder.meta_height;
        if (dataNode.contains(interfaceC21252217zR)) {
            resolutionParams.height = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveCoreSDKData_ResolutionParams__ProtoDecoder.meta_fps;
        if (dataNode.contains(interfaceC21252217zR2)) {
            resolutionParams.fps = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LiveCoreSDKData_ResolutionParams__ProtoDecoder.meta_min_bitrate;
        if (dataNode.contains(interfaceC21252217zR3)) {
            resolutionParams.minBitrate = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LiveCoreSDKData_ResolutionParams__ProtoDecoder.meta_default_bitrate;
        if (dataNode.contains(interfaceC21252217zR4)) {
            resolutionParams.defaultBitrate = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LiveCoreSDKData_ResolutionParams__ProtoDecoder.meta_width;
        if (dataNode.contains(interfaceC21252217zR5)) {
            resolutionParams.width = ((Long) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LiveCoreSDKData_ResolutionParams__ProtoDecoder.meta_max_bitrate;
        if (dataNode.contains(interfaceC21252217zR6)) {
            resolutionParams.maxBitrate = ((Long) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        return resolutionParams;
    }
}
