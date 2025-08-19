package X;

import com.bytedance.android.livesdk.message.model.ag.LinkInfo;
import com.bytedance.android.livesdk.message.model.ag.LinkInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09XJ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09XJ {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkInfo__ProtoDecoder.META;
    }

    public static LinkInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkInfo linkInfo = new LinkInfo();
        LinkInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkInfo__ProtoDecoder.meta_link_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkInfo.link_type = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkInfo__ProtoDecoder.meta_link_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkInfo.link_url = (String) dataNode.get(interfaceC21252217zR2);
        }
        return linkInfo;
    }
}
