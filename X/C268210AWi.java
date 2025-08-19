package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelFlexImpl;
import com.vivo.push.BuildConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268210AWi {
    public static final /* synthetic */ C268210AWi LIZ = new C268210AWi();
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
        C21247917yk c21247917yk = new C21247917yk("preview_user_list", 5, new C1607280rop(new C21247617yh("webcast.api.battle.BattleAutoMatchResult.PreviewUser")), new AObjectS15S0000000_5(BuildConfig.VERSION_CODE));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rivals", 11, new C1607280rop(new C21247617yh("webcast.api.battle.BattleAutoMatchResult.RivalInfo")), new AObjectS15S0000000_5(519));
        LIZJ = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("effect_match_path", 21, c0a2z, null);
        LIZLLL = c21247917yk3;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("show_tips", 22, c260360A2d, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("rival_room", 4, new C21247617yh("webcast.data.Room"), new AObjectS15S0000000_5(537));
        LJFF = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("default_content", 1, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("default_avatar", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(556));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("expect_time", 6, c0a2z, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("can_high_way", 8, c260360A2d, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("max_wait_time", 9, c0a2z, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("sign_extra", 10, c260390A2g, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("battle_attached_info", 19, c260390A2g, null);
        LJIIL = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("rival_user_id", 3, c0a2z, null);
        LJIILIIL = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk13, c21247917yk3, c21247917yk7, c21247917yk8, c21247917yk12, c21247917yk2, c21247917yk, c21247917yk4, c21247917yk11, c21247917yk5, c21247917yk10, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkAutoMatchModelFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.BattleAutoMatchResult.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        LJIILJJIL = new C21247817yj(ILinkAutoMatchModelFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
