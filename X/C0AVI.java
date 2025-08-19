package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IUpGradeResultFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AVI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AVI {
    public static final /* synthetic */ C0AVI LIZ = new C0AVI();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247817yj LJIIIIZZ;

    public static C21247817yj LIZ() {
        return LJIIIIZZ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("upgrade_img", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(582));
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("upgrade_desc", 3, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("grade_img", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(600));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("desc_bg_img", 4, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(617));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("pre_grade_desc", 5, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("after_grade_desc", 6, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("before_upgrade_img", 7, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(635));
        LJII = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk4, c21247917yk7, c21247917yk5, c21247917yk6, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IUpGradeResultFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleSeasonPKResultMessage.UpgradeResult");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        LJIIIIZZ = new C21247817yj(IUpGradeResultFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
