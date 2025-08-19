package X;

import com.bytedance.android.livesdk.interactivity.virtualinteract.model.CreateActorResponse__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261780A7p {
    public static C261790A7q LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C261790A7q c261790A7q = new C261790A7q();
        CreateActorResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CreateActorResponse__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c261790A7q.LIZJ = (Text) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CreateActorResponse__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c261790A7q.LIZ = (Integer) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CreateActorResponse__ProtoDecoder.meta_fail_reason;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c261790A7q.LJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = CreateActorResponse__ProtoDecoder.meta_fail_to_create;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c261790A7q.LIZLLL = (Boolean) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = CreateActorResponse__ProtoDecoder.meta_actor_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c261790A7q.LIZIZ = (Long) dataNode.get(interfaceC21252217zR5);
        }
        return c261790A7q;
    }
}
