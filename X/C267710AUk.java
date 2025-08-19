package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267710AUk {
    public static final /* synthetic */ C267710AUk LIZ = new C267710AUk();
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
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("text_type", 2, c260330A2a, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("label", 3, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("anchor_layer", 4, c260330A2a, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("linker_info", 5, new C21247617yh("webcast.data.RivalExtraInfo.LinkerInfo"), new AObjectS15S0000000_5(580));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("linkmic_user_settings", 6, new C21247617yh("webcast.data.AnchorLinkmicUserSettings"), new AObjectS15S0000000_5(598));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("battle_user_settings", 7, new C21247617yh("webcast.data.BattleUserSettings"), new AObjectS15S0000000_5(615));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("video_show_score", 8, C0A2Z.LIZJ, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("game_info", 9, new C21247617yh("webcast.data.RivalExtraInfo.GameInfo"), new AObjectS15S0000000_5(633));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("recommend_info", 11, c260390A2g, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("sign_extra", 10, c260390A2g, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("from_server_invite_type", 12, c260330A2a, null);
        LJIIL = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk2, c21247917yk7, c21247917yk11, c21247917yk6, c21247917yk12, c21247917yk4, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk9, c21247917yk10};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IRivalExtraInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RivalExtraInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        LJIILIIL = new C21247817yj(IRivalExtraInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
