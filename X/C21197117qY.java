package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.profit.dress.config.IRolePropConfigFlexImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17qY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21197117qY {
    public static final /* synthetic */ C21197117qY LIZ = new C21197117qY();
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

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("play_type", 1, new C1607280rop(c260330A2a), null);
        LIZIZ = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TOPIC, 2, new C1607280rop(c0a2z), null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("effect_scenes", 3, new C1607280rop(c260330A2a), null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("global_valid", 4, C260360A2d.LIZJ, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("allow_list_id", 5, c0a2z, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("player_prop", 6, new C1607300ror(c0a2z, new C21247617yh("webcast.api.dress.PropConfig")), new AObjectS46S0000000_43(214));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("team_player_prop", 7, new C1607300ror(c0a2z, new C21247617yh("webcast.api.dress.PlayerDecoration")), new AObjectS46S0000000_43(217));
        LJII = c21247917yk7;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("mvp_emoji_decoration_id", 8, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("blood_bar_style_webp", 9, c260390A2g, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("mvp_emoji_decoration_img", 10, c260390A2g, null);
        LJIIJ = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk7, c21247917yk10, c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk8, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IRolePropConfigFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.dress.RolePropConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        LJIIJJI = new C21247817yj(IRolePropConfigFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
