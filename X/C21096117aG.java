package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.recharge.platform.business.model.diamond.PreCalcPromotionResultFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17aG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21096117aG {
    public static final /* synthetic */ C21096117aG LIZ = new C21096117aG();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        C21247917yk c21247917yk = new C21247917yk("panel_extra_info_map", 1, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.DiamondBuyPanelExtraInfo")), new AObjectS46S0000000_43(318));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("coupon_info_list", 14, new C1607280rop(new C21247617yh("webcast.data.DiamondCouponInfo")), new AObjectS46S0000000_43(319));
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreCalcPromotionResultFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.wallet.PreCalcPromotionPriceResult.Data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(PreCalcPromotionResultFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
