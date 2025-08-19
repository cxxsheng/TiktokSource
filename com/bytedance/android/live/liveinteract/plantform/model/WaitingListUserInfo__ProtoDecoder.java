package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C266670AQk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class WaitingListUserInfo__ProtoDecoder implements IProtoDecoder<WaitingListUserInfo> {
    public static final C266670AQk Companion;
    public static final InterfaceC21248117ym<WaitingListUserInfo> META;
    public static final InterfaceC21252217zR meta_application_has_expired;
    public static final InterfaceC21252217zR meta_application_reason;
    public static final InterfaceC21252217zR meta_apply_time_sec;
    public static final InterfaceC21252217zR meta_fuzzy_fan_ticket_str;
    public static final InterfaceC21252217zR meta_is_mutual_following;
    public static final InterfaceC21252217zR meta_last_7_days_gift_count_text;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C266670AQk c266670AQk = new C266670AQk();
        Companion = c266670AQk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("application_has_expired", 1, c260360A2d, null);
        meta_application_has_expired = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("apply_time_sec", 6, C0A2Z.LIZJ, null);
        meta_apply_time_sec = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("last_7_days_gift_count_text", 4, c260390A2g, null);
        meta_last_7_days_gift_count_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("fuzzy_fan_ticket_str", 5, c260390A2g, null);
        meta_fuzzy_fan_ticket_str = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("application_reason", 3, c260390A2g, null);
        meta_application_reason = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("is_mutual_following", 2, c260360A2d, null);
        meta_is_mutual_following = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk2};
        WaitingListUserInfo__ProtoDecoder$Companion$META$1 waitingListUserInfo__ProtoDecoder$Companion$META$1 = new WaitingListUserInfo__ProtoDecoder$Companion$META$1(c266670AQk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.WaitingListUserInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(WaitingListUserInfo.class, c21247617yh, arrayList, arrayList2, waitingListUserInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public WaitingListUserInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266670AQk.LIZ(flexDataNode);
    }
}
