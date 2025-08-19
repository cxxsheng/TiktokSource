package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1459260ny5;
import X.C1475570oOO;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GetReportReasonListResponse__ProtoDecoder implements IProtoDecoder<C1459260ny5> {
    public static final C1475570oOO Companion;
    public static final InterfaceC21248117ym<C1459260ny5> META;
    public static final InterfaceC21252217zR meta_list;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1475570oOO c1475570oOO = new C1475570oOO();
        Companion = c1475570oOO;
        C21247917yk c21247917yk = new C21247917yk("list", 1, new C1607280rop(new C21247617yh("webcast.open.api.GetReportReasonListResponse.ReasonInfo")), AFLambdaS328S0000000_30.get$arr$(213));
        meta_list = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        GetReportReasonListResponse__ProtoDecoder$Companion$META$1 getReportReasonListResponse__ProtoDecoder$Companion$META$1 = new GetReportReasonListResponse__ProtoDecoder$Companion$META$1(c1475570oOO);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetReportReasonListResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1459260ny5.class, c21247617yh, arrayList, getReportReasonListResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1459260ny5 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475570oOO.LIZ(flexDataNode);
    }
}
