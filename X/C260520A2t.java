package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMetaFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260520A2t {
    public static final /* synthetic */ C260520A2t LIZ = new C260520A2t();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247817yj LJIIIZ;

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("meta_id", 2, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("position", 3, C260330A2a.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("template", 4, c0a2z, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("freq_ctrl_params_list", 5, new C1607280rop(new C21247617yh("webcast.data.FreqCtrlParams")), new AObjectS46S0000000_43(303));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("duration", 6, c0a2z, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("refresh_params_list", 7, new C1607280rop(new C21247617yh("webcast.data.RefreshParams")), new AObjectS15S0000000_5(979));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("priority", 8, c0a2z, null);
        LJIIIIZZ = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk6, c21247917yk2, c21247917yk7, c21247917yk, c21247917yk3, c21247917yk8, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TouchPositionMetaFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TouchPositionMeta");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        LJIIIZ = new C21247817yj(TouchPositionMetaFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
