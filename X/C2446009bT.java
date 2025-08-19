package X;

import com.bytedance.android.livesdk.message.model.LinkMicBattleTaskMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09bT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2446009bT {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattleTaskMessage__ProtoDecoder.META;
    }

    public static C2446109bU LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2446109bU c2446109bU = new C2446109bU();
        LinkMicBattleTaskMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattleTaskMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2446109bU.b = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicBattleTaskMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2446109bU.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        C2446209bV c2446209bV = new C2446209bV();
        c2446109bU.a = c2446209bV;
        c2446209bV.LIZ = c2446109bU.b;
        return c2446109bU;
    }
}
