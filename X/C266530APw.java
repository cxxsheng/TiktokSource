package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.rank.model.CurrentRankItem;
import com.bytedance.android.livesdk.rank.model.CurrentRankItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266530APw {
    public static InterfaceC21248117ym LIZIZ() {
        return CurrentRankItem__ProtoDecoder.META;
    }

    public static CurrentRankItem LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        CurrentRankItem currentRankItem = new CurrentRankItem();
        CurrentRankItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CurrentRankItem__ProtoDecoder.meta_is_hidden;
        if (dataNode.contains(interfaceC21252217zR)) {
            currentRankItem.isHidden = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CurrentRankItem__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR2)) {
            currentRankItem.fanTicketCount = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CurrentRankItem__ProtoDecoder.meta_rank;
        if (dataNode.contains(interfaceC21252217zR3)) {
            currentRankItem.rank = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = CurrentRankItem__ProtoDecoder.meta_score_description;
        if (dataNode.contains(interfaceC21252217zR4)) {
            currentRankItem.LIZJ = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = CurrentRankItem__ProtoDecoder.meta_delta;
        if (dataNode.contains(interfaceC21252217zR5)) {
            currentRankItem.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = CurrentRankItem__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR6)) {
            currentRankItem.user = (User) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = CurrentRankItem__ProtoDecoder.meta_exactly_score;
        if (dataNode.contains(interfaceC21252217zR7)) {
            currentRankItem.exactlyScore = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = CurrentRankItem__ProtoDecoder.meta_gap_description;
        if (dataNode.contains(interfaceC21252217zR8)) {
            currentRankItem.LIZ = (String) dataNode.get(interfaceC21252217zR8);
        }
        return currentRankItem;
    }
}
