package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revlink.impl.config.LivePkInviteConfigSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17Tm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21077517Tm {
    public static final /* synthetic */ C21077517Tm LIZ = new C21077517Tm();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247817yj LJIIIIZZ;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("live_pk_disable_frequency_control", 0, C260360A2d.LIZJ, null);
        LIZIZ = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("start_limit_interval", 1, c260330A2a, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("initiative_end_times_limit", 2, c260330A2a, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("end_limit_interval", 3, c260330A2a, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("continuous_refused_limit_interval", 4, c260330A2a, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("refused_times_limit", 5, c260330A2a, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("rufused_limit_interval", 6, c260330A2a, null);
        LJII = c21247917yk7;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk2, c21247917yk7, c21247917yk6, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LivePkInviteConfigSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.revlink.impl.config.LivePkInviteConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        LJIIIIZZ = new C21247817yj(LivePkInviteConfigSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
