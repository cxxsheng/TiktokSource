package com.bytedance.android.live.openplatform.impl.miniappanchor.api.response;

import X.C1475250oNs;
import X.C1475410oO8;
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
public final class MemoryAbilityUpdateStatusResponse__ProtoDecoder implements IProtoDecoder<C1475410oO8> {
    public static final C1475250oNs Companion;
    public static final InterfaceC21248117ym<C1475410oO8> META;
    public static final InterfaceC21252217zR meta_success;
    public final long __Kcp__timeStamp = 1754645414077L;

    static {
        C1475250oNs c1475250oNs = new C1475250oNs();
        Companion = c1475250oNs;
        C21247917yk c21247917yk = new C21247917yk("success", 1, C260360A2d.LIZJ, null);
        meta_success = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        MemoryAbilityUpdateStatusResponse__ProtoDecoder$Companion$META$1 memoryAbilityUpdateStatusResponse__ProtoDecoder$Companion$META$1 = new MemoryAbilityUpdateStatusResponse__ProtoDecoder$Companion$META$1(c1475250oNs);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.MemroyAbilityUpdateSatusResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1475410oO8.class, c21247617yh, arrayList, memoryAbilityUpdateStatusResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475410oO8 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475250oNs.LIZ(flexDataNode);
    }
}
