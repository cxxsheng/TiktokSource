package X;

import com.bytedance.android.live.anchorlink.network.model.MultiChannelData;
import com.bytedance.android.live.anchorlink.network.model.MultiChannelData__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262190A9e {
    public static InterfaceC21248117ym LIZIZ() {
        return MultiChannelData__ProtoDecoder.META;
    }

    public static MultiChannelData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MultiChannelData multiChannelData = new MultiChannelData();
        ((ReflectiveFlexDataNode) multiChannelData.getDataNode()).setupFieldValueMapFrom(dataNode);
        MultiChannelData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MultiChannelData__ProtoDecoder.meta_multi_channel_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            multiChannelData.multiChannel = (MultiChannelInfo) dataNode.get(interfaceC21252217zR);
        }
        return multiChannelData;
    }
}
