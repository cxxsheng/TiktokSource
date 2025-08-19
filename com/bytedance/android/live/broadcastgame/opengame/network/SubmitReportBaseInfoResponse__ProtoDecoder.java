package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1459430nyM;
import X.C1475640oOV;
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
public final class SubmitReportBaseInfoResponse__ProtoDecoder implements IProtoDecoder<C1459430nyM> {
    public static final C1475640oOV Companion;
    public static final InterfaceC21248117ym<C1459430nyM> META;
    public static final InterfaceC21252217zR meta_report_id;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1475640oOV c1475640oOV = new C1475640oOV();
        Companion = c1475640oOV;
        C21247917yk c21247917yk = new C21247917yk("report_id", 1, C260390A2g.LIZJ, null);
        meta_report_id = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        SubmitReportBaseInfoResponse__ProtoDecoder$Companion$META$1 submitReportBaseInfoResponse__ProtoDecoder$Companion$META$1 = new SubmitReportBaseInfoResponse__ProtoDecoder$Companion$META$1(c1475640oOV);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.SubmitReportBaseInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1459430nyM.class, c21247617yh, arrayList, submitReportBaseInfoResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1459430nyM decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475640oOV.LIZ(flexDataNode);
    }
}
