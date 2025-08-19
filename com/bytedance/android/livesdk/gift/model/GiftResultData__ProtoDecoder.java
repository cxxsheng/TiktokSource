package com.bytedance.android.livesdk.gift.model;

import X.AnonymousClass1824;
import X.AnonymousClass1825;
import X.C0A2Z;
import X.C1638990sdy;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260350A2c;
import X.C260390A2g;
import X.C264930AJs;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftResultData__ProtoDecoder implements IProtoDecoder<GiftResultData> {
    public static final AnonymousClass1824 Companion;
    public static final InterfaceC21248117ym<GiftResultData> META;
    public static final InterfaceC21252217zR meta_asset_effect_mix_info;
    public static final InterfaceC21252217zR meta_buff_level;
    public static final InterfaceC21252217zR meta_combo_count;
    public static final InterfaceC21252217zR meta_describe;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_gift_banner;
    public static final InterfaceC21252217zR meta_gift_extra;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_gift_tip;
    public static final InterfaceC21252217zR meta_group_count;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_origin_gift_id;
    public static final InterfaceC21252217zR meta_repeat_count;
    public static final InterfaceC21252217zR meta_top_bar_text;
    public static final InterfaceC21252217zR meta_tray_display_text;
    public static final InterfaceC21252217zR meta_tray_info;
    public final long __Kcp__timeStamp = 1754540257420L;

    public static final Type meta_display_text$_anonymous_() {
        return C21247217yd.LIZJ(IText.class);
    }

    public static final Type meta_gift_extra$_anonymous_$3() {
        return C21247217yd.LIZJ(IGiftExtraWrapper.class);
    }

    public static final Type meta_tray_display_text$_anonymous_$0() {
        return C21247217yd.LIZJ(IText.class);
    }

    public static final Type meta_asset_effect_mix_info$_anonymous_$4() {
        AssetEffectMixInfo.Companion.getClass();
        return C1638990sdy.LIZLLL;
    }

    public static final Type meta_gift_tip$_anonymous_$5() {
        IGiftTip.Companion.getClass();
        return C264930AJs.LJ;
    }

    public static final Type meta_tray_info$_anonymous_$2() {
        GiftTrayInfo.Companion.getClass();
        return AnonymousClass1825.LJIL;
    }

    static {
        AnonymousClass1824 anonymousClass1824 = new AnonymousClass1824();
        Companion = anonymousClass1824;
        C21247917yk c21247917yk = new C21247917yk("display_text", 1, new C21247617yh("webcast.data.Text"), new AObjectS46S0000000_43(48));
        meta_display_text = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("describe", 2, c260390A2g, null);
        meta_describe = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("gift_id", 3, c0a2z, null);
        meta_gift_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("group_count", 4, c0a2z, null);
        meta_group_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("repeat_count", 5, c0a2z, null);
        meta_repeat_count = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("combo_count", 6, c0a2z, null);
        meta_combo_count = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("msg_id", 7, c0a2z, null);
        meta_msg_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("tray_display_text", 8, new C21247617yh("webcast.data.Text"), new AObjectS46S0000000_43(51));
        meta_tray_display_text = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("gift_banner", 9, new C21247617yh("webcast.data.GiftBanner"), new AObjectS46S0000000_43(54));
        meta_gift_banner = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("tray_info", 13, new C21247617yh("webcast.data.GiftTrayInfo"), new AObjectS46S0000000_43(57));
        meta_tray_info = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("top_bar_text", 14, c260390A2g, null);
        meta_top_bar_text = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("gift_extra", 15, C260350A2c.LIZ(IGiftExtraWrapper.class), new AObjectS46S0000000_43(59));
        meta_gift_extra = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("asset_effect_mix_info", 10, new C21247617yh("webcast.data.AssetEffectMixInfo"), new AObjectS46S0000000_43(61));
        meta_asset_effect_mix_info = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("origin_gift_id", 11, c0a2z, null);
        meta_origin_gift_id = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("buff_level", 12, C260330A2a.LIZJ, null);
        meta_buff_level = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("gift_tip", 16, new C21247617yh("webcast.data.GiftTip"), new AObjectS46S0000000_43(63));
        meta_gift_tip = c21247917yk16;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk13, c21247917yk4, c21247917yk3, c21247917yk6, c21247917yk16, c21247917yk5, c21247917yk14, c21247917yk, c21247917yk12, c21247917yk15, c21247917yk8, c21247917yk2, c21247917yk11, c21247917yk7, c21247917yk10, c21247917yk9};
        GiftResultData__ProtoDecoder$Companion$META$1 giftResultData__ProtoDecoder$Companion$META$1 = new GiftResultData__ProtoDecoder$Companion$META$1(anonymousClass1824);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.GiftData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        META = new C21247817yj(GiftResultData.class, c21247617yh, arrayList, arrayList2, giftResultData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GiftResultData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return AnonymousClass1824.LIZ(flexDataNode);
    }
}
