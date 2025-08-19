package X;

import com.bytedance.android.livesdk.message.model.HotRoomMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.HotRoomInfo;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09gP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2476609gP {
    public static InterfaceC21248117ym LIZIZ() {
        return HotRoomMessage__ProtoDecoder.META;
    }

    public static C2476709gQ LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2476709gQ c2476709gQ = new C2476709gQ();
        HotRoomMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HotRoomMessage__ProtoDecoder.meta_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2476709gQ.a = (HotRoomInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = HotRoomMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2476709gQ.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c2476709gQ;
    }
}
