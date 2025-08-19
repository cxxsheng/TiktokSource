package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleConfigSettingExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IBattleConfigSettingBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AW1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AW1 {
    public static final /* synthetic */ C0AW1 LIZ = new C0AW1();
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
    public static final C21247917yk LJIILIIL;
    public static final C21247917yk LJIILJJIL;
    public static final C21247917yk LJIILL;
    public static final C21247817yj LJIILLIIL;

    public static C21247817yj LIZ() {
        return LJIILLIIL;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("mod_type", 1, c260330A2a, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("self_data", 2, new C21247617yh("webcast.data.BattleSelfData"), new AObjectS15S0000000_5(743));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("vote_data", 3, new C21247617yh("webcast.data.VoteSetting"), new AObjectS15S0000000_5(761));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("self_setting_rate", 4, new C21247617yh("webcast.data.BattleSelfSettingRate"), new AObjectS15S0000000_5(779));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("activity_id", 16, C260390A2g.LIZJ, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("shell_config", 6, new C21247617yh("webcast.data.BattleShellConfig"), new AObjectS15S0000000_5(797));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("specify_gift_config", 8, new C21247617yh("webcast.data.SpecifyGiftConfig"), new AObjectS15S0000000_5(815));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("breakthrough_config", 7, new C21247617yh("webcast.data.BreakthroughConfig"), new AObjectS15S0000000_5(832));
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("survival_config", 12, new C21247617yh("webcast.data.SurvivalConfig"), new AObjectS15S0000000_5(849));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("play_mode", 9, c260330A2a, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("team_mode", 10, c260330A2a, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("activity_mode", 11, c260330A2a, null);
        LJIIL = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("season_config", 13, new C21247617yh("webcast.data.SeasonConfig"), new AObjectS15S0000000_5(867));
        LJIILIIL = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("custom_config", 14, new C21247617yh("webcast.data.CustomConfig"), new AObjectS15S0000000_5(885));
        LJIILJJIL = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("from_anchor_id", 15, C0A2Z.LIZJ, null);
        LJIILL = c21247917yk15;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk12, c21247917yk8, c21247917yk13, c21247917yk14, c21247917yk6, c21247917yk9, c21247917yk2, c21247917yk15, c21247917yk7, c21247917yk4, c21247917yk5, c21247917yk10, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleConfigSettingExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleConfigSetting");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IBattleConfigSettingBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        LJIILLIIL = new C21247817yj(IBattleConfigSettingExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
