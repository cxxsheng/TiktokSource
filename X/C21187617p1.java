package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17p1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21187617p1 {
    public static final /* synthetic */ C21187617p1 LIZ = new C21187617p1();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("support_one_step_pay", 1, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("need_batch_query_cashier_info", 2, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("render_data_map", 3, new C1607300ror(c0a2z, new C21247617yh("webcast.api.diamond.RenderDataInfo")), new AObjectS46S0000000_43(119));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("support_custom_one_step_pay", 4, C260330A2a.LIZJ, null);
        LJ = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IPrePayCashierInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.diamond.PrePayCashierInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        LJFF = new C21247817yj(IPrePayCashierInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
