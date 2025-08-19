package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2384461IFt;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class BroadcastConfig__ProtoDecoder implements IProtoDecoder<BroadcastConfig> {
    public static final C2384461IFt Companion;
    public static final InterfaceC21248117ym<BroadcastConfig> META;
    public static final InterfaceC21252217zR meta_appointment_id;
    public static final InterfaceC21252217zR meta_next_scheduled_time;
    public static final InterfaceC21252217zR meta_scheduled_days;
    public static final InterfaceC21252217zR meta_scheduled_master_switch;
    public static final InterfaceC21252217zR meta_scheduled_notice_switch;
    public static final InterfaceC21252217zR meta_scheduled_notice_switch_display;
    public static final InterfaceC21252217zR meta_scheduled_profile_switch;
    public static final InterfaceC21252217zR meta_scheduled_time;
    public static final InterfaceC21252217zR meta_scheduled_time_text;
    public static final InterfaceC21252217zR meta_scheduled_week_days;
    public static final InterfaceC21252217zR meta_subscribe_status;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C2384461IFt c2384461IFt = new C2384461IFt();
        Companion = c2384461IFt;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("scheduled_notice_switch_display", 6, c260330A2a, null);
        meta_scheduled_notice_switch_display = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("next_scheduled_time", 11, c0a2z, null);
        meta_next_scheduled_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("scheduled_notice_switch", 7, c260330A2a, null);
        meta_scheduled_notice_switch = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("scheduled_profile_switch", 2, c260330A2a, null);
        meta_scheduled_profile_switch = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("subscribe_status", 8, C260360A2d.LIZJ, null);
        meta_subscribe_status = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("scheduled_days", 4, c260330A2a, null);
        meta_scheduled_days = c21247917yk6;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("scheduled_time_text", 5, c260390A2g, null);
        meta_scheduled_time_text = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("appointment_id", 9, c0a2z, null);
        meta_appointment_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("scheduled_time", 3, c260390A2g, null);
        meta_scheduled_time = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("scheduled_week_days", 10, new C1607280rop(c260330A2a), null);
        meta_scheduled_week_days = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("scheduled_master_switch", 1, c260330A2a, null);
        meta_scheduled_master_switch = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk3, c21247917yk, c21247917yk5, c21247917yk6, c21247917yk7, c21247917yk10, c21247917yk2, c21247917yk8, c21247917yk9, c21247917yk4};
        BroadcastConfig__ProtoDecoder$Companion$META$1 broadcastConfig__ProtoDecoder$Companion$META$1 = new BroadcastConfig__ProtoDecoder$Companion$META$1(c2384461IFt);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.BroadcastConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(BroadcastConfig.class, c21247617yh, arrayList, arrayList2, broadcastConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BroadcastConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384461IFt.LIZ(flexDataNode);
    }
}
