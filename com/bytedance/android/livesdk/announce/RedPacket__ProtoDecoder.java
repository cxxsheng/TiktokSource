package com.bytedance.android.livesdk.announce;

import X.C0A2Z;
import X.C0AH3;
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

/* loaded from: classes51.dex */
public final class RedPacket__ProtoDecoder implements IProtoDecoder<RedPacket> {
    public static final C0AH3 Companion;
    public static final InterfaceC21248117ym<RedPacket> META;
    public static final InterfaceC21252217zR meta_amount;
    public static final InterfaceC21252217zR meta_currency;
    public static final InterfaceC21252217zR meta_orderNo;
    public static final InterfaceC21252217zR meta_prompt;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AH3 c0ah3 = new C0AH3();
        Companion = c0ah3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("orderNo", 1, c260390A2g, null);
        meta_orderNo = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("amount", 2, C0A2Z.LIZJ, null);
        meta_amount = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("currency", 3, c260390A2g, null);
        meta_currency = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("prompt", 4, c260390A2g, null);
        meta_prompt = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3, c21247917yk4};
        RedPacket__ProtoDecoder$Companion$META$1 redPacket__ProtoDecoder$Companion$META$1 = new RedPacket__ProtoDecoder$Companion$META$1(c0ah3);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.appointment.RedPacket");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(RedPacket.class, c21247617yh, arrayList, redPacket__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RedPacket decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AH3.LIZ(flexDataNode);
    }
}
