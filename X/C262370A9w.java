package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ITeamTaskConfigFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262370A9w {
    public static final /* synthetic */ C262370A9w LIZ = new C262370A9w();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247817yj LJIIIIZZ;

    public static C21247817yj LIZ() {
        return LJIIIIZZ;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("period_config", 1, new C1607300ror(c0a2z, new C21247617yh("webcast.data.TeamTask.PeriodConfig")), new AObjectS15S0000000_5(495));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("reward_buff_multiple", 2, c0a2z, null);
        LIZJ = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("task_type", 3, c260330A2a, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("target_type", 5, c260330A2a, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("reward_type", 6, c260330A2a, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("stage_reward_buff_multiple", 8, new C1607280rop(c0a2z), null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("team_work_team_task_type", 7, c260330A2a, null);
        LJII = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk7, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ITeamTaskConfigFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TeamTask.Config");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        LJIIIIZZ = new C21247817yj(ITeamTaskConfigFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
