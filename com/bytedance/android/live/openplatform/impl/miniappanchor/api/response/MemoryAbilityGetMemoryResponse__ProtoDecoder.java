package com.bytedance.android.live.openplatform.impl.miniappanchor.api.response;

import X.C1473970oLo;
import X.C1475240oNr;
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
public final class MemoryAbilityGetMemoryResponse__ProtoDecoder implements IProtoDecoder<C1473970oLo> {
    public static final C1475240oNr Companion;
    public static final InterfaceC21248117ym<C1473970oLo> META;
    public static final InterfaceC21252217zR meta_cache_data;
    public final long __Kcp__timeStamp = 1754645414077L;

    static {
        C1475240oNr c1475240oNr = new C1475240oNr();
        Companion = c1475240oNr;
        C21247917yk c21247917yk = new C21247917yk("cache_data", 1, C260390A2g.LIZJ, null);
        meta_cache_data = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        MemoryAbilityGetMemoryResponse__ProtoDecoder$Companion$META$1 memoryAbilityGetMemoryResponse__ProtoDecoder$Companion$META$1 = new MemoryAbilityGetMemoryResponse__ProtoDecoder$Companion$META$1(c1475240oNr);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.MemroyAbilityGetMemroyResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1473970oLo.class, c21247617yh, arrayList, memoryAbilityGetMemoryResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1473970oLo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475240oNr.LIZ(flexDataNode);
    }
}
