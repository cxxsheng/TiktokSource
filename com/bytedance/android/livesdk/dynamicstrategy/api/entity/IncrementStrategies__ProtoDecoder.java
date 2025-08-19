package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1607280rop;
import X.C1619780s8z;
import X.C1619790s90;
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
public final class IncrementStrategies__ProtoDecoder implements IProtoDecoder<C1619790s90> {
    public static final C1619780s8z Companion;
    public static final InterfaceC21248117ym<C1619790s90> META;
    public static final InterfaceC21252217zR meta_delete_strategies;
    public static final InterfaceC21252217zR meta_increment_strategies;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619780s8z c1619780s8z = new C1619780s8z();
        Companion = c1619780s8z;
        C21247917yk c21247917yk = new C21247917yk("increment_strategies", 1, new C1607280rop(new C21247617yh("webcast.data.StrategyRule")), AFLambdaS330S0000000_32.get$arr$(102));
        meta_increment_strategies = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("delete_strategies", 2, new C1607280rop(new C21247617yh("webcast.data.StrategyRule")), AFLambdaS330S0000000_32.get$arr$(101));
        meta_delete_strategies = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        IncrementStrategies__ProtoDecoder$Companion$META$1 incrementStrategies__ProtoDecoder$Companion$META$1 = new IncrementStrategies__ProtoDecoder$Companion$META$1(c1619780s8z);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.IncrementStrategies");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1619790s90.class, c21247617yh, arrayList, incrementStrategies__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619790s90 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619780s8z.LIZ(flexDataNode);
    }
}
