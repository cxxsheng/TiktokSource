package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleUserInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AVD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AVD {
    public static final /* synthetic */ C0AVD LIZ = new C0AVD();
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
    public static final C21247917yk LJIIL;
    public static final C21247817yj LJIILIIL;

    public static C21247817yj LIZ() {
        return LJIILIIL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.BattleUserInfo.BaseUserInfo"), new AObjectS15S0000000_5(820));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tags", 2, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), new AObjectS15S0000000_5(837));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("consecutive_record", 3, new C21247617yh("webcast.data.BattleConsecutiveRecordInfo"), new AObjectS15S0000000_5(854));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("grade", 4, new C21247617yh("webcast.data.BattleStarActivityGrade"), new AObjectS15S0000000_5(872));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("grade_change", 5, new C21247617yh("webcast.data.BattleStarActivityGradeChange"), new AObjectS15S0000000_5(889));
        LJFF = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("team_coach_score", 6, c260390A2g, null);
        LJI = c21247917yk6;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("pk_role", 7, c260330A2a, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("pk_result", 8, c260330A2a, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("activity_user", 9, new C21247617yh("webcast.data.ActivityUser"), new AObjectS15S0000000_5(906));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("multi_pk_team_id", 10, C0A2Z.LIZJ, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("battle_start_desc_text", 11, c260390A2g, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("user_img_flip_info", 12, new C21247617yh("webcast.data.BattleUserInfo.UserImgFlipInfo"), new AObjectS15S0000000_5(924));
        LJIIL = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk10, c21247917yk3, c21247917yk11, c21247917yk9, c21247917yk5, c21247917yk4, c21247917yk6, c21247917yk7, c21247917yk, c21247917yk8, c21247917yk12, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleUserInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleUserInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        LJIILIIL = new C21247817yj(IBattleUserInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
