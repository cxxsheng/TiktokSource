package com.bytedance.android.livesdk.interactivity.api.entity;

import X.C0A2Z;
import X.C1583620rCf;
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
public final class RiskAdviseSyncData__ProtoDecoder implements IProtoDecoder<RiskAdviseSyncData> {
    public static final C1583620rCf Companion;
    public static final InterfaceC21248117ym<RiskAdviseSyncData> META;
    public static final InterfaceC21252217zR meta_advise_text;
    public static final InterfaceC21252217zR meta_create_time;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1583620rCf c1583620rCf = new C1583620rCf();
        Companion = c1583620rCf;
        C21247917yk c21247917yk = new C21247917yk("create_time", 1, C0A2Z.LIZJ, null);
        meta_create_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("advise_text", 2, new C21247617yh("webcast.data.Text"), AFLambdaS330S0000000_32.get$arr$(249));
        meta_advise_text = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RiskAdviseSyncData__ProtoDecoder$Companion$META$1 riskAdviseSyncData__ProtoDecoder$Companion$META$1 = new RiskAdviseSyncData__ProtoDecoder$Companion$META$1(c1583620rCf);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RiskAdviseSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(RiskAdviseSyncData.class, c21247617yh, arrayList, riskAdviseSyncData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RiskAdviseSyncData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1583620rCf.LIZ(flexDataNode);
    }
}
