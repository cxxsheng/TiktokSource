package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1474100oM1;
import X.C1475590oOQ;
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
public final class GetCryptResponse__ProtoDecoder implements IProtoDecoder<C1474100oM1> {
    public static final C1475590oOQ Companion;
    public static final InterfaceC21248117ym<C1474100oM1> META;
    public static final InterfaceC21252217zR meta_crypt;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1475590oOQ c1475590oOQ = new C1475590oOQ();
        Companion = c1475590oOQ;
        C21247917yk c21247917yk = new C21247917yk("crypt", 1, new C21247617yh("webcast.open.api.GetRoomCryptResponse.Data.Crypt"), AFLambdaS328S0000000_30.get$arr$(212));
        meta_crypt = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        GetCryptResponse__ProtoDecoder$Companion$META$1 getCryptResponse__ProtoDecoder$Companion$META$1 = new GetCryptResponse__ProtoDecoder$Companion$META$1(c1475590oOQ);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetRoomCryptResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1474100oM1.class, c21247617yh, arrayList, getCryptResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1474100oM1 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475590oOQ.LIZ(flexDataNode);
    }
}
