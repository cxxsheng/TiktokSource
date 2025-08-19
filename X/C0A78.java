package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattlePrecisionMatcherFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A78, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A78 {
    public static final /* synthetic */ C0A78 LIZ = new C0A78();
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
        C21247917yk c21247917yk = new C21247917yk("room", 2, new C21247617yh("webcast.data.Room"), new AObjectS15S0000000_5(552));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status", 3, C260330A2a.LIZJ, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("tags", 4, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), new AObjectS15S0000000_5(570));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("desc_text", 5, C260390A2g.LIZJ, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattlePrecisionMatcherFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PrecisionMatch.Matcher");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(IBattlePrecisionMatcherFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
