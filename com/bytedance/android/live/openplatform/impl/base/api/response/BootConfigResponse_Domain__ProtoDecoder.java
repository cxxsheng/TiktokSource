package com.bytedance.android.live.openplatform.impl.base.api.response;

import X.C0A2Z;
import X.C1475320oNz;
import X.C1475330oO0;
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
public final class BootConfigResponse_Domain__ProtoDecoder implements IProtoDecoder<C1475330oO0> {
    public static final C1475320oNz Companion;
    public static final InterfaceC21248117ym<C1475330oO0> META;
    public static final InterfaceC21252217zR meta_domain;
    public static final InterfaceC21252217zR meta_kind;
    public final long __Kcp__timeStamp = 1754645414077L;

    static {
        C1475320oNz c1475320oNz = new C1475320oNz();
        Companion = c1475320oNz;
        C21247917yk c21247917yk = new C21247917yk("kind", 2, C0A2Z.LIZJ, null);
        meta_kind = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("domain", 1, C260390A2g.LIZJ, null);
        meta_domain = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        BootConfigResponse_Domain__ProtoDecoder$Companion$META$1 bootConfigResponse_Domain__ProtoDecoder$Companion$META$1 = new BootConfigResponse_Domain__ProtoDecoder$Companion$META$1(c1475320oNz);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetBootConfigResponse.Data.Domain");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1475330oO0.class, c21247617yh, arrayList, bootConfigResponse_Domain__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475330oO0 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475320oNz.LIZ(flexDataNode);
    }
}
