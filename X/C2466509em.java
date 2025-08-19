package X;

import com.bytedance.android.livesdk.message.model.UserStatsMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2466509em {
    public static InterfaceC21248117ym LIZIZ() {
        return UserStatsMessage__ProtoDecoder.META;
    }

    public static C2466609en LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2466609en c2466609en = new C2466609en();
        UserStatsMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UserStatsMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2466609en.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UserStatsMessage__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2466609en.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = UserStatsMessage__ProtoDecoder.meta_user_open_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2466609en.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = UserStatsMessage__ProtoDecoder.meta_action_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2466609en.d = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = UserStatsMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2466609en.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return c2466609en;
    }
}
