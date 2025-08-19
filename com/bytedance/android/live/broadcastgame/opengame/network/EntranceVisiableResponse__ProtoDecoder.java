package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1468480oCx;
import X.C1468490oCy;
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
public final class EntranceVisiableResponse__ProtoDecoder implements IProtoDecoder<C1468480oCx> {
    public static final C1468490oCy Companion;
    public static final InterfaceC21248117ym<C1468480oCx> META;
    public static final InterfaceC21252217zR meta_disable_entrance;
    public static final InterfaceC21252217zR meta_entrance_schema_url;
    public static final InterfaceC21252217zR meta_magic_box_start_type;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1468490oCy c1468490oCy = new C1468490oCy();
        Companion = c1468490oCy;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("magic_box_start_type", 2, c260390A2g, null);
        meta_magic_box_start_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("entrance_schema_url", 5, c260390A2g, null);
        meta_entrance_schema_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("disable_entrance", 1, C260360A2d.LIZJ, null);
        meta_disable_entrance = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        EntranceVisiableResponse__ProtoDecoder$Companion$META$1 entranceVisiableResponse__ProtoDecoder$Companion$META$1 = new EntranceVisiableResponse__ProtoDecoder$Companion$META$1(c1468490oCy);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.EntranceVisiableResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1468480oCx.class, c21247617yh, arrayList, entranceVisiableResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1468480oCx decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1468490oCy.LIZ(flexDataNode);
    }
}
