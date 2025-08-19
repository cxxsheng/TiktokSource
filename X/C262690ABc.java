package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayStreamUrl_StreamAddr__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262690ABc {
    public static ReplayStreamUrl.StreamAddr LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ReplayStreamUrl.StreamAddr streamAddr = new ReplayStreamUrl.StreamAddr();
        ((ReflectiveFlexDataNode) streamAddr.getDataNode()).setupFieldValueMapFrom(dataNode);
        ReplayStreamUrl_StreamAddr__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ReplayStreamUrl_StreamAddr__ProtoDecoder.meta_resolution_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            streamAddr.resolutionName = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ReplayStreamUrl_StreamAddr__ProtoDecoder.meta_resolution_key;
        if (dataNode.contains(interfaceC21252217zR2)) {
            streamAddr.resolutionKey = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ReplayStreamUrl_StreamAddr__ProtoDecoder.meta_tsl_pull_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            streamAddr.tslPullUrl = (String) dataNode.get(interfaceC21252217zR3);
        }
        return streamAddr;
    }
}
