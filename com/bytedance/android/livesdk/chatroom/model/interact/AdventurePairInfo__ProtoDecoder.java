package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C265640AMl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AdventurePairInfo__ProtoDecoder implements IProtoDecoder<AdventurePairInfo> {
    public static final C265640AMl Companion;
    public static final InterfaceC21248117ym<AdventurePairInfo> META;
    public static final InterfaceC21252217zR meta_call_status;
    public static final InterfaceC21252217zR meta_caller_user_id;
    public static final InterfaceC21252217zR meta_caller_user_open_id;
    public static final InterfaceC21252217zR meta_from_user;
    public static final InterfaceC21252217zR meta_next_stage_score;
    public static final InterfaceC21252217zR meta_pair_id;
    public static final InterfaceC21252217zR meta_pair_id_str;
    public static final InterfaceC21252217zR meta_pair_status;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_stage_id;
    public static final InterfaceC21252217zR meta_stage_info;
    public static final InterfaceC21252217zR meta_to_user;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265640AMl c265640AMl = new C265640AMl();
        Companion = c265640AMl;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("pair_id", 1, c0a2z, null);
        meta_pair_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("pair_id_str", 11, c260390A2g, null);
        meta_pair_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("from_user", 2, new C21247617yh("webcast.data.AdventureUserInfo"), AFLambdaS301S0000000_5.get$arr$(860));
        meta_from_user = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("to_user", 3, new C21247617yh("webcast.data.AdventureUserInfo"), AFLambdaS301S0000000_5.get$arr$(862));
        meta_to_user = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("score", 4, c0a2z, null);
        meta_score = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("next_stage_score", 5, c0a2z, null);
        meta_next_stage_score = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("stage_id", 6, c0a2z, null);
        meta_stage_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("stage_info", 7, new C21247617yh("webcast.data.AdventureStageInfo"), AFLambdaS301S0000000_5.get$arr$(861));
        meta_stage_info = c21247917yk8;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("pair_status", 8, c260330A2a, null);
        meta_pair_status = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("call_status", 9, c260330A2a, null);
        meta_call_status = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("caller_user_id", 10, c0a2z, null);
        meta_caller_user_id = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("caller_user_open_id", 5000, c260390A2g, null);
        meta_caller_user_open_id = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk4, c21247917yk5, c21247917yk10, c21247917yk2, c21247917yk7, c21247917yk8, c21247917yk12, c21247917yk6, c21247917yk, c21247917yk11, c21247917yk3};
        AdventurePairInfo__ProtoDecoder$Companion$META$1 adventurePairInfo__ProtoDecoder$Companion$META$1 = new AdventurePairInfo__ProtoDecoder$Companion$META$1(c265640AMl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AdventurePairInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247817yj(AdventurePairInfo.class, c21247617yh, arrayList, arrayList2, adventurePairInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AdventurePairInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265640AMl.LIZ(flexDataNode);
    }
}
