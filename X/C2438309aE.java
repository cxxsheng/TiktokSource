package X;

import com.bytedance.android.livesdk.message.model.PinCommentResult__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09aE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2438309aE {
    public static InterfaceC21248117ym LIZIZ() {
        return PinCommentResult__ProtoDecoder.META;
    }

    public static C2438409aF LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2438409aF c2438409aF = new C2438409aF();
        PinCommentResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PinCommentResult__ProtoDecoder.meta_event_time;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2438409aF.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PinCommentResult__ProtoDecoder.meta_new_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2438409aF.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c2438409aF;
    }
}
