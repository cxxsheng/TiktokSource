package X;

import com.bytedance.android.livesdk.message.model.GameInviteMessage_SwitchExtraBase__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2425009Vl {
    public static InterfaceC21248117ym LIZIZ() {
        return GameInviteMessage_SwitchExtraBase__ProtoDecoder.META;
    }

    public static C2425109Vm LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2425109Vm c2425109Vm = new C2425109Vm();
        GameInviteMessage_SwitchExtraBase__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameInviteMessage_SwitchExtraBase__ProtoDecoder.meta_schema_for_check;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2425109Vm.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c2425109Vm;
    }
}
