package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelSystemMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579950r6k {
    public static C1579130r5Q LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1579130r5Q c1579130r5Q = new C1579130r5Q();
        RoomChannelSystemMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomChannelSystemMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1579130r5Q.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return c1579130r5Q;
    }
}
