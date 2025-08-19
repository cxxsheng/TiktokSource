package X;

import com.bytedance.android.livesdk.message.model.LinkBattleNotifyMessage;
import com.bytedance.android.livesdk.message.model.LinkBattleNotifyMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09eS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2464509eS {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkBattleNotifyMessage__ProtoDecoder.META;
    }

    public static LinkBattleNotifyMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkBattleNotifyMessage linkBattleNotifyMessage = new LinkBattleNotifyMessage();
        ((ReflectiveFlexDataNode) linkBattleNotifyMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkBattleNotifyMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkBattleNotifyMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkBattleNotifyMessage.content = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkBattleNotifyMessage__ProtoDecoder.meta_notify_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkBattleNotifyMessage.notifyType = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkBattleNotifyMessage__ProtoDecoder.meta_continue_seconds;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkBattleNotifyMessage.continueSeconds = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkBattleNotifyMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkBattleNotifyMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return linkBattleNotifyMessage;
    }
}
