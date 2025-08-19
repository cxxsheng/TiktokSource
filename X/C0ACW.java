package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleFinishResultInfoFlexImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ACW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ACW {
    public static final /* synthetic */ C0ACW LIZ = new C0ACW();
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
    public static final C21247917yk LJIIJJI;
    public static final C21247817yj LJIIL;

    public static C21247817yj LIZ() {
        return LJIIL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("battle_settings", 2, new C21247617yh("webcast.im.BattleSettings"), new AObjectS15S0000000_5(674));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("battle_scores", 4, new C1607280rop(new C21247617yh("webcast.data.BattleScore")), new AObjectS15S0000000_5(692));
        LIZJ = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("end_reason", 8, c260330A2a, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("breakthrough_info", 14, new C21247617yh("webcast.data.BreakthroughInfo"), new AObjectS15S0000000_5(709));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("skin_config", 15, new C21247617yh("webcast.data.BattleSkinConfig"), new AObjectS15S0000000_5(726));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("skin_type", 16, c260330A2a, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("event_tracking_info", 18, C260390A2g.LIZJ, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("survival_info", 17, new C21247617yh("webcast.data.SurvivalInfo"), new AObjectS15S0000000_5(744));
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk(MiPushMessage.KEY_EXTRA, 20, new C21247617yh("webcast.im.LinkmicBattleFinishExtra"), new AObjectS15S0000000_5(762));
        LJIIIZ = c21247917yk9;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk10 = new C21247917yk("user_infos", 12, new C1607300ror(c0a2z, new C21247617yh("webcast.data.BattleUserInfo")), new AObjectS15S0000000_5(780));
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("grade_changes", 6, new C1607300ror(c0a2z, new C21247617yh("webcast.data.BattleStarActivityGradeChange")), new AObjectS15S0000000_5(798));
        LJIIJJI = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk2, c21247917yk10, c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk9, c21247917yk, c21247917yk6, c21247917yk11, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleFinishResultInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicBattleFinish");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        LJIIL = new C21247817yj(IBattleFinishResultInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
