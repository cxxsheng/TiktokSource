package X;

import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384321IFf {
    public static InterfaceC21248117ym LIZIZ() {
        return FeedExtra__ProtoDecoder.META;
    }

    public static FeedExtra LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        FeedExtra feedExtra = new FeedExtra();
        FeedExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FeedExtra__ProtoDecoder.meta_offset_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            feedExtra.n = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FeedExtra__ProtoDecoder.meta_sati_param_for_pitaya;
        if (dataNode.contains(interfaceC21252217zR2)) {
            feedExtra.r = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FeedExtra__ProtoDecoder.meta_unread_extra;
        if (dataNode.contains(interfaceC21252217zR3)) {
            feedExtra.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = FeedExtra__ProtoDecoder.meta_is_backup;
        if (dataNode.contains(interfaceC21252217zR4)) {
            feedExtra.f5561t = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = FeedExtra__ProtoDecoder.meta_banner;
        if (dataNode.contains(interfaceC21252217zR5)) {
            feedExtra.j = (C264270AHe) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = FeedExtra__ProtoDecoder.meta_aggregate_column_name;
        if (dataNode.contains(interfaceC21252217zR6)) {
            feedExtra.p = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = FeedExtra__ProtoDecoder.meta_user_extra_info;
        if (dataNode.contains(interfaceC21252217zR7)) {
            feedExtra.userExtraInfo = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = FeedExtra__ProtoDecoder.meta_personal_strategy;
        if (dataNode.contains(interfaceC21252217zR8)) {
            feedExtra.w = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = FeedExtra__ProtoDecoder.meta_search_offset;
        if (dataNode.contains(interfaceC21252217zR9)) {
            feedExtra.d = ((Long) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = FeedExtra__ProtoDecoder.meta_follow_session_id;
        if (dataNode.contains(interfaceC21252217zR10)) {
            feedExtra.u = ((Long) dataNode.get(interfaceC21252217zR10)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = FeedExtra__ProtoDecoder.meta_cost;
        if (dataNode.contains(interfaceC21252217zR11)) {
            feedExtra.a = ((Long) dataNode.get(interfaceC21252217zR11)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = FeedExtra__ProtoDecoder.meta_log_pb;
        if (dataNode.contains(interfaceC21252217zR12)) {
            feedExtra.f = (C263770AFg) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = FeedExtra__ProtoDecoder.meta_min_time;
        if (dataNode.contains(interfaceC21252217zR13)) {
            feedExtra.h = ((Long) dataNode.get(interfaceC21252217zR13)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR14 = FeedExtra__ProtoDecoder.meta_need_impression_gids;
        if (dataNode.contains(interfaceC21252217zR14)) {
            feedExtra.v = (String) dataNode.get(interfaceC21252217zR14);
        }
        InterfaceC21252217zR interfaceC21252217zR15 = FeedExtra__ProtoDecoder.meta_style;
        if (dataNode.contains(interfaceC21252217zR15)) {
            feedExtra.l = ((Long) dataNode.get(interfaceC21252217zR15)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR16 = FeedExtra__ProtoDecoder.meta_total;
        if (dataNode.contains(interfaceC21252217zR16)) {
            feedExtra.k = ((Long) dataNode.get(interfaceC21252217zR16)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR17 = FeedExtra__ProtoDecoder.meta_offset;
        if (dataNode.contains(interfaceC21252217zR17)) {
            feedExtra.f5560m = ((Long) dataNode.get(interfaceC21252217zR17)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR18 = FeedExtra__ProtoDecoder.meta_rank_round_banner;
        if (dataNode.contains(interfaceC21252217zR18)) {
            feedExtra.b = (C0AH2) dataNode.get(interfaceC21252217zR18);
        }
        InterfaceC21252217zR interfaceC21252217zR19 = FeedExtra__ProtoDecoder.meta_max_time;
        if (dataNode.contains(interfaceC21252217zR19)) {
            feedExtra.g = ((Long) dataNode.get(interfaceC21252217zR19)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR20 = FeedExtra__ProtoDecoder.meta_direct_sort;
        if (dataNode.contains(interfaceC21252217zR20)) {
            feedExtra.q = ((Boolean) dataNode.get(interfaceC21252217zR20)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR21 = FeedExtra__ProtoDecoder.meta_has_more;
        if (dataNode.contains(interfaceC21252217zR21)) {
            feedExtra.hasMore = ((Boolean) dataNode.get(interfaceC21252217zR21)).booleanValue();
        }
        return feedExtra;
    }
}
