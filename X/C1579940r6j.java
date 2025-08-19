package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelDisbandMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579940r6j {
    public static C1579140r5R LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1579140r5R c1579140r5R = new C1579140r5R();
        RoomChannelDisbandMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomChannelDisbandMessage__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1579140r5R.b = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomChannelDisbandMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1579140r5R.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c1579140r5R;
    }
}
