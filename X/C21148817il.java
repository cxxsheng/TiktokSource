package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfoFlexImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21148817il {
    public static final /* synthetic */ C21148817il LIZ = new C21148817il();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247817yj LJIIIIZZ;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("coupon_info", 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("confirm_button_upper_right_bubble_info", 2, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("coupon_bar_info", 11, new C21247617yh("webcast.data.DiamondBuyPanelExtraInfo.CouponBarInfo"), new AObjectS46S0000000_43(316));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("diamond_desc", 12, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("confirm_button_desc", 13, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("pre_calc_info", 90, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("event_map", CameraPositionSearchWaitTime.DEFAULT, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.DiamondBuyPanelExtraInfo.MetricsTags")), new AObjectS46S0000000_43(317));
        LJII = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk7, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IPanelExtraInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.DiamondBuyPanelExtraInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        LJIIIIZZ = new C21247817yj(IPanelExtraInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
