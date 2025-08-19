package com.bytedance.android.live.base.model.gift;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C266210AOq;
import X.C266220AOr;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GiftExhibitionHomeResponse__ProtoDecoder implements IProtoDecoder<C266220AOr> {
    public static final C266210AOq Companion;
    public static final InterfaceC21248117ym<C266220AOr> META;
    public static final InterfaceC21252217zR meta_anchor_id;
    public static final InterfaceC21252217zR meta_anchor_name;
    public static final InterfaceC21252217zR meta_default_gift;
    public static final InterfaceC21252217zR meta_exhibition_entrance_url;
    public static final InterfaceC21252217zR meta_lighted_items;
    public static final InterfaceC21252217zR meta_notice;
    public static final InterfaceC21252217zR meta_right_img;
    public static final InterfaceC21252217zR meta_star_info;
    public static final InterfaceC21252217zR meta_unlighted_items;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C266210AOq c266210AOq = new C266210AOq();
        Companion = c266210AOq;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("anchor_name", 1, c260390A2g, null);
        meta_anchor_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("lighted_items", 2, new C1607280rop(new C21247617yh("webcast.api.gift.ExhibitionGiftItem")), AFLambdaS301S0000000_5.get$arr$(228));
        meta_lighted_items = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("unlighted_items", 3, new C1607280rop(new C21247617yh("webcast.api.gift.ExhibitionGiftItem")), AFLambdaS301S0000000_5.get$arr$(232));
        meta_unlighted_items = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("default_gift", 4, new C21247617yh("webcast.api.gift.ExhibitionGiftItem"), AFLambdaS301S0000000_5.get$arr$(227));
        meta_default_gift = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("right_img", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(230));
        meta_right_img = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("exhibition_entrance_url", 6, c260390A2g, null);
        meta_exhibition_entrance_url = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("anchor_id", 7, C0A2Z.LIZJ, null);
        meta_anchor_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("notice", 8, new C21247617yh("webcast.api.gift.ExhibitionNotice"), AFLambdaS301S0000000_5.get$arr$(229));
        meta_notice = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("star_info", 9, new C21247617yh("webcast.api.gift.ExhibitionStarInfo"), AFLambdaS301S0000000_5.get$arr$(231));
        meta_star_info = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk7, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk9, c21247917yk5, c21247917yk8};
        GiftExhibitionHomeResponse__ProtoDecoder$Companion$META$1 giftExhibitionHomeResponse__ProtoDecoder$Companion$META$1 = new GiftExhibitionHomeResponse__ProtoDecoder$Companion$META$1(c266210AOq);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.GiftExhibitionHomeResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C266220AOr.class, c21247617yh, arrayList, giftExhibitionHomeResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266220AOr decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266210AOq.LIZ(flexDataNode);
    }
}
