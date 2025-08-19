package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IPkSubTabFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267900AVd {
    public static final /* synthetic */ C267900AVd LIZ = new C267900AVd();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    public static C21247817yj LIZ() {
        return LJI;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 2, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("selected", 3, C260360A2d.LIZJ, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("key", 1, new C21247617yh("webcast.api.battle.PKSubTabKey"), new AObjectS15S0000000_5(614));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("areas", 4, new C1607280rop(new C21247617yh("webcast.api.battle.Area")), new AObjectS15S0000000_5(632));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("event_tracking_info", 5, c260390A2g, null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IPkSubTabFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsRecommendResponse.PKSubTab");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(IPkSubTabFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
