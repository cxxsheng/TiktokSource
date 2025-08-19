package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelSecretStatusMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579910r6g {
    public static C1579530r64 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1579530r64 c1579530r64 = new C1579530r64();
        RoomChannelSecretStatusMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomChannelSecretStatusMessage__ProtoDecoder.meta_SecretStatus;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1579530r64.b = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomChannelSecretStatusMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1579530r64.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c1579530r64;
    }
}
