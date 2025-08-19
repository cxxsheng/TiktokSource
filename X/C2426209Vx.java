package X;

import com.bytedance.android.livesdk.message.model.RoomAuthMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Vx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2426209Vx {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomAuthMessage__ProtoDecoder.META;
    }

    public static C1889107Li LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1889107Li c1889107Li = new C1889107Li();
        RoomAuthMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomAuthMessage__ProtoDecoder.meta_show_user_card;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1889107Li.a = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomAuthMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1889107Li.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c1889107Li;
    }
}
