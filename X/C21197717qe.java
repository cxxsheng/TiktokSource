package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfigFlexImpl;
import com.bytedance.vcloud.vctrace.BuildConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17qe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21197717qe {
    public static final /* synthetic */ C21197717qe LIZ = new C21197717qe();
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

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("scenes", 1, new C1607280rop(c0a2z), null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("allow_list_id", 2, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("first_config", 3, new C21247617yh("webcast.api.dress.GuestBattleFirstConfig"), new AObjectS46S0000000_43(187));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("straggler_config", 4, new C21247617yh("webcast.api.dress.GuestBattleStragglerConfig"), new AObjectS46S0000000_43(BuildConfig.VERSION_CODE));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("banner_bg", 5, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(193));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("battle_ranklist_crown_bg", 6, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(197));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("play_bg", 7, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(201));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("global", 8, C260360A2d.LIZJ, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("play_rule_img", 9, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(205));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("second_place_config", 10, new C21247617yh("webcast.api.dress.GuestBattlePlayerConfig"), new AObjectS46S0000000_43(208));
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("third_place_config", 11, new C21247617yh("webcast.api.dress.GuestBattlePlayerConfig"), new AObjectS46S0000000_43(212));
        LJIIJJI = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk10, c21247917yk2, c21247917yk7, c21247917yk9, c21247917yk, c21247917yk6, c21247917yk8, c21247917yk3, c21247917yk11};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IGuestBattleThemeElementConfigFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.dress.GuestBattleThemeElementConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        LJIIL = new C21247817yj(IGuestBattleThemeElementConfigFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
