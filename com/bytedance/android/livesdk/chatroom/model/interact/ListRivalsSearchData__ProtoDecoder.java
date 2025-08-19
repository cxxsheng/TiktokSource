package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C265780AMz;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ListRivalsSearchData__ProtoDecoder implements IProtoDecoder<ListRivalsSearchData> {
    public static final C265780AMz Companion;
    public static final InterfaceC21248117ym<ListRivalsSearchData> META;
    public static final InterfaceC21252217zR meta_anchor_info_list;
    public static final InterfaceC21252217zR meta_has_more;
    public static final InterfaceC21252217zR meta_search_id;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265780AMz c265780AMz = new C265780AMz();
        Companion = c265780AMz;
        C21247917yk c21247917yk = new C21247917yk("anchor_info_list", 1, new C1607280rop(new C21247617yh("webcast.api.battle.RivalsSearchResponse.AnchorInfo")), AFLambdaS301S0000000_5.get$arr$(945));
        meta_anchor_info_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("has_more", 2, C260360A2d.LIZJ, null);
        meta_has_more = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("search_id", 3, C260390A2g.LIZJ, null);
        meta_search_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        ListRivalsSearchData__ProtoDecoder$Companion$META$1 listRivalsSearchData__ProtoDecoder$Companion$META$1 = new ListRivalsSearchData__ProtoDecoder$Companion$META$1(c265780AMz);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsSearchResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(ListRivalsSearchData.class, c21247617yh, arrayList, arrayList2, listRivalsSearchData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ListRivalsSearchData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265780AMz.LIZ(flexDataNode);
    }
}
