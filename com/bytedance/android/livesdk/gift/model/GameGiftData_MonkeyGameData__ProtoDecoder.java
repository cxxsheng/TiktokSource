package com.bytedance.android.livesdk.gift.model;

import X.C0ASO;
import X.C0ASP;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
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
public final class GameGiftData_MonkeyGameData__ProtoDecoder implements IProtoDecoder<C0ASP> {
    public static final C0ASO Companion;
    public static final InterfaceC21248117ym<C0ASP> META;
    public static final InterfaceC21252217zR meta_addend;
    public static final InterfaceC21252217zR meta_anchor_rank_best_score;
    public static final InterfaceC21252217zR meta_anchor_rank_best_user_name;
    public static final InterfaceC21252217zR meta_best_score_self;
    public static final InterfaceC21252217zR meta_multiplier;
    public static final InterfaceC21252217zR meta_rangeMap;
    public static final InterfaceC21252217zR meta_seed;
    public static final InterfaceC21252217zR meta_token;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ASO c0aso = new C0ASO();
        Companion = c0aso;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("anchor_rank_best_score", 7, c260330A2a, null);
        meta_anchor_rank_best_score = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("addend", 2, c260330A2a, null);
        meta_addend = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("best_score_self", 8, c260330A2a, null);
        meta_best_score_self = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("multiplier", 1, c260330A2a, null);
        meta_multiplier = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("token", 4, c260390A2g, null);
        meta_token = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("anchor_rank_best_user_name", 6, c260390A2g, null);
        meta_anchor_rank_best_user_name = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("seed", 3, c260330A2a, null);
        meta_seed = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("rangeMap", 5, new C1607280rop(new C21247617yh("webcast.data.GameGiftData.MonkeyData.Range")), AFLambdaS301S0000000_5.get$arr$(1021));
        meta_rangeMap = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk4, c21247917yk6, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk8, c21247917yk5};
        GameGiftData_MonkeyGameData__ProtoDecoder$Companion$META$1 gameGiftData_MonkeyGameData__ProtoDecoder$Companion$META$1 = new GameGiftData_MonkeyGameData__ProtoDecoder$Companion$META$1(c0aso);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameGiftData.MonkeyData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(C0ASP.class, c21247617yh, arrayList, gameGiftData_MonkeyGameData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ASP decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ASO.LIZ(flexDataNode);
    }
}
