package X;

import com.bytedance.android.livesdk.message.model.LinkMicBattleFrontRankMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBattleFrontRankMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2428909Wy {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattleFrontRankMessage__ProtoDecoder.META;
    }

    public static LinkMicBattleFrontRankMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBattleFrontRankMessage linkMicBattleFrontRankMessage = new LinkMicBattleFrontRankMessage();
        ((ReflectiveFlexDataNode) linkMicBattleFrontRankMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBattleFrontRankMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattleFrontRankMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicBattleFrontRankMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return linkMicBattleFrontRankMessage;
    }
}
