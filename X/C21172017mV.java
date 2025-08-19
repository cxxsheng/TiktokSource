package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.recharge.deal.aio.CreateCustomDealRequestSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17mV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21172017mV {
    public static final /* synthetic */ C21172017mV LIZ = new C21172017mV();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("custom_price", 0, C0A2Z.LIZJ, null);
        LIZIZ = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("is_user_customized", 1, c260360A2d, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_disable_price_limit", 2, c260360A2d, null);
        LIZLLL = c21247917yk3;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CreateCustomDealRequestSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.recharge.deal.aio.CreateCustomDealRequest");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(CreateCustomDealRequestSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
