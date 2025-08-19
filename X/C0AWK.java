package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AWK {
    public static final /* synthetic */ C0AWK LIZ = new C0AWK();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247817yj LJIIIZ;

    public static C21247817yj LIZ() {
        return LJIIIZ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("config", 6, new C21247617yh("webcast.api.battle.RivalsRecommendResponse.AutoMatchInfoConfig"), new AObjectS15S0000000_5(828));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("match_text", 8, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(845));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("new_anchor_match_text", 9, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(863));
        LIZLLL = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("main_title", 1, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("sub_title", 2, c260390A2g, null);
        LJFF = c21247917yk5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("wait_sec", 3, c0a2z, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("accelerate_limit", 5, c0a2z, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("default_wait_limit", 7, c0a2z, null);
        LJIIIIZZ = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk7, c21247917yk2, c21247917yk8, c21247917yk, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IRecommendAutoMatchInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsRecommendResponse.AutoMatchInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        LJIIIZ = new C21247817yj(IRecommendAutoMatchInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
