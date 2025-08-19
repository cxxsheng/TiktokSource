package X;

import com.bytedance.android.livesdk.message.model.BroadcastPCUMessage;
import com.bytedance.android.livesdk.message.model.BroadcastPCUMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09as, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2442309as {
    public static InterfaceC21248117ym LIZIZ() {
        return BroadcastPCUMessage__ProtoDecoder.META;
    }

    public static BroadcastPCUMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BroadcastPCUMessage broadcastPCUMessage = new BroadcastPCUMessage();
        BroadcastPCUMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BroadcastPCUMessage__ProtoDecoder.meta_aweme_live_preview_pcu;
        if (dataNode.contains(interfaceC21252217zR)) {
            broadcastPCUMessage.aweme_live_preview_pcu = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BroadcastPCUMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            broadcastPCUMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return broadcastPCUMessage;
    }
}
