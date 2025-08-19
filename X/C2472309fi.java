package X;

import com.bytedance.android.livesdk.message.model.MagicGestureActivityMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09fi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2472309fi {
    public static InterfaceC21248117ym LIZIZ() {
        return MagicGestureActivityMessage__ProtoDecoder.META;
    }

    public static C2472409fj LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2472409fj c2472409fj = new C2472409fj();
        MagicGestureActivityMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MagicGestureActivityMessage__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2472409fj.a = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MagicGestureActivityMessage__ProtoDecoder.meta_effect_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2472409fj.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = MagicGestureActivityMessage__ProtoDecoder.meta_action_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2472409fj.c = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = MagicGestureActivityMessage__ProtoDecoder.meta_action_schema;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2472409fj.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = MagicGestureActivityMessage__ProtoDecoder.meta_biz_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2472409fj.e = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = MagicGestureActivityMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2472409fj.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return c2472409fj;
    }
}
