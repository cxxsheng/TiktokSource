package X;

import com.bytedance.android.livesdk.interactivity.like.api.DiggResult__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261740A7l {
    public static C261750A7m LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C261750A7m c261750A7m = new C261750A7m();
        DiggResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DiggResult__ProtoDecoder.meta_double_flag_v2;
        if (dataNode.contains(interfaceC21252217zR)) {
            c261750A7m.LIZIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DiggResult__ProtoDecoder.meta_double_flag;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c261750A7m.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        return c261750A7m;
    }
}
