package com.bytedance.android.livesdk.gift.relay.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C267150ASg;
import X.C267160ASh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FreeCellData__ProtoDecoder implements IProtoDecoder<C267160ASh> {
    public static final C267150ASg Companion;
    public static final InterfaceC21248117ym<C267160ASh> META;
    public static final InterfaceC21252217zR meta_contribute_most_coins;
    public static final InterfaceC21252217zR meta_contribute_most_user;
    public static final InterfaceC21252217zR meta_distance_from_previous_one;
    public static final InterfaceC21252217zR meta_free_cell_length;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_index_in_day_ranklist;
    public static final InterfaceC21252217zR meta_is_double;
    public static final InterfaceC21252217zR meta_is_freeze;
    public static final InterfaceC21252217zR meta_time_double_end_ms;
    public static final InterfaceC21252217zR meta_time_end_ms;
    public static final InterfaceC21252217zR meta_time_freeze_end_ms;
    public static final InterfaceC21252217zR meta_time_now_ms;
    public static final InterfaceC21252217zR meta_time_start_ms;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C267150ASg c267150ASg = new C267150ASg();
        Companion = c267150ASg;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("time_end_ms", 5, c0a2z, null);
        meta_time_end_ms = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("contribute_most_coins", 10, c0a2z, null);
        meta_contribute_most_coins = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("time_freeze_end_ms", 3, c0a2z, null);
        meta_time_freeze_end_ms = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("contribute_most_user", 9, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1061));
        meta_contribute_most_user = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("index_in_day_ranklist", 12, c0a2z, null);
        meta_index_in_day_ranklist = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("time_start_ms", 2, c0a2z, null);
        meta_time_start_ms = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("time_double_end_ms", 4, c0a2z, null);
        meta_time_double_end_ms = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("gift_id", 13, c0a2z, null);
        meta_gift_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("time_now_ms", 1, c0a2z, null);
        meta_time_now_ms = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("free_cell_length", 6, c0a2z, null);
        meta_free_cell_length = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("distance_from_previous_one", 11, c0a2z, null);
        meta_distance_from_previous_one = c21247917yk11;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk12 = new C21247917yk("is_double", 8, c260360A2d, null);
        meta_is_double = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("is_freeze", 7, c260360A2d, null);
        meta_is_freeze = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk13, c21247917yk2, c21247917yk6, c21247917yk12, c21247917yk8, c21247917yk10, c21247917yk11, c21247917yk7, c21247917yk9, c21247917yk, c21247917yk4, c21247917yk3, c21247917yk5};
        FreeCellData__ProtoDecoder$Companion$META$1 freeCellData__ProtoDecoder$Companion$META$1 = new FreeCellData__ProtoDecoder$Companion$META$1(c267150ASg);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FreeCellData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247717yi(C267160ASh.class, c21247617yh, arrayList, freeCellData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C267160ASh decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C267150ASg.LIZ(flexDataNode);
    }
}
