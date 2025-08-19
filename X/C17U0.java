package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult_CaijingVoucherFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17U0, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17U0 {
    public static final /* synthetic */ C17U0 LIZ = new C17U0();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        C21247917yk c21247917yk = new C21247917yk("voucher_group", 1, new C1607280rop(new C21247617yh("webcast.api.luckybox.RushLuckyBoxResponse.VoucherGroup")), new AObjectS46S0000000_43(42));
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("activity_id", 3, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("voucher_name", 2, c260390A2g, null);
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainLuckyBoxRushResult_CaijingVoucherFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.luckybox.RushLuckyBoxResponse.CaijingVoucher");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(IMainLuckyBoxRushResult_CaijingVoucherFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
