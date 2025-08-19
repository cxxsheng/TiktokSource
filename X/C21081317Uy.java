package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.profit.lottery.ICandidateUserFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17Uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21081317Uy {
    public static final /* synthetic */ C21081317Uy LIZ = new C21081317Uy();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_name", 2, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("avatar_url", 3, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("sec_user_id", 4, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("user_open_id", 5000, c260390A2g, null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ICandidateUserFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CandidateUser");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(ICandidateUserFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
