package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.configmodel.GiftListPagingConfigSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17rz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21206017rz {
    public static final /* synthetic */ C21206017rz LIZ = new C21206017rz();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("enable", 0, c260360A2d, null);
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("count_per_page", 1, new C1607300ror(c260390A2g, c260330A2a), null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("enable_auto_request", 2, c260360A2d, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("auto_request_interval", 3, c260330A2a, null);
        LJ = c21247917yk4;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftListPagingConfigSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.configmodel.GiftListPagingConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        LJFF = new C21247817yj(GiftListPagingConfigSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
