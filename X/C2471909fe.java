package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventureCardInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage_LinkMicAdventureCardContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2471909fe {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAdventureMessage_LinkMicAdventureCardContent__ProtoDecoder.META;
    }

    public static LinkMicAdventureMessage.LinkMicAdventureCardContent LIZ(FlexDataNode dataNode) {
        List<AdventureCardInfo> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicAdventureMessage.LinkMicAdventureCardContent linkMicAdventureCardContent = new LinkMicAdventureMessage.LinkMicAdventureCardContent();
        ((ReflectiveFlexDataNode) linkMicAdventureCardContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicAdventureMessage_LinkMicAdventureCardContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAdventureMessage_LinkMicAdventureCardContent__ProtoDecoder.meta_from_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicAdventureCardContent.fromUser = (AdventureUserInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicAdventureMessage_LinkMicAdventureCardContent__ProtoDecoder.meta_to_user;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicAdventureCardContent.toUser = (AdventureUserInfo) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicAdventureMessage_LinkMicAdventureCardContent__ProtoDecoder.meta_card_list;
        if (dataNode.contains(interfaceC21252217zR3)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR3);
        } else {
            if (linkMicAdventureCardContent.cardList == null) {
                arrayList = new ArrayList<>();
            }
            return linkMicAdventureCardContent;
        }
        linkMicAdventureCardContent.cardList = arrayList;
        return linkMicAdventureCardContent;
    }
}
