package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_Quality__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHC {
    public static InterfaceC21248117ym LIZIZ() {
        return LiveCoreSDKData_Quality__ProtoDecoder.META;
    }

    public static LiveCoreSDKData.Quality LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LiveCoreSDKData.Quality quality = new LiveCoreSDKData.Quality();
        ((ReflectiveFlexDataNode) quality.getDataNode()).setupFieldValueMapFrom(dataNode);
        LiveCoreSDKData_Quality__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveCoreSDKData_Quality__ProtoDecoder.meta_sdk_key;
        if (dataNode.contains(interfaceC21252217zR)) {
            quality.sdkKey = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveCoreSDKData_Quality__ProtoDecoder.meta_fps;
        if (dataNode.contains(interfaceC21252217zR2)) {
            quality.fps = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LiveCoreSDKData_Quality__ProtoDecoder.meta_v_codec;
        if (dataNode.contains(interfaceC21252217zR3)) {
            quality.encodeFormat = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LiveCoreSDKData_Quality__ProtoDecoder.meta_resolution;
        if (dataNode.contains(interfaceC21252217zR4)) {
            quality.resolution = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LiveCoreSDKData_Quality__ProtoDecoder.meta_additional_content;
        if (dataNode.contains(interfaceC21252217zR5)) {
            quality.subName = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LiveCoreSDKData_Quality__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR6)) {
            quality.level = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LiveCoreSDKData_Quality__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR7)) {
            quality.name = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LiveCoreSDKData_Quality__ProtoDecoder.meta_disable;
        if (dataNode.contains(interfaceC21252217zR8)) {
            quality.disable = ((Integer) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        return quality;
    }
}
