package X;

import com.bytedance.android.livesdkapi.depend.model.live.LinkMicChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LinkMicChannelInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265550AMc {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicChannelInfo__ProtoDecoder.META;
    }

    public static LinkMicChannelInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicChannelInfo linkMicChannelInfo = new LinkMicChannelInfo();
        LinkMicChannelInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicChannelInfo__ProtoDecoder.meta_layout;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicChannelInfo.layout = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicChannelInfo__ProtoDecoder.meta_vendor;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicChannelInfo.vendor = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicChannelInfo__ProtoDecoder.meta_dimension;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicChannelInfo.dimension = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return linkMicChannelInfo;
    }
}
