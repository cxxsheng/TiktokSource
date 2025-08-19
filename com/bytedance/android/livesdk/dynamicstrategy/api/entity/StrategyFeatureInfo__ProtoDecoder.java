package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C0A2Y;
import X.C1607280rop;
import X.C1619700s8r;
import X.C1619710s8s;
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
public final class StrategyFeatureInfo__ProtoDecoder implements IProtoDecoder<C1619710s8s> {
    public static final C1619700s8r Companion;
    public static final InterfaceC21248117ym<C1619710s8s> META;
    public static final InterfaceC21252217zR meta_feature_data;
    public static final InterfaceC21252217zR meta_raw_feature_data;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619700s8r c1619700s8r = new C1619700s8r();
        Companion = c1619700s8r;
        C21247917yk c21247917yk = new C21247917yk("feature_data", 1, new C1607280rop(new C21247617yh("webcast.data.Feature")), AFLambdaS330S0000000_32.get$arr$(111));
        meta_feature_data = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("raw_feature_data", 2, new C1607280rop(C0A2Y.LIZJ), null);
        meta_raw_feature_data = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        StrategyFeatureInfo__ProtoDecoder$Companion$META$1 strategyFeatureInfo__ProtoDecoder$Companion$META$1 = new StrategyFeatureInfo__ProtoDecoder$Companion$META$1(c1619700s8r);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StrategyFeatureInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1619710s8s.class, c21247617yh, arrayList, strategyFeatureInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619710s8s decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619700s8r.LIZ(flexDataNode);
    }
}
