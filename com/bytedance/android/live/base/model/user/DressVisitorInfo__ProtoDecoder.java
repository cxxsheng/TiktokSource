package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C955760arz;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DressVisitorInfo__ProtoDecoder implements IProtoDecoder<DressVisitorInfo> {
    public static final C955760arz Companion;
    public static final InterfaceC21248117ym<DressVisitorInfo> META;
    public static final InterfaceC21252217zR meta_achievement_type;
    public static final InterfaceC21252217zR meta_button_status;
    public static final InterfaceC21252217zR meta_jump_schema;
    public static final InterfaceC21252217zR meta_statistic;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C955760arz c955760arz = new C955760arz();
        Companion = c955760arz;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("button_status", 1, c260330A2a, null);
        meta_button_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("statistic", 2, new C21247617yh("webcast.api.user.DressVisitorInfo.VisitorStatistic"), AFLambdaS320S0000000_22.get$arr$(164));
        meta_statistic = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("achievement_type", 3, c260330A2a, null);
        meta_achievement_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("jump_schema", 4, C260390A2g.LIZJ, null);
        meta_jump_schema = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk, c21247917yk4};
        DressVisitorInfo__ProtoDecoder$Companion$META$1 dressVisitorInfo__ProtoDecoder$Companion$META$1 = new DressVisitorInfo__ProtoDecoder$Companion$META$1(c955760arz);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.DressVisitorInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(DressVisitorInfo.class, c21247617yh, arrayList, dressVisitorInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public DressVisitorInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C955760arz.LIZ(flexDataNode);
    }
}
