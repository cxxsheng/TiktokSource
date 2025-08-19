package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0A2Z;
import X.C0ARU;
import X.C0ARV;
import X.C1607280rop;
import X.C1607300ror;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RivalsListsData__ProtoDecoder implements IProtoDecoder<C0ARV> {
    public static final C0ARU Companion;
    public static final InterfaceC21248117ym<C0ARV> META;
    public static final InterfaceC21252217zR meta_activity_data;
    public static final InterfaceC21252217zR meta_followed_list;
    public static final InterfaceC21252217zR meta_followedlist_group_name;
    public static final InterfaceC21252217zR meta_recommend_list;
    public static final InterfaceC21252217zR meta_rival_extra_infos;
    public static final InterfaceC21252217zR meta_search_bar;
    public static final InterfaceC21252217zR meta_tab_locate;
    public static final InterfaceC21252217zR meta_tags;
    public static final InterfaceC21252217zR meta_tips;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARU c0aru = new C0ARU();
        Companion = c0aru;
        C21247917yk c21247917yk = new C21247917yk("recommend_list", 3, new C1607280rop(new C21247617yh("webcast.data.Room")), AFLambdaS301S0000000_5.get$arr$(764));
        meta_recommend_list = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("rival_extra_infos", 4, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RivalExtraInfo")), AFLambdaS301S0000000_5.get$arr$(765));
        meta_rival_extra_infos = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("search_bar", 7, new C21247617yh("webcast.api.linkmic.SearchBar"), AFLambdaS301S0000000_5.get$arr$(766));
        meta_search_bar = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("followedlist_group_name", 20, c260390A2g, null);
        meta_followedlist_group_name = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("tab_locate", 15, c0a2z, null);
        meta_tab_locate = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("followed_list", 1, new C1607280rop(new C21247617yh("webcast.data.Room")), AFLambdaS301S0000000_5.get$arr$(763));
        meta_followed_list = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("tips", 6, c260390A2g, null);
        meta_tips = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("tags", 17, new C1607300ror(c0a2z, new C21247617yh("webcast.api.linkmic.RivalsResponse.Tags")), AFLambdaS301S0000000_5.get$arr$(767));
        meta_tags = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("activity_data", 11, new C21247617yh("webcast.api.linkmic.RivalsResponse.RivalGroupData"), AFLambdaS301S0000000_5.get$arr$(762));
        meta_activity_data = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk5, c21247917yk3, c21247917yk6, c21247917yk9, c21247917yk2, c21247917yk7, c21247917yk8};
        RivalsListsData__ProtoDecoder$Companion$META$1 rivalsListsData__ProtoDecoder$Companion$META$1 = new RivalsListsData__ProtoDecoder$Companion$META$1(c0aru);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.RivalsResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C0ARV.class, c21247617yh, arrayList, rivalsListsData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ARV decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARU.LIZ(flexDataNode);
    }
}
