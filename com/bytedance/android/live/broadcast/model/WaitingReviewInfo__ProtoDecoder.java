package com.bytedance.android.live.broadcast.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2551709sW;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class WaitingReviewInfo__ProtoDecoder implements IProtoDecoder<WaitingReviewInfo> {
    public static final C2551709sW Companion;
    public static final InterfaceC21248117ym<WaitingReviewInfo> META;
    public static final InterfaceC21252217zR meta_audit_content;
    public static final InterfaceC21252217zR meta_audit_status;
    public static final InterfaceC21252217zR meta_cur_wait_cnt;
    public static final InterfaceC21252217zR meta_rule_info;
    public static final InterfaceC21252217zR meta_to_wait_time;
    public static final InterfaceC21252217zR meta_total_queue_cnt;
    public final long __Kcp__timeStamp = 1754645549138L;

    static {
        C2551709sW c2551709sW = new C2551709sW();
        Companion = c2551709sW;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("audit_status", 4, c0a2z, null);
        meta_audit_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("audit_content", 5, C260390A2g.LIZJ, null);
        meta_audit_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("total_queue_cnt", 3, c0a2z, null);
        meta_total_queue_cnt = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rule_info", 6, new C1607280rop(new C21247617yh("webcast.api.review.AuditResponse.RuleInfo")), AFLambdaS301S0000000_5.get$arr$(448));
        meta_rule_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("cur_wait_cnt", 1, c0a2z, null);
        meta_cur_wait_cnt = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("to_wait_time", 2, c0a2z, null);
        meta_to_wait_time = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk6};
        WaitingReviewInfo__ProtoDecoder$Companion$META$1 waitingReviewInfo__ProtoDecoder$Companion$META$1 = new WaitingReviewInfo__ProtoDecoder$Companion$META$1(c2551709sW);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.review.AuditResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(WaitingReviewInfo.class, c21247617yh, arrayList, waitingReviewInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public WaitingReviewInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2551709sW.LIZ(flexDataNode);
    }
}
