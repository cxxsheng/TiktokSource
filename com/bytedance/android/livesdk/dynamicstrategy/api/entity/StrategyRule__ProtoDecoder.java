package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C0A2Z;
import X.C1607280rop;
import X.C1619760s8x;
import X.C1619770s8y;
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
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class StrategyRule__ProtoDecoder implements IProtoDecoder<C1619770s8y> {
    public static final C1619760s8x Companion;
    public static final InterfaceC21248117ym<C1619770s8y> META;
    public static final InterfaceC21252217zR meta_default_value;
    public static final InterfaceC21252217zR meta_features;
    public static final InterfaceC21252217zR meta_rule_details;
    public static final InterfaceC21252217zR meta_rule_type;
    public static final InterfaceC21252217zR meta_strategy_id;
    public static final InterfaceC21252217zR meta_strategy_name;
    public static final InterfaceC21252217zR meta_strategy_status;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619760s8x c1619760s8x = new C1619760s8x();
        Companion = c1619760s8x;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("strategy_id", 1, c0a2z, null);
        meta_strategy_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("strategy_name", 2, C260390A2g.LIZJ, null);
        meta_strategy_name = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("strategy_status", 8, c260330A2a, null);
        meta_strategy_status = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rule_type", 6, c260330A2a, null);
        meta_rule_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("version", 7, c0a2z, null);
        meta_version = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("features", 3, new C1607280rop(new C21247617yh("webcast.data.Feature")), AFLambdaS330S0000000_32.get$arr$(115));
        meta_features = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("rule_details", 5, new C1607280rop(new C21247617yh("webcast.data.RuleDetail")), AFLambdaS330S0000000_32.get$arr$(116));
        meta_rule_details = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("default_value", 4, new C21247617yh("webcast.data.DefaultResult"), AFLambdaS330S0000000_32.get$arr$(114));
        meta_default_value = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk4, c21247917yk, c21247917yk3, c21247917yk7, c21247917yk8, c21247917yk5, c21247917yk2};
        StrategyRule__ProtoDecoder$Companion$META$1 strategyRule__ProtoDecoder$Companion$META$1 = new StrategyRule__ProtoDecoder$Companion$META$1(c1619760s8x);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StrategyRule");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(C1619770s8y.class, c21247617yh, arrayList, strategyRule__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619770s8y decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619760s8x.LIZ(flexDataNode);
    }
}
