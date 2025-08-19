package com.bytedance.android.livesdk.gift.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C266120AOh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GiftPage__ProtoDecoder implements IProtoDecoder<GiftPage> {
    public static final C266120AOh Companion;
    public static final InterfaceC21248117ym<GiftPage> META;
    public static final InterfaceC21252217zR meta_background_image;
    public static final InterfaceC21252217zR meta_display;
    public static final InterfaceC21252217zR meta_event_name;
    public static final InterfaceC21252217zR meta_force_insert_index;
    public static final InterfaceC21252217zR meta_gifts;
    public static final InterfaceC21252217zR meta_lite_gifts;
    public static final InterfaceC21252217zR meta_multiple_selected_receiver_image;
    public static final InterfaceC21252217zR meta_page_info;
    public static final InterfaceC21252217zR meta_page_name;
    public static final InterfaceC21252217zR meta_page_type;
    public static final InterfaceC21252217zR meta_remaining_gifts;
    public static final InterfaceC21252217zR meta_scroll_page_names;
    public static final InterfaceC21252217zR meta_section_info;
    public static final InterfaceC21252217zR meta_sort_strategy;
    public static final InterfaceC21252217zR meta_topics;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C266120AOh c266120AOh = new C266120AOh();
        Companion = c266120AOh;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("page_type", 1, c260330A2a, null);
        meta_page_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("page_name", 2, c260390A2g, null);
        meta_page_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gifts", 3, new C1607280rop(new C21247617yh("webcast.data.GiftStruct")), AFLambdaS301S0000000_5.get$arr$(1025));
        meta_gifts = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("remaining_gifts", 12, new C1607280rop(new C21247617yh("webcast.data.GiftBaseStruct")), AFLambdaS301S0000000_5.get$arr$(1029));
        meta_remaining_gifts = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("display", 4, C260360A2d.LIZJ, null);
        meta_display = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("event_name", 6, c260390A2g, null);
        meta_event_name = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("background_image", 7, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1024));
        meta_background_image = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("multiple_selected_receiver_image", 9, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1027));
        meta_multiple_selected_receiver_image = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("page_info", 8, new C21247617yh("webcast.api.gift.PageInfo"), AFLambdaS301S0000000_5.get$arr$(1028));
        meta_page_info = c21247917yk9;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk10 = new C21247917yk("force_insert_index", 13, new C1607300ror(c260330A2a, c0a2z), null);
        meta_force_insert_index = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("lite_gifts", 14, new C1607280rop(new C21247617yh("webcast.data.GiftLiteStruct")), AFLambdaS301S0000000_5.get$arr$(1026));
        meta_lite_gifts = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk(Constants.EXTRA_KEY_TOPICS, 15, new C1607280rop(new C21247617yh("webcast.api.gift.GiftTopic")), AFLambdaS301S0000000_5.get$arr$(1032));
        meta_topics = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("scroll_page_names", 16, new C1607280rop(new C21247617yh("webcast.api.gift.ScrollPageName")), AFLambdaS301S0000000_5.get$arr$(1030));
        meta_scroll_page_names = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("sort_strategy", 17, c0a2z, null);
        meta_sort_strategy = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("section_info", 10, new C1607280rop(new C21247617yh("webcast.api.gift.PageSectionInfo")), AFLambdaS301S0000000_5.get$arr$(1031));
        meta_section_info = c21247917yk15;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk14, c21247917yk, c21247917yk10, c21247917yk12, c21247917yk5, c21247917yk15, c21247917yk13, c21247917yk7, c21247917yk8, c21247917yk11, c21247917yk2, c21247917yk9, c21247917yk6, c21247917yk3};
        GiftPage__ProtoDecoder$Companion$META$1 giftPage__ProtoDecoder$Companion$META$1 = new GiftPage__ProtoDecoder$Companion$META$1(c266120AOh);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.GiftPage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        META = new C21247817yj(GiftPage.class, c21247617yh, arrayList, arrayList2, giftPage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GiftPage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266120AOh.LIZ(flexDataNode);
    }
}
