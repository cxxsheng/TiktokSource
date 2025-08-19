package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_PlayInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGN {
    public static InterfaceC21248117ym LIZIZ() {
        return LiveCoreSDKData_PlayInfo__ProtoDecoder.META;
    }

    public static LiveCoreSDKData.PlayInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LiveCoreSDKData.PlayInfo playInfo = new LiveCoreSDKData.PlayInfo();
        ((ReflectiveFlexDataNode) playInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        LiveCoreSDKData_PlayInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveCoreSDKData_PlayInfo__ProtoDecoder.meta_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            playInfo.url = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveCoreSDKData_PlayInfo__ProtoDecoder.meta_quality_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            playInfo.qualitySdkKey = (String) dataNode.get(interfaceC21252217zR2);
        }
        return playInfo;
    }
}
