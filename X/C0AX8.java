package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorLinkmicUserSettingsFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AX8, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AX8 {
    public static final /* synthetic */ C0AX8 LIZ = new C0AX8();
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
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("is_turn_on", 1, c260360A2d, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("accept_multi_linkmic", 2, c260360A2d, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("accept_not_follower_invite", 3, c260360A2d, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("allow_gift_to_other_anchors", 4, c260360A2d, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("accept_friend_invite", 5, c260360A2d, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("accept_hourly_rank_invite", 6, c260360A2d, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("accept_popularity_rank_invite", 7, c260360A2d, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("accept_recommend_search_invite", 8, c260360A2d, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("accept_big_small_layout", 9, c260360A2d, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("linkmic_allow_gift_to_other_anchors", 10, c260360A2d, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("pk_allow_gift_to_other_anchors", 11, c260360A2d, null);
        LJIIJJI = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk7, c21247917yk9, c21247917yk5, c21247917yk10, c21247917yk4, c21247917yk6, c21247917yk, c21247917yk2, c21247917yk8, c21247917yk11};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorLinkmicUserSettingsFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnchorLinkmicUserSettings");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        LJIIL = new C21247817yj(IAnchorLinkmicUserSettingsFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
