package com.bytedance.android.live.liveinteract.plantform.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C265440ALr;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PairUser__ProtoDecoder implements IProtoDecoder<PairUser> {
    public static final C265440ALr Companion;
    public static final InterfaceC21248117ym<PairUser> META;
    public static final InterfaceC21252217zR meta_guest;
    public static final InterfaceC21252217zR meta_investor;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265440ALr c265440ALr = new C265440ALr();
        Companion = c265440ALr;
        C21247917yk c21247917yk = new C21247917yk("guest", 1, new C21247617yh("webcast.data.LinkmicAudiencePairUserInfo"), AFLambdaS301S0000000_5.get$arr$(630));
        meta_guest = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("investor", 2, new C21247617yh("webcast.data.LinkmicAudiencePairUserInfo"), AFLambdaS301S0000000_5.get$arr$(631));
        meta_investor = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        PairUser__ProtoDecoder$Companion$META$1 pairUser__ProtoDecoder$Companion$META$1 = new PairUser__ProtoDecoder$Companion$META$1(c265440ALr);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicAudiencePairUser");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(PairUser.class, c21247617yh, arrayList, arrayList2, pairUser__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PairUser decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265440ALr.LIZ(flexDataNode);
    }
}
