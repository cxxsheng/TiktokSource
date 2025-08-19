package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleActivityUserFlexImpl;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268330AWu {
    public static final /* synthetic */ C268330AWu LIZ = new C268330AWu();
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
    public static final C21247817yj LJIIJJI;

    public static C21247817yj LIZ() {
        return LJIIJJI;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("activity_name", 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("display_tab_text", 2, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(918));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_id", 3, C0A2Z.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("user_id_str", 4, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("labels", 5, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), new AObjectS15S0000000_5(479));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("sub_tab_text", 6, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("is_valid", 7, C260360A2d.LIZJ, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("message", 8, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("button_image", 9, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(497));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("back_ground_images", 10, new C1607280rop(new C21247617yh("webcast.data.Image")), new AObjectS15S0000000_5(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        LJIIJ = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk7, c21247917yk9, c21247917yk8, c21247917yk10, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleActivityUserFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ActivityUser");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        LJIIJJI = new C21247817yj(IBattleActivityUserFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
