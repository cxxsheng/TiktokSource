package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftDataFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0shY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641210shY {
    public static final /* synthetic */ C1641210shY LIZ = new C1641210shY();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    static {
        C21247917yk c21247917yk = new C21247917yk("gift_struct", 1, new C21247617yh("webcast.data.GiftStruct"), new AObjectS39S0000000_32(13));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("series_tray_info", 2, new C21247617yh("webcast.data.SeriesTrayInfo"), new AObjectS39S0000000_32(15));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("send_together", 3, new C21247617yh("webcast.data.SendTogether"), new AObjectS39S0000000_32(17));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("diy_item_info", 4, C260390A2g.LIZJ, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("anchor_gift", 5, new C21247617yh("webcast.data.AnchorGiftData"), new AObjectS15S0000000_5(183));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("asset_effect_mix_info", 6, new C21247617yh("webcast.data.AssetEffectMixInfo"), new AObjectS39S0000000_32(18));
        LJI = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk6, c21247917yk5, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SeriesPlayGiftDataFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SeriesPlayGift");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        LJII = new C21247817yj(SeriesPlayGiftDataFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
