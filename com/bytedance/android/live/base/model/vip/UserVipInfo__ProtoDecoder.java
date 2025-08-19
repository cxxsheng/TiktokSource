package com.bytedance.android.live.base.model.vip;

import X.C0A2Z;
import X.C0AGP;
import X.C1607300ror;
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
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UserVipInfo__ProtoDecoder implements IProtoDecoder<UserVipInfo> {
    public static final C0AGP Companion;
    public static final InterfaceC21248117ym<UserVipInfo> META;
    public static final InterfaceC21252217zR meta_badge;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_privileges;
    public static final InterfaceC21252217zR meta_remaining_days;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_target_consume;
    public static final InterfaceC21252217zR meta_total_consume;
    public static final InterfaceC21252217zR meta_vip_level;
    public static final InterfaceC21252217zR meta_vip_level_name;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGP c0agp = new C0AGP();
        Companion = c0agp;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("end_time", 5, c0a2z, null);
        meta_end_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("privileges", 10, new C1607300ror(c0a2z, C260360A2d.LIZJ), null);
        meta_privileges = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("start_time", 4, c0a2z, null);
        meta_start_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("badge", 9, new C21247617yh("webcast.data.VIPBadge"), AFLambdaS301S0000000_5.get$arr$(376));
        meta_badge = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("total_consume", 7, c0a2z, null);
        meta_total_consume = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("status", 3, C260330A2a.LIZJ, null);
        meta_status = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("vip_level", 1, c0a2z, null);
        meta_vip_level = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("vip_level_name", 2, C260390A2g.LIZJ, null);
        meta_vip_level_name = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("remaining_days", 6, c0a2z, null);
        meta_remaining_days = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("target_consume", 8, c0a2z, null);
        meta_target_consume = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk, c21247917yk10, c21247917yk7, c21247917yk8, c21247917yk9, c21247917yk5, c21247917yk6};
        UserVipInfo__ProtoDecoder$Companion$META$1 userVipInfo__ProtoDecoder$Companion$META$1 = new UserVipInfo__ProtoDecoder$Companion$META$1(c0agp);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.UserVIPInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(UserVipInfo.class, c21247617yh, arrayList, userVipInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UserVipInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGP.LIZ(flexDataNode);
    }
}
