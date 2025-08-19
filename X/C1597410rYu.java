package X;

import com.bytedance.android.livesdk.interactivity.api.like.model.DoubleLikeDetail__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597410rYu {
    public static C1597420rYv LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1597420rYv c1597420rYv = new C1597420rYv();
        DoubleLikeDetail__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DoubleLikeDetail__ProtoDecoder.meta_seq_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1597420rYv.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DoubleLikeDetail__ProtoDecoder.meta_renewals_num;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1597420rYv.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = DoubleLikeDetail__ProtoDecoder.meta_triggers_num;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1597420rYv.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = DoubleLikeDetail__ProtoDecoder.meta_double_flag;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1597420rYv.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        return c1597420rYv;
    }
}
