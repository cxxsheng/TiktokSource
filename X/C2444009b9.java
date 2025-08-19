package X;

import com.bytedance.android.livesdk.message.model.OfficialRoomMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09b9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2444009b9 {
    public static InterfaceC21248117ym LIZIZ() {
        return OfficialRoomMessage__ProtoDecoder.META;
    }

    public static C07G9 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C07G9 c07g9 = new C07G9();
        OfficialRoomMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OfficialRoomMessage__ProtoDecoder.meta_official_room_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c07g9.a = (C0A1K) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OfficialRoomMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c07g9.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c07g9;
    }
}
