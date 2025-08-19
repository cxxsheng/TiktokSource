package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1607280rop;
import X.C1619740s8v;
import X.C1619750s8w;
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
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class StrategyInfo__ProtoDecoder implements IProtoDecoder<C1619750s8w> {
    public static final C1619740s8v Companion;
    public static final InterfaceC21248117ym<C1619750s8w> META;
    public static final InterfaceC21252217zR meta_full_strategies;
    public static final InterfaceC21252217zR meta_increment_strategies;
    public static final InterfaceC21252217zR meta_response_type;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619740s8v c1619740s8v = new C1619740s8v();
        Companion = c1619740s8v;
        C21247917yk c21247917yk = new C21247917yk("response_type", 3, C260330A2a.LIZJ, null);
        meta_response_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("full_strategies", 2, new C1607280rop(new C21247617yh("webcast.data.StrategyRule")), AFLambdaS330S0000000_32.get$arr$(112));
        meta_full_strategies = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("increment_strategies", 1, new C21247617yh("webcast.data.IncrementStrategies"), AFLambdaS330S0000000_32.get$arr$(113));
        meta_increment_strategies = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        StrategyInfo__ProtoDecoder$Companion$META$1 strategyInfo__ProtoDecoder$Companion$META$1 = new StrategyInfo__ProtoDecoder$Companion$META$1(c1619740s8v);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StrategyInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1619750s8w.class, c21247617yh, arrayList, strategyInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619750s8w decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619740s8v.LIZ(flexDataNode);
    }
}
