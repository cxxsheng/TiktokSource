package X;

import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_AnchorGuideInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2595409zZ {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicGuideMessage_AnchorGuideInfo__ProtoDecoder.META;
    }

    public static LinkMicGuideMessage.AnchorGuideInfo LIZ(FlexDataNode dataNode) {
        List<LinkMicGuideMessage.AnchorGuideInfoItem> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicGuideMessage.AnchorGuideInfo anchorGuideInfo = new LinkMicGuideMessage.AnchorGuideInfo();
        ((ReflectiveFlexDataNode) anchorGuideInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicGuideMessage_AnchorGuideInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicGuideMessage_AnchorGuideInfo__ProtoDecoder.meta_infoList;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (anchorGuideInfo.infoItems == null) {
                arrayList = new ArrayList<>();
            }
            return anchorGuideInfo;
        }
        anchorGuideInfo.infoItems = arrayList;
        return anchorGuideInfo;
    }
}
