package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_AnchorGuideInfoItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2595509za {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicGuideMessage_AnchorGuideInfoItem__ProtoDecoder.META;
    }

    public static LinkMicGuideMessage.AnchorGuideInfoItem LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicGuideMessage.AnchorGuideInfoItem anchorGuideInfoItem = new LinkMicGuideMessage.AnchorGuideInfoItem();
        ((ReflectiveFlexDataNode) anchorGuideInfoItem.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicGuideMessage_AnchorGuideInfoItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicGuideMessage_AnchorGuideInfoItem__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            anchorGuideInfoItem.content = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicGuideMessage_AnchorGuideInfoItem__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR2)) {
            anchorGuideInfoItem.iconModel = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return anchorGuideInfoItem;
    }
}
