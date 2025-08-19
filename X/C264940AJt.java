package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264940AJt {
    public static final /* synthetic */ C264940AJt LIZ = new C264940AJt();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247917yk LJIIIZ;
    public static final C21247917yk LJIIJ;
    public static final C21247917yk LJIIJJI;
    public static final C21247917yk LJIIL;
    public static final C21247917yk LJIILIIL;
    public static final C21247917yk LJIILJJIL;
    public static final C21247917yk LJIILL;
    public static final C21247817yj LJIILLIIL;

    public static C21247817yj LIZ() {
        return LJIILLIIL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("gift_id", 1, C0A2Z.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("subscribe_gift_pack_info", 2, new C21247617yh("webcast.data.SubscribeGiftPackInfo"), new AObjectS15S0000000_5(194));
        LIZJ = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("banner_gift_info", 3, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("gift_buff_infos", 4, new C1607280rop(new C21247617yh("webcast.data.GiftBuffInfo")), new AObjectS15S0000000_5(199));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("diy_gift_toolbar_info", 6, new C21247617yh("webcast.data.DIYGiftToolbarInfo"), new AObjectS15S0000000_5(204));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("gift_panel_top_desc_scheme_url", 5, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("combo_hint_info", 7, new C21247617yh("webcast.data.ComboHintInfo"), new AObjectS15S0000000_5(207));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("series_gifts_info", 8, new C21247617yh("webcast.data.SeriesGiftsInfo"), new AObjectS15S0000000_5(211));
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("meta_info", 11, c260390A2g, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("show_combo_tray", 12, C260360A2d.LIZJ, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("icon_autoplay_asset_info", 9, new C21247617yh("webcast.data.IconAutoplayAssetInfo"), new AObjectS15S0000000_5(217));
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("gift_marketing_info", 10, new C21247617yh("webcast.data.GiftMarketingInfo"), new AObjectS15S0000000_5(221));
        LJIIL = c21247917yk12;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk13 = new C21247917yk("gift_selected_style", 13, c260330A2a, null);
        LJIILIIL = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("asset_display_strategy", 14, c260330A2a, null);
        LJIILJJIL = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("bottom_label", 15, new C21247617yh("webcast.data.BottomLabel"), new AObjectS15S0000000_5(226));
        LJIILL = c21247917yk15;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk12, c21247917yk, c21247917yk4, c21247917yk3, c21247917yk5, c21247917yk13, c21247917yk11, c21247917yk10, c21247917yk9, c21247917yk2, c21247917yk15, c21247917yk6, c21247917yk7, c21247917yk14};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftExtraInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftExtra");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        LJIILLIIL = new C21247817yj(GiftExtraInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
