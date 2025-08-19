package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponseFlexImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17sL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21208217sL {
    public static final /* synthetic */ C21208217sL LIZ = new C21208217sL();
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
        C21247917yk c21247917yk = new C21247917yk("score", 1, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("level", 2, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("this_grade_min_diamond", 3, c0a2z, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("this_grade_max_diamond", 4, c0a2z, null);
        LJ = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("grade_describe", 5, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("new_im_icon_with_level", 6, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(287));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("new_live_icon", 7, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(288));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("buff_info", 8, new C21247617yh("webcast.data.GradeBuffInfo"), new AObjectS46S0000000_43(289));
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("grade_describe_shining", 9, C260360A2d.LIZJ, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("describe_type", 10, C260330A2a.LIZJ, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk(MiPushMessage.KEY_EXTRA, 11, new C1607300ror(c260390A2g, c260390A2g), null);
        LJIIJJI = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk10, c21247917yk2, c21247917yk3, c21247917yk11, c21247917yk4, c21247917yk8, c21247917yk5, c21247917yk6, c21247917yk9, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PayGradeResponseFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.privilege.PayGradeResponse.Data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        LJIIL = new C21247817yj(PayGradeResponseFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
