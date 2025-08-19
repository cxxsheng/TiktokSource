package com.bytedance.android.live.profit.lottery.model;

import X.C21080817Ut;
import X.C21090017Yh;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LotteryCandidateState__ProtoDecoder implements IProtoDecoder<C21080817Ut> {
    public static final C21090017Yh Companion;
    public static final InterfaceC21248117ym<C21080817Ut> META;
    public static final InterfaceC21252217zR meta_candidate_state;
    public static final InterfaceC21252217zR meta_extra;
    public final long __Kcp__timeStamp = 1754540400008L;

    static {
        C21090017Yh c21090017Yh = new C21090017Yh();
        Companion = c21090017Yh;
        C21247917yk c21247917yk = new C21247917yk("candidate_state", 1, C260330A2a.LIZJ, null);
        meta_candidate_state = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_EXTRA, 2, C260390A2g.LIZJ, null);
        meta_extra = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        LotteryCandidateState__ProtoDecoder$Companion$META$1 lotteryCandidateState__ProtoDecoder$Companion$META$1 = new LotteryCandidateState__ProtoDecoder$Companion$META$1(c21090017Yh);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.lottery.GetCandidateStateResult.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C21080817Ut.class, c21247617yh, arrayList, lotteryCandidateState__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C21080817Ut decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C21090017Yh.LIZ(flexDataNode);
    }
}
