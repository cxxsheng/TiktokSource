package X;

import com.bytedance.android.livesdk.message.model.GameInviteMessage_SwitchExtraForOpen__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Vn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2425209Vn {
    public static InterfaceC21248117ym LIZIZ() {
        return GameInviteMessage_SwitchExtraForOpen__ProtoDecoder.META;
    }

    public static C2425309Vo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2425309Vo c2425309Vo = new C2425309Vo();
        GameInviteMessage_SwitchExtraForOpen__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameInviteMessage_SwitchExtraForOpen__ProtoDecoder.meta_schema_for_open;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2425309Vo.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c2425309Vo;
    }
}
