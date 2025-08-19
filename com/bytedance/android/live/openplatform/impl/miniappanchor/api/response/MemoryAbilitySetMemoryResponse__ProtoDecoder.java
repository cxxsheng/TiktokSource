package com.bytedance.android.live.openplatform.impl.miniappanchor.api.response;

import X.C1475260oNt;
import X.C1475400oO7;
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
public final class MemoryAbilitySetMemoryResponse__ProtoDecoder implements IProtoDecoder<C1475400oO7> {
    public static final C1475260oNt Companion;
    public static final InterfaceC21248117ym<C1475400oO7> META;
    public static final InterfaceC21252217zR meta_success;
    public final long __Kcp__timeStamp = 1754645414077L;

    static {
        C1475260oNt c1475260oNt = new C1475260oNt();
        Companion = c1475260oNt;
        C21247917yk c21247917yk = new C21247917yk("success", 1, C260360A2d.LIZJ, null);
        meta_success = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        MemoryAbilitySetMemoryResponse__ProtoDecoder$Companion$META$1 memoryAbilitySetMemoryResponse__ProtoDecoder$Companion$META$1 = new MemoryAbilitySetMemoryResponse__ProtoDecoder$Companion$META$1(c1475260oNt);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.MemroyAbilitySetMemoryResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1475400oO7.class, c21247617yh, arrayList, memoryAbilitySetMemoryResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475400oO7 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475260oNt.LIZ(flexDataNode);
    }
}
