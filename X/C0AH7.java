package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AH7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AH7 {
    public static InterfaceC21248117ym LIZIZ() {
        return LiveCoreSDKData__ProtoDecoder.META;
    }

    public static LiveCoreSDKData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LiveCoreSDKData liveCoreSDKData = new LiveCoreSDKData();
        ((ReflectiveFlexDataNode) liveCoreSDKData.getDataNode()).setupFieldValueMapFrom(dataNode);
        LiveCoreSDKData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveCoreSDKData__ProtoDecoder.meta_pull_data;
        if (dataNode.contains(interfaceC21252217zR)) {
            liveCoreSDKData.pullData = (LiveCoreSDKData.PullData) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveCoreSDKData__ProtoDecoder.meta_push_data;
        if (dataNode.contains(interfaceC21252217zR2)) {
            liveCoreSDKData.pushData = (LiveCoreSDKData.PushData) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LiveCoreSDKData__ProtoDecoder.meta_size;
        if (dataNode.contains(interfaceC21252217zR3)) {
            liveCoreSDKData.size = (String) dataNode.get(interfaceC21252217zR3);
        }
        return liveCoreSDKData;
    }
}
