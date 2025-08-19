package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revlink.impl.config.LinkPerformanceSetting_SceneConfigSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17TL, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17TL {
    public static final /* synthetic */ C17TL LIZ = new C17TL();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("enable", 0, C260360A2d.LIZJ, null);
        LIZIZ = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("monitor_delay", 1, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("interval", 2, c0a2z, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("interval_audience", 3, c0a2z, null);
        LJ = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("sample_count", 4, c260330A2a, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("sample_count_audience", 5, c260330A2a, null);
        LJI = c21247917yk6;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkPerformanceSetting_SceneConfigSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.revlink.impl.config.LinkPerformanceSetting.SceneConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        LJII = new C21247817yj(LinkPerformanceSetting_SceneConfigSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
