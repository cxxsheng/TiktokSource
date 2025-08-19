package X;

import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_LinkmicFollowEffectContent_FollowInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2595909ze {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicGuideMessage_LinkmicFollowEffectContent_FollowInfo__ProtoDecoder.META;
    }

    public static C2596009zf LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2596009zf c2596009zf = new C2596009zf();
        LinkMicGuideMessage_LinkmicFollowEffectContent_FollowInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicGuideMessage_LinkmicFollowEffectContent_FollowInfo__ProtoDecoder.meta_target_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2596009zf.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicGuideMessage_LinkmicFollowEffectContent_FollowInfo__ProtoDecoder.meta_target_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2596009zf.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicGuideMessage_LinkmicFollowEffectContent_FollowInfo__ProtoDecoder.meta_follow_status;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2596009zf.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return c2596009zf;
    }
}
