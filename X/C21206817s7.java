package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositionDetailFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17s7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21206817s7 {
    public static final /* synthetic */ C21206817s7 LIZ = new C21206817s7();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        C21247917yk c21247917yk = new C21247917yk("gift_panel_top_detail", 1, new C21247617yh("webcast.data.GiftPanelTopDetail"), new AObjectS46S0000000_43(299));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("diamond_list_banner_detail", 2, new C21247617yh("webcast.data.DiamondListBannerDetail"), new AObjectS46S0000000_43(301));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gift_panel_entrance_detail", 5, new C21247617yh("webcast.data.GiftPanelEntranceDetail"), new AObjectS46S0000000_43(302));
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TouchPositionDetailFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TouchPositionDetail");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(TouchPositionDetailFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
