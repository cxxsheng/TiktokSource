package com.bytedance.android.live.liveinteract.plantform.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C265430ALq;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UpdatePairUserData__ProtoDecoder implements IProtoDecoder<UpdatePairUserData> {
    public static final C265430ALq Companion;
    public static final InterfaceC21248117ym<UpdatePairUserData> META;
    public static final InterfaceC21252217zR meta_users;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265430ALq c265430ALq = new C265430ALq();
        Companion = c265430ALq;
        C21247917yk c21247917yk = new C21247917yk("users", 1, new C1607280rop(new C21247617yh("webcast.data.LinkmicAudiencePairUser")), AFLambdaS301S0000000_5.get$arr$(632));
        meta_users = c21247917yk;
        UpdatePairUserData__ProtoDecoder$Companion$META$1 updatePairUserData__ProtoDecoder$Companion$META$1 = new UpdatePairUserData__ProtoDecoder$Companion$META$1(c265430ALq);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.UpdatePairUserResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(UpdatePairUserData.class, c21247617yh, arrayList, arrayList2, updatePairUserData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UpdatePairUserData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265430ALq.LIZ(flexDataNode);
    }
}
