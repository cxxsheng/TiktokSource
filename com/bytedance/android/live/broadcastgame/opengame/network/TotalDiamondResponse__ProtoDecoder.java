package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C0A2Z;
import X.C1475610oOS;
import X.C1475750oOg;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class TotalDiamondResponse__ProtoDecoder implements IProtoDecoder<C1475750oOg> {
    public static final C1475610oOS Companion;
    public static final InterfaceC21248117ym<C1475750oOg> META;
    public static final InterfaceC21252217zR meta_total_diamonds;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1475610oOS c1475610oOS = new C1475610oOS();
        Companion = c1475610oOS;
        C21247917yk c21247917yk = new C21247917yk("total_diamonds", 1, C0A2Z.LIZJ, null);
        meta_total_diamonds = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        TotalDiamondResponse__ProtoDecoder$Companion$META$1 totalDiamondResponse__ProtoDecoder$Companion$META$1 = new TotalDiamondResponse__ProtoDecoder$Companion$META$1(c1475610oOS);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetTotalDiamondsResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1475750oOg.class, c21247617yh, arrayList, totalDiamondResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475750oOg decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475610oOS.LIZ(flexDataNode);
    }
}
