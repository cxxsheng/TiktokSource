package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelSecretCreateMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579810r6W {
    public static C1579160r5T LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1579160r5T c1579160r5T = new C1579160r5T();
        RoomChannelSecretCreateMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomChannelSecretCreateMessage__ProtoDecoder.meta_channel_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1579160r5T.b = (C1579700r6L) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomChannelSecretCreateMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1579160r5T.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c1579160r5T;
    }
}
