package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.recharge.order.aio.BuyDiamondRequestSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17mo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21173917mo {
    public static final /* synthetic */ C21173917mo LIZ = new C21173917mo();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247817yj LJIIIIZZ;

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("deal_id", 0, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("custom_price", 1, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("deal", 2, new C21247617yh("__serializable_object__.com.bytedance.android.live.recharge.deal.aio.AioDeal"), new AObjectS46S0000000_43(164));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("one_step_pay_option", 3, new C21247617yh("__serializable_object__.com.bytedance.android.live.recharge.order.aio.OneStepPayOption"), new AObjectS46S0000000_43(165));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("recharge_coupon_option", 4, new C21247617yh("__serializable_object__.com.bytedance.android.live.recharge.order.aio.RechargeCouponOption"), new AObjectS46S0000000_43(166));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common_order_option", 5, new C21247617yh("__serializable_object__.com.bytedance.android.live.recharge.order.aio.CommonOrderOption"), new AObjectS46S0000000_43(167));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("no_password_order_option", 6, new C21247617yh("__serializable_object__.com.bytedance.android.live.recharge.order.aio.NoPasswordOrderOption"), new AObjectS46S0000000_43(168));
        LJII = c21247917yk7;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk7, c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BuyDiamondRequestSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.recharge.order.aio.BuyDiamondRequest");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        LJIIIIZZ = new C21247817yj(BuyDiamondRequestSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
