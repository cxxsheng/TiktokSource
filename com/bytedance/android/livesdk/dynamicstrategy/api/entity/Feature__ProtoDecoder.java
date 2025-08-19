package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1619800s91;
import X.C1619810s92;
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
public final class Feature__ProtoDecoder implements IProtoDecoder<C1619810s92> {
    public static final C1619800s91 Companion;
    public static final InterfaceC21248117ym<C1619810s92> META;
    public static final InterfaceC21252217zR meta_feature_source;
    public static final InterfaceC21252217zR meta_feature_timeliness;
    public static final InterfaceC21252217zR meta_feature_type;
    public static final InterfaceC21252217zR meta_feature_value;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_nfa_info;
    public static final InterfaceC21252217zR meta_refresh_interval;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619800s91 c1619800s91 = new C1619800s91();
        Companion = c1619800s91;
        C21247917yk c21247917yk = new C21247917yk("name", 1, C260390A2g.LIZJ, null);
        meta_name = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("feature_source", 2, c260330A2a, null);
        meta_feature_source = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("feature_timeliness", 3, c260330A2a, null);
        meta_feature_timeliness = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("refresh_interval", 4, c260330A2a, null);
        meta_refresh_interval = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("feature_value", 5, new C21247617yh("webcast.data.FeatureValue"), AFLambdaS330S0000000_32.get$arr$(99));
        meta_feature_value = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("feature_type", 6, c260330A2a, null);
        meta_feature_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("nfa_info", 7, new C21247617yh("webcast.data.NFA"), AFLambdaS330S0000000_32.get$arr$(100));
        meta_nfa_info = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk4, c21247917yk2, c21247917yk, c21247917yk7, c21247917yk5, c21247917yk3};
        Feature__ProtoDecoder$Companion$META$1 feature__ProtoDecoder$Companion$META$1 = new Feature__ProtoDecoder$Companion$META$1(c1619800s91);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Feature");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C1619810s92.class, c21247617yh, arrayList, feature__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619810s92 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619800s91.LIZ(flexDataNode);
    }
}
