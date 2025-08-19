package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1607280rop;
import X.C1619720s8t;
import X.C1619730s8u;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomStrategyInfo__ProtoDecoder implements IProtoDecoder<C1619730s8u> {
    public static final C1619720s8t Companion;
    public static final InterfaceC21248117ym<C1619730s8u> META;
    public static final InterfaceC21252217zR meta_room_strategies;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619720s8t c1619720s8t = new C1619720s8t();
        Companion = c1619720s8t;
        C21247917yk c21247917yk = new C21247917yk("room_strategies", 1, new C1607280rop(new C21247617yh("webcast.data.StrategyRule")), AFLambdaS330S0000000_32.get$arr$(109));
        meta_room_strategies = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        RoomStrategyInfo__ProtoDecoder$Companion$META$1 roomStrategyInfo__ProtoDecoder$Companion$META$1 = new RoomStrategyInfo__ProtoDecoder$Companion$META$1(c1619720s8t);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomStrategyInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1619730s8u.class, c21247617yh, arrayList, roomStrategyInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619730s8u decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619720s8t.LIZ(flexDataNode);
    }
}
