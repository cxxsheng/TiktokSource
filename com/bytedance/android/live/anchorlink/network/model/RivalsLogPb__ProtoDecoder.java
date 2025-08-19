package com.bytedance.android.live.anchorlink.network.model;

import X.C0A2Z;
import X.C0AMN;
import X.C0AMO;
import X.C1607300ror;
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
public final class RivalsLogPb__ProtoDecoder implements IProtoDecoder<C0AMO> {
    public static final C0AMN Companion;
    public static final InterfaceC21248117ym<C0AMO> META;
    public static final InterfaceC21252217zR meta_impr_id;
    public static final InterfaceC21252217zR meta_impr_ids;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AMN c0amn = new C0AMN();
        Companion = c0amn;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("impr_ids", 2, new C1607300ror(c0a2z, c260390A2g), null);
        meta_impr_ids = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("impr_id", 1, c260390A2g, null);
        meta_impr_id = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RivalsLogPb__ProtoDecoder$Companion$META$1 rivalsLogPb__ProtoDecoder$Companion$META$1 = new RivalsLogPb__ProtoDecoder$Companion$META$1(c0amn);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.RivalsResponse.RivalsExtra.LogPb");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0AMO.class, c21247617yh, arrayList, rivalsLogPb__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AMO decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AMN.LIZ(flexDataNode);
    }
}
