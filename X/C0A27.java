package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.RankListAwardMessage;
import com.bytedance.android.livesdk.message.model.RankListAwardMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A27, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A27 {
    public static InterfaceC21248117ym LIZIZ() {
        return RankListAwardMessage__ProtoDecoder.META;
    }

    public static RankListAwardMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RankListAwardMessage rankListAwardMessage = new RankListAwardMessage();
        ((ReflectiveFlexDataNode) rankListAwardMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        RankListAwardMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RankListAwardMessage__ProtoDecoder.meta_asset_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            rankListAwardMessage.giftAssetId = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RankListAwardMessage__ProtoDecoder.meta_effect_open;
        if (dataNode.contains(interfaceC21252217zR2)) {
            rankListAwardMessage.effectOpen = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RankListAwardMessage__ProtoDecoder.meta_rank_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            rankListAwardMessage.rankType = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RankListAwardMessage__ProtoDecoder.meta_rank;
        if (dataNode.contains(interfaceC21252217zR4)) {
            rankListAwardMessage.rank = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RankListAwardMessage__ProtoDecoder.meta_star_activity_grade_medal;
        if (dataNode.contains(interfaceC21252217zR5)) {
            rankListAwardMessage.gradeMedal = (C0ALH) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RankListAwardMessage__ProtoDecoder.meta_scheme_url;
        if (dataNode.contains(interfaceC21252217zR6)) {
            rankListAwardMessage.scheme = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RankListAwardMessage__ProtoDecoder.meta_asset_image;
        if (dataNode.contains(interfaceC21252217zR7)) {
            rankListAwardMessage.assetImage = (ImageModel) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RankListAwardMessage__ProtoDecoder.meta_play_priority;
        if (dataNode.contains(interfaceC21252217zR8)) {
            rankListAwardMessage.playPriority = ((Integer) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = RankListAwardMessage__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR9)) {
            rankListAwardMessage.text = (Text) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = RankListAwardMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR10)) {
            rankListAwardMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR10);
        }
        return rankListAwardMessage;
    }
}
