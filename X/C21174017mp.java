package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.recharge.order.aio.CommonOrderOptionSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17mp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21174017mp {
    public static final /* synthetic */ C21174017mp LIZ = new C21174017mp();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("event_properties", 0, new C1607300ror(c260390A2g, c260390A2g), null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("diamond_buy_queries", 1, new C1607300ror(c260390A2g, c260390A2g), null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("diamond_buy_extra", 2, new C1607300ror(c260390A2g, c260390A2g), null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("diamond_buy_biz_extra", 3, new C1607300ror(c260390A2g, c260390A2g), null);
        LJ = c21247917yk4;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CommonOrderOptionSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.recharge.order.aio.CommonOrderOption");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        LJFF = new C21247817yj(CommonOrderOptionSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
