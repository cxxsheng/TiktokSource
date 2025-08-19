package X;

import com.bytedance.android.livesdk.chatroom.msgboard.DressListTextConfig;
import com.bytedance.android.livesdk.chatroom.msgboard.DressListTextConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AXx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268620AXx {
    public static DressListTextConfig LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        DressListTextConfig dressListTextConfig = new DressListTextConfig();
        DressListTextConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DressListTextConfig__ProtoDecoder.meta_input_box_cb_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            dressListTextConfig.inputBoxCbText = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DressListTextConfig__ProtoDecoder.meta_input_box_cover_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            dressListTextConfig.inputBoxCoverText = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = DressListTextConfig__ProtoDecoder.meta_badge_title;
        if (dataNode.contains(interfaceC21252217zR3)) {
            dressListTextConfig.badgeTitle = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = DressListTextConfig__ProtoDecoder.meta_purchase_text;
        if (dataNode.contains(interfaceC21252217zR4)) {
            dressListTextConfig.purchaseText = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = DressListTextConfig__ProtoDecoder.meta_input_box_badge_text;
        if (dataNode.contains(interfaceC21252217zR5)) {
            dressListTextConfig.inputBoxBadgeText = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = DressListTextConfig__ProtoDecoder.meta_dress_title;
        if (dataNode.contains(interfaceC21252217zR6)) {
            dressListTextConfig.dressTitle = (String) dataNode.get(interfaceC21252217zR6);
        }
        return dressListTextConfig;
    }
}
