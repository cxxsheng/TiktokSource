package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revlink.impl.settings.live.model.RevAudienceSeiCheckConfigSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17U5, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17U5 {
    public static final /* synthetic */ C17U5 LIZ = new C17U5();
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

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("wait_sei_threshold", 0, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("unload_report_threshold", 1, c0a2z, null);
        LIZJ = c21247917yk2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("report_control", 2, c260360A2d, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("pk_wait_sei_threshold", 3, c0a2z, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("pk_unload_report_threshold", 4, c0a2z, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("pk_report_control", 5, c260360A2d, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("illegal_report_control", 6, c260360A2d, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("pk_illegal_report_control", 7, c260360A2d, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("max_stack", 8, C260330A2a.LIZJ, null);
        LJIIIZ = c21247917yk9;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk5, c21247917yk, c21247917yk8, c21247917yk9, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RevAudienceSeiCheckConfigSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.revlink.impl.settings.live.model.RevAudienceSeiCheckConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        LJIIJ = new C21247817yj(RevAudienceSeiCheckConfigSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
