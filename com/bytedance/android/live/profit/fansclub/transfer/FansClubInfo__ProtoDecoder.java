package com.bytedance.android.live.profit.fansclub.transfer;

import X.C0A2Z;
import X.C21086817Xb;
import X.C21087017Xd;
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

/* loaded from: classes39.dex */
public final class FansClubInfo__ProtoDecoder implements IProtoDecoder<C21087017Xd> {
    public static final C21086817Xb Companion;
    public static final InterfaceC21248117ym<C21087017Xd> META;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_total_fans_count;
    public final long __Kcp__timeStamp = 1754645358937L;

    static {
        C21086817Xb c21086817Xb = new C21086817Xb();
        Companion = c21086817Xb;
        C21247917yk c21247917yk = new C21247917yk("total_fans_count", 3, C0A2Z.LIZJ, null);
        meta_total_fans_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("name", 1, C260390A2g.LIZJ, null);
        meta_name = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        FansClubInfo__ProtoDecoder$Companion$META$1 fansClubInfo__ProtoDecoder$Companion$META$1 = new FansClubInfo__ProtoDecoder$Companion$META$1(c21086817Xb);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ClubInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C21087017Xd.class, c21247617yh, arrayList, fansClubInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C21087017Xd decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C21086817Xb.LIZ(flexDataNode);
    }
}
