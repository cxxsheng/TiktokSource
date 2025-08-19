package X;

import com.bytedance.android.livesdkapi.depend.model.live.CommentPinPosition__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGD {
    public static InterfaceC21248117ym LIZIZ() {
        return CommentPinPosition__ProtoDecoder.META;
    }

    public static C0AGE LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AGE c0age = new C0AGE();
        CommentPinPosition__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommentPinPosition__ProtoDecoder.meta_y;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0age.LIZIZ = ((Double) dataNode.get(interfaceC21252217zR)).doubleValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommentPinPosition__ProtoDecoder.meta_x;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0age.LIZ = ((Double) dataNode.get(interfaceC21252217zR2)).doubleValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CommentPinPosition__ProtoDecoder.meta_event_time;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0age.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return c0age;
    }
}
