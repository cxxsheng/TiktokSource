package com.bytedance.android.live.anchorlink.network.model;

import X.C0AML;
import X.C0AMM;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RivalsLogPbExtra__ProtoDecoder implements IProtoDecoder<C0AMM> {
    public static final C0AML Companion;
    public static final InterfaceC21248117ym<C0AMM> META;
    public static final InterfaceC21252217zR meta_log_pb;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AML c0aml = new C0AML();
        Companion = c0aml;
        C21247917yk c21247917yk = new C21247917yk("log_pb", 1, new C21247617yh("webcast.api.linkmic.RivalsResponse.RivalsExtra.LogPb"), AFLambdaS301S0000000_5.get$arr$(162));
        meta_log_pb = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        RivalsLogPbExtra__ProtoDecoder$Companion$META$1 rivalsLogPbExtra__ProtoDecoder$Companion$META$1 = new RivalsLogPbExtra__ProtoDecoder$Companion$META$1(c0aml);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.RivalsResponse.RivalsExtra");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C0AMM.class, c21247617yh, arrayList, rivalsLogPbExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AMM decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AML.LIZ(flexDataNode);
    }
}
