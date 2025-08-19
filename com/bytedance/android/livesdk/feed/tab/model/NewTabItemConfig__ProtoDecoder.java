package com.bytedance.android.livesdk.feed.tab.model;

import X.C1607280rop;
import X.C1IFE;
import X.C1IFF;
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
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class NewTabItemConfig__ProtoDecoder implements IProtoDecoder<C1IFF> {
    public static final C1IFE Companion;
    public static final InterfaceC21248117ym<C1IFF> META;
    public static final InterfaceC21252217zR meta_live_entrance;
    public static final InterfaceC21252217zR meta_tab_item_list;
    public final long __Kcp__timeStamp = 1754560499790L;

    static {
        C1IFE c1ife = new C1IFE();
        Companion = c1ife;
        C21247917yk c21247917yk = new C21247917yk("live_entrance", 1, C260390A2g.LIZJ, null);
        meta_live_entrance = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tab_item_list", 2, new C1607280rop(new C21247617yh("webcast.api.tab.TabItem")), AFLambdaS350S0000000_52.get$arr$(123));
        meta_tab_item_list = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        NewTabItemConfig__ProtoDecoder$Companion$META$1 newTabItemConfig__ProtoDecoder$Companion$META$1 = new NewTabItemConfig__ProtoDecoder$Companion$META$1(c1ife);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.tab.TabItemConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1IFF.class, c21247617yh, arrayList, newTabItemConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1IFF decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IFE.LIZ(flexDataNode);
    }
}
