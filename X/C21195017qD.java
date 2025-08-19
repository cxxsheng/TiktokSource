package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.profit.lottery.ILotteryPrizeFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17qD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21195017qD {
    public static final /* synthetic */ C21195017qD LIZ = new C21195017qD();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    static {
        C21247917yk c21247917yk = new C21247917yk("prize_id", 1, C0A2Z.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("type", 2, C260330A2a.LIZJ, null);
        LIZJ = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("name", 3, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("image", 4, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("prize_description", 5, c260390A2g, null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk5, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILotteryPrizeFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LotteryPrize");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(ILotteryPrizeFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
