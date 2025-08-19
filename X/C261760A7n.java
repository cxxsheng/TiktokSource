package X;

import com.bytedance.android.livesdk.interactivity.virtualinteract.model.InteractionCommandResponse__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261760A7n {
    public static C261770A7o LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C261770A7o c261770A7o = new C261770A7o();
        InteractionCommandResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InteractionCommandResponse__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c261770A7o.LIZJ = (Text) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = InteractionCommandResponse__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c261770A7o.LIZ = (Integer) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = InteractionCommandResponse__ProtoDecoder.meta_actor_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c261770A7o.LIZIZ = (Long) dataNode.get(interfaceC21252217zR3);
        }
        return c261770A7o;
    }
}
