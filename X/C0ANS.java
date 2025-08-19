package X;

import com.bytedance.android.live.base.model.rank.FeedRankItem__ProtoDecoder;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANS, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANS {
    public static InterfaceC21248117ym LIZIZ() {
        return FeedRankItem__ProtoDecoder.META;
    }

    public static C0ANT LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ANT c0ant = new C0ANT();
        FeedRankItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FeedRankItem__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ant.LIZ = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FeedRankItem__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ant.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FeedRankItem__ProtoDecoder.meta_rank;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0ant.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = FeedRankItem__ProtoDecoder.meta_gap_description;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0ant.LIZLLL = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = FeedRankItem__ProtoDecoder.meta_raw_ad_data;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0ant.LJ = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = FeedRankItem__ProtoDecoder.meta_room;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0ant.LJFF = (C0ANV) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = FeedRankItem__ProtoDecoder.meta_label;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c0ant.LJI = (String) dataNode.get(interfaceC21252217zR7);
        }
        return c0ant;
    }
}
