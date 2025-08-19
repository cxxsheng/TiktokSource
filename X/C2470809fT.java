package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.model.interact.GiftIcon;
import com.bytedance.android.livesdk.chatroom.model.interact.GiftIcon__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09fT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2470809fT {
    public static InterfaceC21248117ym LIZIZ() {
        return GiftIcon__ProtoDecoder.META;
    }

    public static GiftIcon LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GiftIcon giftIcon = new GiftIcon();
        GiftIcon__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GiftIcon__ProtoDecoder.meta_gift_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            giftIcon.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GiftIcon__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR2)) {
            giftIcon.LIZIZ = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return giftIcon;
    }
}
