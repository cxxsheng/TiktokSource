package com.bytedance.android.live.base.model.vip;

import X.C0A2Z;
import X.C0AFR;
import X.C1607300ror;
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
public final class VipBadge__ProtoDecoder implements IProtoDecoder<VipBadge> {
    public static final C0AFR Companion;
    public static final InterfaceC21248117ym<VipBadge> META;
    public static final InterfaceC21252217zR meta_icons;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AFR c0afr = new C0AFR();
        Companion = c0afr;
        C21247917yk c21247917yk = new C21247917yk("icons", 1, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(377));
        meta_icons = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        VipBadge__ProtoDecoder$Companion$META$1 vipBadge__ProtoDecoder$Companion$META$1 = new VipBadge__ProtoDecoder$Companion$META$1(c0afr);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VIPBadge");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(VipBadge.class, c21247617yh, arrayList, vipBadge__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VipBadge decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AFR.LIZ(flexDataNode);
    }
}
