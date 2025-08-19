package X;

import com.bytedance.android.livesdk.message.model.LinkMicBattleMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBattleMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2429009Wz {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattleMessage__ProtoDecoder.META;
    }

    public static LinkMicBattleMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBattleMessage linkMicBattleMessage = new LinkMicBattleMessage();
        ((ReflectiveFlexDataNode) linkMicBattleMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBattleMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattleMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicBattleMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return linkMicBattleMessage;
    }
}
