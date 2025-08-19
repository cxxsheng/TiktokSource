package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.DiggMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2536009pz {
    public static InterfaceC21248117ym LIZIZ() {
        return DiggMessage__ProtoDecoder.META;
    }

    public static C2536709q6 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2536709q6 c2536709q6 = new C2536709q6();
        DiggMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DiggMessage__ProtoDecoder.meta_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2536709q6.a = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DiggMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2536709q6.b = (User) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = DiggMessage__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2536709q6.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = DiggMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2536709q6.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return c2536709q6;
    }
}
