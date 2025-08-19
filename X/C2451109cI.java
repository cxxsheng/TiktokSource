package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.SkyEyeAnchorSetMessage;
import com.bytedance.android.livesdk.message.model.SkyEyeAnchorSetMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09cI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2451109cI {
    public static InterfaceC21248117ym LIZIZ() {
        return SkyEyeAnchorSetMessage__ProtoDecoder.META;
    }

    public static SkyEyeAnchorSetMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        SkyEyeAnchorSetMessage skyEyeAnchorSetMessage = new SkyEyeAnchorSetMessage();
        ((ReflectiveFlexDataNode) skyEyeAnchorSetMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        SkyEyeAnchorSetMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SkyEyeAnchorSetMessage__ProtoDecoder.meta_title_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            skyEyeAnchorSetMessage.titleImage = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = SkyEyeAnchorSetMessage__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR2)) {
            skyEyeAnchorSetMessage.title = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = SkyEyeAnchorSetMessage__ProtoDecoder.meta_top_tip;
        if (dataNode.contains(interfaceC21252217zR3)) {
            skyEyeAnchorSetMessage.topTip = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = SkyEyeAnchorSetMessage__ProtoDecoder.meta_bottom_tip;
        if (dataNode.contains(interfaceC21252217zR4)) {
            skyEyeAnchorSetMessage.bottomTip = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = SkyEyeAnchorSetMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            skyEyeAnchorSetMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return skyEyeAnchorSetMessage;
    }
}
