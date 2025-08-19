package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.profit.lottery.ILotteryConditionFlexImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17qs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21199117qs {
    public static final /* synthetic */ C21199117qs LIZ = new C21199117qs();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247917yk LJIIIZ;
    public static final C21247917yk LJIIJ;
    public static final C21247817yj LJIIJJI;

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("condition_id", 1, c0a2z, null);
        LIZIZ = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("type", 2, c260330A2a, null);
        LIZJ = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("status", 4, c260330A2a, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_DESC, 5, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("gift_id", 6, c0a2z, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("gift_count", 7, c0a2z, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("gift_name", 8, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("need_diamond_count", 9, c0a2z, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("min_fans_level", 10, c0a2z, null);
        LJIIJ = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk6, c21247917yk5, c21247917yk8, c21247917yk2, c21247917yk7, c21247917yk, c21247917yk3, c21247917yk10, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILotteryConditionFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LotteryCondition");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        LJIIJJI = new C21247817yj(ILotteryConditionFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
