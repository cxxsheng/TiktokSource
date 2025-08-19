package com.bytedance.android.live.base.model.dynamic;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2384491IFw;
import X.C2384501IFx;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class DynamicHistory__ProtoDecoder implements IProtoDecoder<C2384501IFx> {
    public static final C2384491IFw Companion;
    public static final InterfaceC21248117ym<C2384501IFx> META;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_fold_count;
    public static final InterfaceC21252217zR meta_fold_max_time;
    public static final InterfaceC21252217zR meta_is_hide;
    public static final InterfaceC21252217zR meta_moment_list;
    public static final InterfaceC21252217zR meta_record_list;
    public static final InterfaceC21252217zR meta_replay_list;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_total_user;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_unpublish_moment_list;
    public static final InterfaceC21252217zR meta_unpublish_replay_list;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C2384491IFw c2384491IFw = new C2384491IFw();
        Companion = c2384491IFw;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("start_time", 1, c0a2z, null);
        meta_start_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("end_time", 2, c0a2z, null);
        meta_end_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room_id", 3, c0a2z, null);
        meta_room_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 4, C260390A2g.LIZJ, null);
        meta_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("is_hide", 5, C260360A2d.LIZJ, null);
        meta_is_hide = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("moment_list", 6, new C1607280rop(new C21247617yh("webcast.api.moment.VideoFragment")), AFLambdaS350S0000000_52.get$arr$(13));
        meta_moment_list = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("record_list", 7, new C1607280rop(new C21247617yh("webcast.api.moment.VideoFragment")), AFLambdaS350S0000000_52.get$arr$(14));
        meta_record_list = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("replay_list", 8, new C1607280rop(new C21247617yh("webcast.api.moment.VideoFragment")), AFLambdaS350S0000000_52.get$arr$(15));
        meta_replay_list = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("total_user", 9, c0a2z, null);
        meta_total_user = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("unpublish_moment_list", 10, new C1607280rop(new C21247617yh("webcast.api.moment.VideoFragment")), AFLambdaS350S0000000_52.get$arr$(16));
        meta_unpublish_moment_list = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("unpublish_replay_list", 11, new C1607280rop(new C21247617yh("webcast.api.moment.VideoFragment")), AFLambdaS350S0000000_52.get$arr$(17));
        meta_unpublish_replay_list = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("type", 12, C260330A2a.LIZJ, null);
        meta_type = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("fold_count", 13, c0a2z, null);
        meta_fold_count = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("fold_max_time", 14, c0a2z, null);
        meta_fold_max_time = c21247917yk14;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk6, c21247917yk2, c21247917yk11, c21247917yk4, c21247917yk12, c21247917yk7, c21247917yk, c21247917yk13, c21247917yk8, c21247917yk9, c21247917yk10, c21247917yk14};
        DynamicHistory__ProtoDecoder$Companion$META$1 dynamicHistory__ProtoDecoder$Companion$META$1 = new DynamicHistory__ProtoDecoder$Companion$META$1(c2384491IFw);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.moment.HistoryPrecipitationDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        META = new C21247717yi(C2384501IFx.class, c21247617yh, arrayList, dynamicHistory__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2384501IFx decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384491IFw.LIZ(flexDataNode);
    }
}
