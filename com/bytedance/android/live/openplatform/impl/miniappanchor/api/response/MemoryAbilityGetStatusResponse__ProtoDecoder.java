package com.bytedance.android.live.openplatform.impl.miniappanchor.api.response;

import X.C0A2Z;
import X.C1471200oHL;
import X.C1471620oI1;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MemoryAbilityGetStatusResponse__ProtoDecoder implements IProtoDecoder<C1471200oHL> {
    public static final C1471620oI1 Companion;
    public static final InterfaceC21248117ym<C1471200oHL> META;
    public static final InterfaceC21252217zR meta_remember_card_status;
    public static final InterfaceC21252217zR meta_remember_status;
    public static final InterfaceC21252217zR meta_show_important_card;
    public static final InterfaceC21252217zR meta_show_live_data;
    public final long __Kcp__timeStamp = 1754645414077L;

    static {
        C1471620oI1 c1471620oI1 = new C1471620oI1();
        Companion = c1471620oI1;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("remember_card_status", 2, c0a2z, null);
        meta_remember_card_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("show_important_card", 4, c0a2z, null);
        meta_show_important_card = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("show_live_data", 3, c0a2z, null);
        meta_show_live_data = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("remember_status", 1, c0a2z, null);
        meta_remember_status = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk3, c21247917yk2};
        MemoryAbilityGetStatusResponse__ProtoDecoder$Companion$META$1 memoryAbilityGetStatusResponse__ProtoDecoder$Companion$META$1 = new MemoryAbilityGetStatusResponse__ProtoDecoder$Companion$META$1(c1471620oI1);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.MemoryAbilityGetStatusResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C1471200oHL.class, c21247617yh, arrayList, memoryAbilityGetStatusResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1471200oHL decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1471620oI1.LIZ(flexDataNode);
    }
}
