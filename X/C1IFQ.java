package X;

import com.bytedance.android.gamecp.common.model.live.RankUser__ProtoDecoder;
import com.bytedance.android.gamecp.host_api.model.ImageModelLive;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFQ, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFQ {
    public static C1IFR LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1IFR c1ifr = new C1IFR();
        RankUser__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RankUser__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1ifr.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RankUser__ProtoDecoder.meta_rank;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1ifr.LIZJ = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RankUser__ProtoDecoder.meta_user_avatar;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1ifr.LIZIZ = (ImageModelLive) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RankUser__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1ifr.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        return c1ifr;
    }
}
