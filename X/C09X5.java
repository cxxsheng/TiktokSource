package X;

import com.bytedance.android.livesdk.message.model.RankInfo;
import com.bytedance.android.livesdk.message.model.RankInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09X5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09X5 {
    public static InterfaceC21248117ym LIZIZ() {
        return RankInfo__ProtoDecoder.META;
    }

    public static RankInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RankInfo rankInfo = new RankInfo();
        RankInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RankInfo__ProtoDecoder.meta_rank_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            rankInfo.rankType = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RankInfo__ProtoDecoder.meta_rank;
        if (dataNode.contains(interfaceC21252217zR2)) {
            rankInfo.rank = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return rankInfo;
    }
}
