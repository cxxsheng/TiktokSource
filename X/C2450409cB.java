package X;

import com.bytedance.android.livesdk.message.model.WebCastGamePVPMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09cB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2450409cB {
    public static InterfaceC21248117ym LIZIZ() {
        return WebCastGamePVPMessage__ProtoDecoder.META;
    }

    public static C2450509cC LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2450509cC c2450509cC = new C2450509cC();
        WebCastGamePVPMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = WebCastGamePVPMessage__ProtoDecoder.meta_game_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2450509cC.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = WebCastGamePVPMessage__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2450509cC.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = WebCastGamePVPMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2450509cC.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2450509cC;
    }
}
