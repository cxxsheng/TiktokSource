package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoHsFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17nT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21178017nT {
    public static final /* synthetic */ C21178017nT LIZ = new C21178017nT();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        C21247917yk c21247917yk = new C21247917yk("flame_title", 3, C260390A2g.LIZJ, null);
        LIZIZ = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("cash_balance", 1, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("max_cash", 2, c0a2z, null);
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IIncomeBalanceInfoHsFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.wallet.QueryFlameIncomeResult.QueryFlameIncomeBalance");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(IIncomeBalanceInfoHsFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
