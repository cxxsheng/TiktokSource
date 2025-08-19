package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.plantform.model.LinkMicQuickInteract;
import com.bytedance.android.live.liveinteract.plantform.model.LinkMicQuickInteract__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AD6, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AD6 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicQuickInteract__ProtoDecoder.META;
    }

    public static LinkMicQuickInteract LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicQuickInteract linkMicQuickInteract = new LinkMicQuickInteract();
        ((ReflectiveFlexDataNode) linkMicQuickInteract.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicQuickInteract__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicQuickInteract__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicQuickInteract.text = (Text) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicQuickInteract__ProtoDecoder.meta_thanks_carousel_duration;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicQuickInteract.interactCarouselDuration = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicQuickInteract__ProtoDecoder.meta_send_gift_user;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicQuickInteract.sendGiftUser = (User) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicQuickInteract__ProtoDecoder.meta_receive_gift_user_open_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicQuickInteract.toUsedOpenID = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicQuickInteract__ProtoDecoder.meta_schema;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicQuickInteract.schema = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkMicQuickInteract__ProtoDecoder.meta_receive_gift_user_id;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkMicQuickInteract.toUsedID = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LinkMicQuickInteract__ProtoDecoder.meta_interact_type;
        if (dataNode.contains(interfaceC21252217zR7)) {
            linkMicQuickInteract.interactType = ((Integer) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LinkMicQuickInteract__ProtoDecoder.meta_thanks_content;
        if (dataNode.contains(interfaceC21252217zR8)) {
            linkMicQuickInteract.interactContent = (String) dataNode.get(interfaceC21252217zR8);
        }
        return linkMicQuickInteract;
    }
}
