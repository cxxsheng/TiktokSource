package com.bytedance.android.livesdk.gift.relay.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C266920ARj;
import X.C266930ARk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GiftRelayInfo__ProtoDecoder implements IProtoDecoder<C266930ARk> {
    public static final C266920ARj Companion;
    public static final InterfaceC21248117ym<C266930ARk> META;
    public static final InterfaceC21252217zR meta_detail_url;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_rank_list_url;
    public static final InterfaceC21252217zR meta_rules;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C266920ARj c266920ARj = new C266920ARj();
        Companion = c266920ARj;
        C21247917yk c21247917yk = new C21247917yk("rules", 2, new C1607280rop(new C21247617yh("webcast.api.gift.FreeCellRuleItem")), AFLambdaS301S0000000_5.get$arr$(1065));
        meta_rules = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("detail_url", 6, c260390A2g, null);
        meta_detail_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gift_id", 1, C0A2Z.LIZJ, null);
        meta_gift_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rank_list_url", 7, c260390A2g, null);
        meta_rank_list_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("text", 3, c260390A2g, null);
        meta_text = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk5, c21247917yk4};
        GiftRelayInfo__ProtoDecoder$Companion$META$1 giftRelayInfo__ProtoDecoder$Companion$META$1 = new GiftRelayInfo__ProtoDecoder$Companion$META$1(c266920ARj);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.FreeCellInfoItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C266930ARk.class, c21247617yh, arrayList, giftRelayInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266930ARk decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266920ARj.LIZ(flexDataNode);
    }
}
