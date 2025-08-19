package com.bytedance.android.livesdk.gift.model;

import X.C1607280rop;
import X.C1649740svJ;
import X.C21198817qp;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PropListResult__ProtoDecoder implements IProtoDecoder<C1649740svJ> {
    public static final C21198817qp Companion;
    public static final InterfaceC21248117ym<C1649740svJ> META;
    public static final InterfaceC21252217zR meta_prop_lists;
    public final long __Kcp__timeStamp = 1754540257420L;

    public static final Type meta_prop_lists$_anonymous_() {
        return C21247217yd.LIZJ(IProp.class);
    }

    static {
        C21198817qp c21198817qp = new C21198817qp();
        Companion = c21198817qp;
        C21247917yk c21247917yk = new C21247917yk("prop_lists", 1, new C1607280rop(new C21247617yh("webcast.data.PropSummary")), new AObjectS46S0000000_43(76));
        meta_prop_lists = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        PropListResult__ProtoDecoder$Companion$META$1 propListResult__ProtoDecoder$Companion$META$1 = new PropListResult__ProtoDecoder$Companion$META$1(c21198817qp);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.prop.PropMineResult.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1649740svJ.class, c21247617yh, arrayList, propListResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1649740svJ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C21198817qp.LIZ(flexDataNode);
    }
}
