package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1475650oOW;
import X.C1475690oOa;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CheckIndividualPlayerResponse__ProtoDecoder implements IProtoDecoder<C1475690oOa> {
    public static final C1475650oOW Companion;
    public static final InterfaceC21248117ym<C1475690oOa> META;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1475650oOW c1475650oOW = new C1475650oOW();
        Companion = c1475650oOW;
        C21247917yk c21247917yk = new C21247917yk("status", 1, C260360A2d.LIZJ, null);
        meta_status = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        CheckIndividualPlayerResponse__ProtoDecoder$Companion$META$1 checkIndividualPlayerResponse__ProtoDecoder$Companion$META$1 = new CheckIndividualPlayerResponse__ProtoDecoder$Companion$META$1(c1475650oOW);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.IsIndividualPlayerResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1475690oOa.class, c21247617yh, arrayList, checkIndividualPlayerResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475690oOa decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475650oOW.LIZ(flexDataNode);
    }
}
