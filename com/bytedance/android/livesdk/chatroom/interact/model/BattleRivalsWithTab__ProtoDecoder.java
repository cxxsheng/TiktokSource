package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0A2Z;
import X.C0ARQ;
import X.C0ARR;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleRivalsWithTab__ProtoDecoder implements IProtoDecoder<C0ARR> {
    public static final C0ARQ Companion;
    public static final InterfaceC21248117ym<C0ARR> META;
    public static final InterfaceC21252217zR meta_default_group;
    public static final InterfaceC21252217zR meta_group_rivals;
    public static final InterfaceC21252217zR meta_rivals;
    public static final InterfaceC21252217zR meta_tab;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARQ c0arq = new C0ARQ();
        Companion = c0arq;
        C21247917yk c21247917yk = new C21247917yk("default_group", 4, C260330A2a.LIZJ, null);
        meta_default_group = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("group_rivals", 3, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.api.battle.RivalsRecommendResponse.GroupRivals")), AFLambdaS301S0000000_5.get$arr$(730));
        meta_group_rivals = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rivals", 1, new C1607280rop(new C21247617yh("webcast.data.BattleRival")), AFLambdaS301S0000000_5.get$arr$(731));
        meta_rivals = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("tab", 2, new C21247617yh("webcast.api.battle.Tab"), AFLambdaS301S0000000_5.get$arr$(732));
        meta_tab = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk3};
        BattleRivalsWithTab__ProtoDecoder$Companion$META$1 battleRivalsWithTab__ProtoDecoder$Companion$META$1 = new BattleRivalsWithTab__ProtoDecoder$Companion$META$1(c0arq);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsRecommendResponse.TabRivals");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C0ARR.class, c21247617yh, arrayList, battleRivalsWithTab__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ARR decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARQ.LIZ(flexDataNode);
    }
}
