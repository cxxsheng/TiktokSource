package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.RoomBgMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Zl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2435409Zl {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomBgMessage__ProtoDecoder.META;
    }

    public static C2435509Zm LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2435509Zm c2435509Zm = new C2435509Zm();
        RoomBgMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomBgMessage__ProtoDecoder.meta_room_background;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2435509Zm.a = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomBgMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2435509Zm.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c2435509Zm;
    }
}
