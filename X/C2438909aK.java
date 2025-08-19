package X;

import com.bytedance.android.livesdk.message.model.ag.RankItem;
import com.bytedance.android.livesdk.message.model.ag.RankItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09aK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2438909aK {
    public static InterfaceC21248117ym LIZIZ() {
        return RankItem__ProtoDecoder.META;
    }

    public static RankItem LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RankItem rankItem = new RankItem();
        RankItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RankItem__ProtoDecoder.meta_rank;
        if (dataNode.contains(interfaceC21252217zR)) {
            rankItem.rank = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RankItem__ProtoDecoder.meta_country;
        if (dataNode.contains(interfaceC21252217zR2)) {
            rankItem.country = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RankItem__ProtoDecoder.meta_country_img_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            rankItem.country_img_url = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RankItem__ProtoDecoder.meta_gold_medal;
        if (dataNode.contains(interfaceC21252217zR4)) {
            rankItem.gold_medal = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RankItem__ProtoDecoder.meta_silver_medal;
        if (dataNode.contains(interfaceC21252217zR5)) {
            rankItem.silver_medal = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RankItem__ProtoDecoder.meta_copper_medal;
        if (dataNode.contains(interfaceC21252217zR6)) {
            rankItem.copper_medal = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RankItem__ProtoDecoder.meta_total_medal;
        if (dataNode.contains(interfaceC21252217zR7)) {
            rankItem.total_medal = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RankItem__ProtoDecoder.meta_unique_id;
        if (dataNode.contains(interfaceC21252217zR8)) {
            rankItem.unique_id = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = RankItem__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR9)) {
            rankItem.extra = (String) dataNode.get(interfaceC21252217zR9);
        }
        return rankItem;
    }
}
