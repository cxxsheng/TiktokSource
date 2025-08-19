package X;

import com.bytedance.android.livesdk.message.model.RankEntranceMessage;
import com.bytedance.android.livesdk.message.model.RankEntranceMessage__ProtoDecoder;
import com.bytedance.android.livesdk.rank.RankEntranceInfo;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09VY, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VY {
    public static InterfaceC21248117ym LIZIZ() {
        return RankEntranceMessage__ProtoDecoder.META;
    }

    public static RankEntranceMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RankEntranceMessage rankEntranceMessage = new RankEntranceMessage();
        RankEntranceMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RankEntranceMessage__ProtoDecoder.meta_hour_enter_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            rankEntranceMessage.rankEntranceInfo = (RankEntranceInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RankEntranceMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            rankEntranceMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return rankEntranceMessage;
    }
}
