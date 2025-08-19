package X;

import com.bytedance.android.livesdk.message.model.LinkMicBattleFinishMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBattleFinishMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2428809Wx {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattleFinishMessage__ProtoDecoder.META;
    }

    public static LinkMicBattleFinishMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBattleFinishMessage linkMicBattleFinishMessage = new LinkMicBattleFinishMessage();
        ((ReflectiveFlexDataNode) linkMicBattleFinishMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBattleFinishMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattleFinishMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicBattleFinishMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return linkMicBattleFinishMessage;
    }
}
