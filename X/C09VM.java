package X;

import com.bytedance.android.livesdk.rank.RankEntranceInfo;
import com.bytedance.android.livesdk.rank.RankEntranceResponse;
import com.bytedance.android.livesdk.rank.RankEntranceResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09VM, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VM {
    public static InterfaceC21248117ym LIZIZ() {
        return RankEntranceResponse__ProtoDecoder.META;
    }

    public static RankEntranceResponse LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RankEntranceResponse rankEntranceResponse = new RankEntranceResponse();
        RankEntranceResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RankEntranceResponse__ProtoDecoder.meta_hour_enter_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            rankEntranceResponse.entranceData = (RankEntranceInfo) dataNode.get(interfaceC21252217zR);
        }
        return rankEntranceResponse;
    }
}
