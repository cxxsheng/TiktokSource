package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1476120oPH;
import X.C1476130oPI;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GetApiConfigResponse__ProtoDecoder implements IProtoDecoder<C1476130oPI> {
    public static final C1476120oPH Companion;
    public static final InterfaceC21248117ym<C1476130oPI> META;
    public static final InterfaceC21252217zR meta_ban_api_list;
    public static final InterfaceC21252217zR meta_hash;
    public static final InterfaceC21252217zR meta_no_update;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1476120oPH c1476120oPH = new C1476120oPH();
        Companion = c1476120oPH;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("hash", 3, c260390A2g, null);
        meta_hash = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("ban_api_list", 1, new C1607280rop(c260390A2g), null);
        meta_ban_api_list = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("no_update", 2, C260360A2d.LIZJ, null);
        meta_no_update = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        GetApiConfigResponse__ProtoDecoder$Companion$META$1 getApiConfigResponse__ProtoDecoder$Companion$META$1 = new GetApiConfigResponse__ProtoDecoder$Companion$META$1(c1476120oPH);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetAPIConfigResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1476130oPI.class, c21247617yh, arrayList, getApiConfigResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1476130oPI decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1476120oPH.LIZ(flexDataNode);
    }
}
