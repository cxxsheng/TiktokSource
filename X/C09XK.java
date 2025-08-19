package X;

import com.bytedance.android.livesdk.message.model.ag.LinkInfo;
import com.bytedance.android.livesdk.message.model.ag.StatsParam;
import com.bytedance.android.livesdk.message.model.ag.VideoBigCard;
import com.bytedance.android.livesdk.message.model.ag.VideoBigCard__ProtoDecoder;
import com.bytedance.android.livesdk.message.model.ag.VideoCardSize;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09XK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09XK {
    public static InterfaceC21248117ym LIZIZ() {
        return VideoBigCard__ProtoDecoder.META;
    }

    public static VideoBigCard LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VideoBigCard videoBigCard = new VideoBigCard();
        VideoBigCard__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VideoBigCard__ProtoDecoder.meta_card_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            videoBigCard.card_type = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VideoBigCard__ProtoDecoder.meta_cover_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            videoBigCard.cover_url = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VideoBigCard__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR3)) {
            videoBigCard.title = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = VideoBigCard__ProtoDecoder.meta_sub_title;
        if (dataNode.contains(interfaceC21252217zR4)) {
            videoBigCard.sub_title = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = VideoBigCard__ProtoDecoder.meta_corner_mark;
        if (dataNode.contains(interfaceC21252217zR5)) {
            videoBigCard.corner_mark = (VideoBigCard.CornerMark) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = VideoBigCard__ProtoDecoder.meta_video_size;
        if (dataNode.contains(interfaceC21252217zR6)) {
            videoBigCard.video_size = (VideoCardSize) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = VideoBigCard__ProtoDecoder.meta_background_url;
        if (dataNode.contains(interfaceC21252217zR7)) {
            videoBigCard.background_url = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = VideoBigCard__ProtoDecoder.meta_unique_id;
        if (dataNode.contains(interfaceC21252217zR8)) {
            videoBigCard.unique_id = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = VideoBigCard__ProtoDecoder.meta_stats_param;
        if (dataNode.contains(interfaceC21252217zR9)) {
            videoBigCard.stats_param = (StatsParam) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = VideoBigCard__ProtoDecoder.meta_video_source;
        if (dataNode.contains(interfaceC21252217zR10)) {
            videoBigCard.video_source = (String) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = VideoBigCard__ProtoDecoder.meta_is_match;
        if (dataNode.contains(interfaceC21252217zR11)) {
            videoBigCard.is_match = ((Boolean) dataNode.get(interfaceC21252217zR11)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = VideoBigCard__ProtoDecoder.meta_link_info;
        if (dataNode.contains(interfaceC21252217zR12)) {
            videoBigCard.link_info = (LinkInfo) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = VideoBigCard__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR13)) {
            videoBigCard.extra = (String) dataNode.get(interfaceC21252217zR13);
        }
        return videoBigCard;
    }
}
