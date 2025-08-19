package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleSkinConfigFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AWV {
    public static final /* synthetic */ C0AWV LIZ = new C0AWV();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247917yk LJIIIZ;
    public static final C21247817yj LJIIJ;

    public static C21247817yj LIZ() {
        return LJIIJ;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("start_animation_url", 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("win_animation_url", 2, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("lose_animation_url", 3, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("draw_animation_url", 4, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("is_show_enter_user_info", 5, C260360A2d.LIZJ, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("room_bg_top_image", 7, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(712));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("room_bg_bottom_image", 8, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(729));
        LJII = c21247917yk7;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("enter_user_info_position", 9, c0a2z, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("enter_show_time_ms", 10, c0a2z, null);
        LJIIIZ = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk9, c21247917yk5, c21247917yk6, c21247917yk7, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleSkinConfigFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleSkinConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        LJIIJ = new C21247817yj(IBattleSkinConfigFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
