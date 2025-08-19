package com.bytedance.android.live.base.model.feed;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2384321IFf;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.vcloud.vctrace.BuildConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class FeedExtra__ProtoDecoder implements IProtoDecoder<FeedExtra> {
    public static final C2384321IFf Companion;
    public static final InterfaceC21248117ym<FeedExtra> META;
    public static final InterfaceC21252217zR meta_aggregate_column_name;
    public static final InterfaceC21252217zR meta_banner;
    public static final InterfaceC21252217zR meta_cost;
    public static final InterfaceC21252217zR meta_direct_sort;
    public static final InterfaceC21252217zR meta_follow_session_id;
    public static final InterfaceC21252217zR meta_has_more;
    public static final InterfaceC21252217zR meta_is_backup;
    public static final InterfaceC21252217zR meta_log_pb;
    public static final InterfaceC21252217zR meta_max_time;
    public static final InterfaceC21252217zR meta_min_time;
    public static final InterfaceC21252217zR meta_need_impression_gids;
    public static final InterfaceC21252217zR meta_offset;
    public static final InterfaceC21252217zR meta_offset_type;
    public static final InterfaceC21252217zR meta_personal_strategy;
    public static final InterfaceC21252217zR meta_rank_round_banner;
    public static final InterfaceC21252217zR meta_sati_param_for_pitaya;
    public static final InterfaceC21252217zR meta_search_offset;
    public static final InterfaceC21252217zR meta_style;
    public static final InterfaceC21252217zR meta_total;
    public static final InterfaceC21252217zR meta_unread_extra;
    public static final InterfaceC21252217zR meta_user_extra_info;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C2384321IFf c2384321IFf = new C2384321IFf();
        Companion = c2384321IFf;
        C21247917yk c21247917yk = new C21247917yk("offset_type", 14, C260330A2a.LIZJ, null);
        meta_offset_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("sati_param_for_pitaya", 18, c260390A2g, null);
        meta_sati_param_for_pitaya = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("unread_extra", 11, c260390A2g, null);
        meta_unread_extra = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("is_backup", 4, c0a2z, null);
        meta_is_backup = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("banner", 9, new C21247617yh("webcast.api.feed.Banner"), AFLambdaS301S0000000_5.get$arr$(BuildConfig.VERSION_CODE));
        meta_banner = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("aggregate_column_name", 15, c260390A2g, null);
        meta_aggregate_column_name = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("user_extra_info", 19, c260390A2g, null);
        meta_user_extra_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("personal_strategy", 25, c260390A2g, null);
        meta_personal_strategy = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("search_offset", 5000, c0a2z, null);
        meta_search_offset = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("follow_session_id", 20, c0a2z, null);
        meta_follow_session_id = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("cost", 5, c0a2z, null);
        meta_cost = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("log_pb", 1, new C21247617yh("webcast.api.feed.FeedExtra.LogPb"), AFLambdaS301S0000000_5.get$arr$(191));
        meta_log_pb = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("min_time", 7, c0a2z, null);
        meta_min_time = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("need_impression_gids", 24, c260390A2g, null);
        meta_need_impression_gids = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("style", 12, c0a2z, null);
        meta_style = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("total", 8, c0a2z, null);
        meta_total = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("offset", 13, c0a2z, null);
        meta_offset = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("rank_round_banner", 10, new C21247617yh("webcast.api.feed.RankRoundBanner"), AFLambdaS301S0000000_5.get$arr$(192));
        meta_rank_round_banner = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("max_time", 6, c0a2z, null);
        meta_max_time = c21247917yk19;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk20 = new C21247917yk("direct_sort", 17, c260360A2d, null);
        meta_direct_sort = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("has_more", 3, c260360A2d, null);
        meta_has_more = c21247917yk21;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk11, c21247917yk17, c21247917yk20, c21247917yk5, c21247917yk9, c21247917yk10, c21247917yk3, c21247917yk13, c21247917yk2, c21247917yk14, c21247917yk7, c21247917yk16, c21247917yk6, c21247917yk, c21247917yk12, c21247917yk15, c21247917yk19, c21247917yk21, c21247917yk18, c21247917yk4};
        FeedExtra__ProtoDecoder$Companion$META$1 feedExtra__ProtoDecoder$Companion$META$1 = new FeedExtra__ProtoDecoder$Companion$META$1(c2384321IFf);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.FeedExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 21);
        META = new C21247717yi(FeedExtra.class, c21247617yh, arrayList, feedExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FeedExtra decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384321IFf.LIZ(flexDataNode);
    }
}
