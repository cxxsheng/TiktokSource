package com.bytedance.android.livesdk.gift.model;

import X.C0A2Z;
import X.C0ATG;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class Prop__ProtoDecoder implements IProtoDecoder<Prop> {
    public static final C0ATG Companion;
    public static final InterfaceC21248117ym<Prop> META;
    public static final InterfaceC21252217zR meta_banner;
    public static final InterfaceC21252217zR meta_count;
    public static final InterfaceC21252217zR meta_description;
    public static final InterfaceC21252217zR meta_diamond;
    public static final InterfaceC21252217zR meta_diamond_icon;
    public static final InterfaceC21252217zR meta_expire_description;
    public static final InterfaceC21252217zR meta_gift;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_is_aweme_free_gift;
    public static final InterfaceC21252217zR meta_is_displayed_on_panel;
    public static final InterfaceC21252217zR meta_label_icon;
    public static final InterfaceC21252217zR meta_manual;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_next_expire;
    public static final InterfaceC21252217zR meta_primary_effect_id;
    public static final InterfaceC21252217zR meta_prop_def_id;
    public static final InterfaceC21252217zR meta_prop_def_sub_type;
    public static final InterfaceC21252217zR meta_prop_def_type;
    public static final InterfaceC21252217zR meta_prop_description;
    public static final InterfaceC21252217zR meta_reddot_tip;
    public static final InterfaceC21252217zR meta_ref_id;
    public static final InterfaceC21252217zR meta_scheme_url;
    public static final InterfaceC21252217zR meta_set_gray;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ATG c0atg = new C0ATG();
        Companion = c0atg;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("primary_effect_id", 1, c0a2z, null);
        meta_primary_effect_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("next_expire", 2, c0a2z, null);
        meta_next_expire = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_DESC, 3, c260390A2g, null);
        meta_description = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("prop_def_id", 4, c0a2z, null);
        meta_prop_def_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("manual", 5, c260390A2g, null);
        meta_manual = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("diamond", 6, c0a2z, null);
        meta_diamond = c21247917yk6;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("reddot_tip", 7, c260360A2d, null);
        meta_reddot_tip = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("icon", 8, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1059));
        meta_icon = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("count", 9, C260330A2a.LIZJ, null);
        meta_count = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("name", 10, c260390A2g, null);
        meta_name = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("gift", 11, new C21247617yh("webcast.data.GiftStruct"), AFLambdaS301S0000000_5.get$arr$(1058));
        meta_gift = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("label_icon", 12, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1060));
        meta_label_icon = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("diamond_icon", 16, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1057));
        meta_diamond_icon = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("is_aweme_free_gift", 15, c0a2z, null);
        meta_is_aweme_free_gift = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("banner", 17, new C21247617yh("webcast.data.Banner"), AFLambdaS301S0000000_5.get$arr$(1056));
        meta_banner = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("prop_def_type", 18, c0a2z, null);
        meta_prop_def_type = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("prop_def_sub_type", 22, c0a2z, null);
        meta_prop_def_sub_type = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("scheme_url", 20, c260390A2g, null);
        meta_scheme_url = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("is_displayed_on_panel", 21, c260360A2d, null);
        meta_is_displayed_on_panel = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("set_gray", 23, c260360A2d, null);
        meta_set_gray = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("prop_description", 24, c260390A2g, null);
        meta_prop_description = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("expire_description", 25, c260390A2g, null);
        meta_expire_description = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("ref_id", 26, c260390A2g, null);
        meta_ref_id = c21247917yk23;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk14, c21247917yk23, c21247917yk21, c21247917yk7, c21247917yk8, c21247917yk9, c21247917yk3, c21247917yk15, c21247917yk22, c21247917yk17, c21247917yk5, c21247917yk12, c21247917yk13, c21247917yk19, c21247917yk, c21247917yk6, c21247917yk18, c21247917yk4, c21247917yk2, c21247917yk10, c21247917yk16, c21247917yk20};
        Prop__ProtoDecoder$Companion$META$1 prop__ProtoDecoder$Companion$META$1 = new Prop__ProtoDecoder$Companion$META$1(c0atg);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PropSummary");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 23);
        META = new C21247817yj(Prop.class, c21247617yh, arrayList, arrayList2, prop__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public Prop decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ATG.LIZ(flexDataNode);
    }
}
