package com.bytedance.android.live.openplatform.impl.base.api.response;

import X.C1475380oO5;
import X.C1475390oO6;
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

/* loaded from: classes25.dex */
public final class BootConfigResponse_Crypt__ProtoDecoder implements IProtoDecoder<C1475380oO5> {
    public static final C1475390oO6 Companion;
    public static final InterfaceC21248117ym<C1475380oO5> META;
    public static final InterfaceC21252217zR meta_key;
    public final long __Kcp__timeStamp = 1754645414077L;

    static {
        C1475390oO6 c1475390oO6 = new C1475390oO6();
        Companion = c1475390oO6;
        C21247917yk c21247917yk = new C21247917yk("key", 1, C260390A2g.LIZJ, null);
        meta_key = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        BootConfigResponse_Crypt__ProtoDecoder$Companion$META$1 bootConfigResponse_Crypt__ProtoDecoder$Companion$META$1 = new BootConfigResponse_Crypt__ProtoDecoder$Companion$META$1(c1475390oO6);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetBootConfigResponse.Data.RoomCrypt");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1475380oO5.class, c21247617yh, arrayList, bootConfigResponse_Crypt__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475380oO5 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475390oO6.LIZ(flexDataNode);
    }
}
