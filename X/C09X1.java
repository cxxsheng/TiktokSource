package X;

import com.bytedance.android.livesdk.message.model.LinkMicBattleTeamTaskMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBattleTeamTaskMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09X1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09X1 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattleTeamTaskMessage__ProtoDecoder.META;
    }

    public static LinkMicBattleTeamTaskMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBattleTeamTaskMessage linkMicBattleTeamTaskMessage = new LinkMicBattleTeamTaskMessage();
        ((ReflectiveFlexDataNode) linkMicBattleTeamTaskMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBattleTeamTaskMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattleTeamTaskMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicBattleTeamTaskMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return linkMicBattleTeamTaskMessage;
    }
}
