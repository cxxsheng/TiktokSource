package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C0A2Z;
import X.C1459240ny3;
import X.C1475560oON;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GetReportReasonListResponse_ReasonInfo__ProtoDecoder implements IProtoDecoder<C1459240ny3> {
    public static final C1475560oON Companion;
    public static final InterfaceC21248117ym<C1459240ny3> META;
    public static final InterfaceC21252217zR meta_reason_desc;
    public static final InterfaceC21252217zR meta_reason_id;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1475560oON c1475560oON = new C1475560oON();
        Companion = c1475560oON;
        C21247917yk c21247917yk = new C21247917yk("reason_desc", 2, C260390A2g.LIZJ, null);
        meta_reason_desc = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("reason_id", 1, C0A2Z.LIZJ, null);
        meta_reason_id = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        GetReportReasonListResponse_ReasonInfo__ProtoDecoder$Companion$META$1 getReportReasonListResponse_ReasonInfo__ProtoDecoder$Companion$META$1 = new GetReportReasonListResponse_ReasonInfo__ProtoDecoder$Companion$META$1(c1475560oON);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetReportReasonListResponse.ReasonInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1459240ny3.class, c21247617yh, arrayList, getReportReasonListResponse_ReasonInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1459240ny3 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475560oON.LIZ(flexDataNode);
    }
}
