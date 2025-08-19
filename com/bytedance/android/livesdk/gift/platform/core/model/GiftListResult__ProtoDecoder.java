package com.bytedance.android.livesdk.gift.platform.core.model;

import X.C0A2Z;
import X.C0AJA;
import X.C1607280rop;
import X.C1607300ror;
import X.C1643570slM;
import X.C1643580slN;
import X.C1644520smt;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2504609kv;
import X.C260390A2g;
import X.C264850AJk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBaseData;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IGiftSortStrategy;
import com.bytedance.android.livesdk.gift.model.IImageTemplate;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftListResult__ProtoDecoder implements IProtoDecoder<C1643570slM> {
    public static final C1643580slN Companion;
    public static final InterfaceC21248117ym<C1643570slM> META;
    public static final InterfaceC21252217zR meta_default_tab_id;
    public static final InterfaceC21252217zR meta_event_track;
    public static final InterfaceC21252217zR meta_gift_base_data;
    public static final InterfaceC21252217zR meta_gift_sort_strategy;
    public static final InterfaceC21252217zR meta_gifts;
    public static final InterfaceC21252217zR meta_gifts_info;
    public static final InterfaceC21252217zR meta_image_template;
    public static final InterfaceC21252217zR meta_pages;
    public final long __Kcp__timeStamp = 1754540382548L;

    public static final Type meta_gifts$_anonymous_() {
        return C21247217yd.LIZJ(IGift.class);
    }

    public static final Type meta_pages$_anonymous_$4() {
        return C21247217yd.LIZJ(IGiftPage.class);
    }

    public static final Type meta_gift_base_data$_anonymous_$2() {
        IGiftBaseData.Companion.getClass();
        return C0AJA.LIZLLL;
    }

    public static final Type meta_gift_sort_strategy$_anonymous_$0() {
        IGiftSortStrategy.Companion.getClass();
        return C2504609kv.LJIIJJI;
    }

    public static final Type meta_gifts_info$_anonymous_$3() {
        IGiftsInfo.Companion.getClass();
        return C1644520smt.LJIILL;
    }

    public static final Type meta_image_template$_anonymous_$1() {
        IImageTemplate.Companion.getClass();
        return C264850AJk.LJ;
    }

    static {
        C1643580slN c1643580slN = new C1643580slN();
        Companion = c1643580slN;
        C21247917yk c21247917yk = new C21247917yk("gifts", 2, new C1607280rop(new C21247617yh("webcast.data.GiftStruct")), new AObjectS39S0000000_32(55));
        meta_gifts = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("gift_sort_strategy", 7, new C1607280rop(new C21247617yh("webcast.data.GiftSortStrategy")), new AObjectS39S0000000_32(57));
        meta_gift_sort_strategy = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("image_template", 8, new C21247617yh("webcast.data.ImageTemplate"), new AObjectS39S0000000_32(58));
        meta_image_template = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("gift_base_data", 6, new C21247617yh("webcast.api.gift.GiftBaseData"), new AObjectS39S0000000_32(59));
        meta_gift_base_data = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("event_track", 9, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_event_track = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("default_tab_id", 5, C0A2Z.LIZJ, null);
        meta_default_tab_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("gifts_info", 1, new C21247617yh("webcast.api.gift.GiftsInfo"), new AObjectS39S0000000_32(60));
        meta_gifts_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("pages", 3, new C1607280rop(new C21247617yh("webcast.api.gift.GiftPage")), new AObjectS39S0000000_32(62));
        meta_pages = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk8, c21247917yk7, c21247917yk2, c21247917yk5, c21247917yk4, c21247917yk};
        GiftListResult__ProtoDecoder$Companion$META$1 giftListResult__ProtoDecoder$Companion$META$1 = new GiftListResult__ProtoDecoder$Companion$META$1(c1643580slN);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.GiftListResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(C1643570slM.class, c21247617yh, arrayList, giftListResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1643570slM decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1643580slN.LIZ(flexDataNode);
    }
}
