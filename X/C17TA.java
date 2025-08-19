package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.revlink.impl.config.LinkPushDegradeSettingSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17TA, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17TA {
    public static final /* synthetic */ C17TA LIZ = new C17TA();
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
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("enable", 0, c260360A2d, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("enable_force", 1, c260360A2d, null);
        LIZJ = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("config", 2, new C1607300ror(c260330A2a, new C21247617yh("__serializable_object__.com.bytedance.android.live.revlink.impl.config.LinkPushDegradeSetting.PushConfig")), new AObjectS46S0000000_43(356));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("livecore_config", 3, new C1607300ror(c260330A2a, new C21247617yh("__serializable_object__.com.bytedance.android.live.revlink.impl.config.LinkPushDegradeSetting.PushConfig")), new AObjectS46S0000000_43(357));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("livecore_cap_enable", 4, c260360A2d, null);
        LJFF = c21247917yk5;
        C260380A2f c260380A2f = C260380A2f.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("livecore_cap_ratio_min", 5, c260380A2f, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("livecore_cap_ratio_max", 6, c260380A2f, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("livecore_cap_w_max", 7, c260330A2a, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("livecore_cap_h_max", 8, c260330A2a, null);
        LJIIIZ = c21247917yk9;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk8, c21247917yk7, c21247917yk, c21247917yk4, c21247917yk9, c21247917yk5, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkPushDegradeSettingSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.revlink.impl.config.LinkPushDegradeSetting");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        LJIIJ = new C21247817yj(LinkPushDegradeSettingSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
