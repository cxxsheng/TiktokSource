package X;

import com.bytedance.android.livesdk.message.model.RoomHotSpotMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2426409Vz {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomHotSpotMessage__ProtoDecoder.META;
    }

    public static C1930907aa LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1930907aa c1930907aa = new C1930907aa();
        RoomHotSpotMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomHotSpotMessage__ProtoDecoder.meta_hot_sentence_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1930907aa.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomHotSpotMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1930907aa.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c1930907aa;
    }
}
