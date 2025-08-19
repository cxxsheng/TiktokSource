package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig_IGuestBattleGradeConfigFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21198017qh {
    public static final /* synthetic */ C21198017qh LIZ = new C21198017qh();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("play_value_icon", 2, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(219));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("linkmic_effect", 3, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(223));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("beauty_effect_id", 4, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("result_effect", 5, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(227));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("decoration_id", 6, c260390A2g, null);
        LJI = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk4, c21247917yk, c21247917yk5, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IGuestBattleThemeElementConfig_IGuestBattleGradeConfigFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.dress.GuestBattleGradeConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        LJII = new C21247817yj(IGuestBattleThemeElementConfig_IGuestBattleGradeConfigFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
