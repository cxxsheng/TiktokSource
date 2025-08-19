package com.bytedance.android.live.base.model.feed;

import X.C0A2Z;
import X.C0AHJ;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FeedItem__ProtoDecoder implements IProtoDecoder<FeedItem> {
    public static final C0AHJ Companion;
    public static final InterfaceC21248117ym<FeedItem> META;
    public static final InterfaceC21252217zR meta_UserLiveRecord;
    public static final InterfaceC21252217zR meta_ad;
    public static final InterfaceC21252217zR meta_ad_extra;
    public static final InterfaceC21252217zR meta_appointment;
    public static final InterfaceC21252217zR meta_banner;
    public static final InterfaceC21252217zR meta_camera_type;
    public static final InterfaceC21252217zR meta_cate_cell;
    public static final InterfaceC21252217zR meta_content_category;
    public static final InterfaceC21252217zR meta_data;
    public static final InterfaceC21252217zR meta_episode;
    public static final InterfaceC21252217zR meta_is_ad;
    public static final InterfaceC21252217zR meta_is_pseudo_living;
    public static final InterfaceC21252217zR meta_is_recommend_card;
    public static final InterfaceC21252217zR meta_item_log_pb;
    public static final InterfaceC21252217zR meta_item_pitaya_param;
    public static final InterfaceC21252217zR meta_latest_watch_time;
    public static final InterfaceC21252217zR meta_live_feedback_card;
    public static final InterfaceC21252217zR meta_live_reason;
    public static final InterfaceC21252217zR meta_live_recommend_info;
    public static final InterfaceC21252217zR meta_live_source;
    public static final InterfaceC21252217zR meta_operation_banner;
    public static final InterfaceC21252217zR meta_operation_card;
    public static final InterfaceC21252217zR meta_paid_live_card;
    public static final InterfaceC21252217zR meta_placeholder;
    public static final InterfaceC21252217zR meta_rank_round_banner;
    public static final InterfaceC21252217zR meta_rid;
    public static final InterfaceC21252217zR meta_tabs;
    public static final InterfaceC21252217zR meta_tags;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_widget_guide;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AHJ c0ahj = new C0AHJ();
        Companion = c0ahj;
        C21247917yk c21247917yk = new C21247917yk("banner", 6, new C21247617yh("webcast.api.feed.Banner"), AFLambdaS301S0000000_5.get$arr$(196));
        meta_banner = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("live_reason", 13, c260390A2g, null);
        meta_live_reason = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("tags", 4, new C1607280rop(c260390A2g), null);
        meta_tags = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("cate_cell", 8, new C21247617yh("webcast.api.feed.CateCell"), AFLambdaS301S0000000_5.get$arr$(197));
        meta_cate_cell = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("type", 1, c0a2z, null);
        meta_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("ad", 5, c260390A2g, null);
        meta_ad = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("item_log_pb", 39, c260390A2g, null);
        meta_item_log_pb = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("latest_watch_time", 33, c0a2z, null);
        meta_latest_watch_time = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("episode", 16, new C21247617yh("webcast.data.Episode"), AFLambdaS301S0000000_5.get$arr$(199));
        meta_episode = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("ad_extra", 25, new C21247617yh("webcast.api.feed.AdExtra"), AFLambdaS301S0000000_5.get$arr$(194));
        meta_ad_extra = c21247917yk10;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk11 = new C21247917yk("camera_type", 36, c260330A2a, null);
        meta_camera_type = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("rid", 2, c260390A2g, null);
        meta_rid = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("operation_card", 28, new C21247617yh("webcast.api.feed.OperationCard"), AFLambdaS301S0000000_5.get$arr$(202));
        meta_operation_card = c21247917yk13;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk14 = new C21247917yk("is_ad", 24, c260360A2d, null);
        meta_is_ad = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("tabs", 11, new C1607280rop(new C21247617yh("webcast.api.setting.TabItem")), AFLambdaS301S0000000_5.get$arr$(206));
        meta_tabs = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("appointment", 18, new C21247617yh("webcast.data.Appointment"), AFLambdaS301S0000000_5.get$arr$(195));
        meta_appointment = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("operation_banner", 27, new C21247617yh("webcast.api.feed.OperationBanner"), AFLambdaS301S0000000_5.get$arr$(201));
        meta_operation_banner = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("paid_live_card", 35, new C21247617yh("webcast.data.PaidLiveData"), AFLambdaS301S0000000_5.get$arr$(203));
        meta_paid_live_card = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("live_feedback_card", 23, new C21247617yh("webcast.data.FeedbackCard"), AFLambdaS301S0000000_5.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        meta_live_feedback_card = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("item_pitaya_param", 37, c260390A2g, null);
        meta_item_pitaya_param = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("live_source", 32, c260390A2g, null);
        meta_live_source = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("live_recommend_info", 31, c260390A2g, null);
        meta_live_recommend_info = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("UserLiveRecord", 15, new C21247617yh("webcast.api.feed.ScheduledItem"), AFLambdaS301S0000000_5.get$arr$(193));
        meta_UserLiveRecord = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("widget_guide", 40, new C21247617yh("webcast.api.feed.WidgetGuide"), AFLambdaS301S0000000_5.get$arr$(207));
        meta_widget_guide = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("content_category", 30, c260330A2a, null);
        meta_content_category = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("placeholder", 14, new C21247617yh("webcast.api.feed.Placeholder"), AFLambdaS301S0000000_5.get$arr$(204));
        meta_placeholder = c21247917yk26;
        C21247917yk c21247917yk27 = new C21247917yk("is_pseudo_living", 12, c260360A2d, null);
        meta_is_pseudo_living = c21247917yk27;
        C21247917yk c21247917yk28 = new C21247917yk("is_recommend_card", 9, c260360A2d, null);
        meta_is_recommend_card = c21247917yk28;
        C21247917yk c21247917yk29 = new C21247917yk("rank_round_banner", 7, new C21247617yh("webcast.api.feed.RankRoundBanner"), AFLambdaS301S0000000_5.get$arr$(205));
        meta_rank_round_banner = c21247917yk29;
        C21247917yk c21247917yk30 = new C21247917yk("data", 3, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(198));
        meta_data = c21247917yk30;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk27, c21247917yk24, c21247917yk28, c21247917yk30, c21247917yk2, c21247917yk7, c21247917yk25, c21247917yk15, c21247917yk9, c21247917yk16, c21247917yk4, c21247917yk5, c21247917yk12, c21247917yk17, c21247917yk22, c21247917yk10, c21247917yk8, c21247917yk20, c21247917yk26, c21247917yk29, c21247917yk19, c21247917yk6, c21247917yk14, c21247917yk13, c21247917yk11, c21247917yk, c21247917yk18, c21247917yk3, c21247917yk23, c21247917yk21};
        FeedItem__ProtoDecoder$Companion$META$1 feedItem__ProtoDecoder$Companion$META$1 = new FeedItem__ProtoDecoder$Companion$META$1(c0ahj);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.FeedItem");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 30);
        META = new C21247717yi(FeedItem.class, c21247617yh, arrayList, feedItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FeedItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AHJ.LIZ(flexDataNode);
    }
}
