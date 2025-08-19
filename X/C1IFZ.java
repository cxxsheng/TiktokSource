package X;

import com.bytedance.android.gamecp.common.model.feed.FeedExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFZ, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFZ {
    public static C2384271IFa LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2384271IFa c2384271IFa = new C2384271IFa();
        FeedExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FeedExtra__ProtoDecoder.meta_offset_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2384271IFa.LJIIJJI = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FeedExtra__ProtoDecoder.meta_unread_extra;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2384271IFa.LIZJ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FeedExtra__ProtoDecoder.meta_banner;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2384271IFa.LJII = (C1IFL) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = FeedExtra__ProtoDecoder.meta_cost;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2384271IFa.LIZ = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = FeedExtra__ProtoDecoder.meta_log_pb;
        if (dataNode.contains(interfaceC21252217zR5)) {
            dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = FeedExtra__ProtoDecoder.meta_min_time;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2384271IFa.LJFF = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = FeedExtra__ProtoDecoder.meta_style;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2384271IFa.LJIIIZ = ((Long) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = FeedExtra__ProtoDecoder.meta_total;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2384271IFa.LJIIIIZZ = ((Long) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = FeedExtra__ProtoDecoder.meta_offset;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c2384271IFa.LJIIJ = ((Long) dataNode.get(interfaceC21252217zR9)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = FeedExtra__ProtoDecoder.meta_rank_round_banner;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c2384271IFa.LIZIZ = (C1IFW) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = FeedExtra__ProtoDecoder.meta_max_time;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c2384271IFa.LJ = ((Long) dataNode.get(interfaceC21252217zR11)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = FeedExtra__ProtoDecoder.meta_has_more;
        if (dataNode.contains(interfaceC21252217zR12)) {
            c2384271IFa.hasMore = ((Boolean) dataNode.get(interfaceC21252217zR12)).booleanValue();
        }
        return c2384271IFa;
    }
}
