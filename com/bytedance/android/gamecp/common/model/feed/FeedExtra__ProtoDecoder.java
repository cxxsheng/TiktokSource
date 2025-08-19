package com.bytedance.android.gamecp.common.model.feed;

import X.C0A2Z;
import X.C1IFZ;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2384271IFa;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class FeedExtra__ProtoDecoder implements IProtoDecoder<C2384271IFa> {
    public static final C1IFZ Companion;
    public static final InterfaceC21248117ym<C2384271IFa> META;
    public static final InterfaceC21252217zR meta_banner;
    public static final InterfaceC21252217zR meta_cost;
    public static final InterfaceC21252217zR meta_has_more;
    public static final InterfaceC21252217zR meta_log_pb;
    public static final InterfaceC21252217zR meta_max_time;
    public static final InterfaceC21252217zR meta_min_time;
    public static final InterfaceC21252217zR meta_offset;
    public static final InterfaceC21252217zR meta_offset_type;
    public static final InterfaceC21252217zR meta_rank_round_banner;
    public static final InterfaceC21252217zR meta_style;
    public static final InterfaceC21252217zR meta_total;
    public static final InterfaceC21252217zR meta_unread_extra;
    public final long __Kcp__timeStamp = 1754645375772L;

    static {
        C1IFZ c1ifz = new C1IFZ();
        Companion = c1ifz;
        C21247917yk c21247917yk = new C21247917yk("offset_type", 14, C260330A2a.LIZJ, null);
        meta_offset_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("unread_extra", 11, C260390A2g.LIZJ, null);
        meta_unread_extra = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("banner", 9, new C21247617yh("webcast.api.feed.Banner"), AFLambdaS350S0000000_52.get$arr$(4));
        meta_banner = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("cost", 5, c0a2z, null);
        meta_cost = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("log_pb", 1, new C21247617yh("webcast.api.feed.FeedExtra.LogPb"), AFLambdaS350S0000000_52.get$arr$(5));
        meta_log_pb = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("min_time", 7, c0a2z, null);
        meta_min_time = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("style", 12, c0a2z, null);
        meta_style = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("total", 8, c0a2z, null);
        meta_total = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("offset", 13, c0a2z, null);
        meta_offset = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("rank_round_banner", 10, new C21247617yh("webcast.api.feed.RankRoundBanner"), AFLambdaS350S0000000_52.get$arr$(6));
        meta_rank_round_banner = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("max_time", 6, c0a2z, null);
        meta_max_time = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("has_more", 3, C260360A2d.LIZJ, null);
        meta_has_more = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk4, c21247917yk9, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk7, c21247917yk11, c21247917yk12, c21247917yk10, c21247917yk2, c21247917yk6};
        FeedExtra__ProtoDecoder$Companion$META$1 feedExtra__ProtoDecoder$Companion$META$1 = new FeedExtra__ProtoDecoder$Companion$META$1(c1ifz);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.FeedExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(C2384271IFa.class, c21247617yh, arrayList, feedExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2384271IFa decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IFZ.LIZ(flexDataNode);
    }
}
