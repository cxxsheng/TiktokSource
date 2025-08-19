package X;

import com.bytedance.android.livesdk.message.model.LinkMicBattleEndPunishMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBattleEndPunishMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Ww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2428709Ww {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattleEndPunishMessage__ProtoDecoder.META;
    }

    public static LinkMicBattleEndPunishMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBattleEndPunishMessage linkMicBattleEndPunishMessage = new LinkMicBattleEndPunishMessage();
        ((ReflectiveFlexDataNode) linkMicBattleEndPunishMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBattleEndPunishMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattleEndPunishMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicBattleEndPunishMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return linkMicBattleEndPunishMessage;
    }
}
