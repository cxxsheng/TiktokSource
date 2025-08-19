package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattlePanelFlexImpl;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AW0, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AW0 {
    public static final /* synthetic */ C0AW0 LIZ = new C0AW0();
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
    public static final C21247817yj LJIILJJIL;

    public static C21247817yj LIZ() {
        return LJIILJJIL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("panel_title", 1, new C21247617yh("webcast.data.PanelTitle"), new AObjectS15S0000000_5(851));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("panel_btn", 2, new C21247617yh("webcast.api.battle.PanelBtn"), new AObjectS15S0000000_5(869));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("self_opt_id", 4, C0A2Z.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("self_data", 5, new C21247617yh("webcast.data.BattleSelfData"), new AObjectS15S0000000_5(886));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("shell_config", 7, new C21247617yh("webcast.data.BattleShellConfig"), new AObjectS15S0000000_5(903));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("battle_panel_type", 6, C260330A2a.LIZJ, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("is_forbidden", 8, C260360A2d.LIZJ, null);
        LJII = c21247917yk7;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("forbidden_text", 9, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("tag_text", 10, c260390A2g, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("specify_gift_config", 11, new C21247617yh("webcast.data.SpecifyGiftConfig"), new AObjectS15S0000000_5(921));
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("custom_config", 12, new C21247617yh("webcast.data.CustomConfig"), new AObjectS15S0000000_5(482));
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("back_img", 13, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(LivePhotoEditExperiments.DEFAULT));
        LJIIL = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("game_config", 14, new C21247617yh("webcast.api.battle.ProfitGameConfig"), new AObjectS15S0000000_5(516));
        LJIILIIL = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk9, c21247917yk11, c21247917yk, c21247917yk5, c21247917yk13, c21247917yk4, c21247917yk8, c21247917yk10, c21247917yk12, c21247917yk7, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattlePanelFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.BattlePanel");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        LJIILJJIL = new C21247817yj(IBattlePanelFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
