package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequestSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21122917ea {
    public static final /* synthetic */ C21122917ea LIZ = new C21122917ea();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("state", 0, C260330A2a.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("state_started", 1, new C21247617yh("__serializable_object__.com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest.StateStarted"), new AObjectS46S0000000_43(369));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("state_loaded", 2, new C21247617yh("__serializable_object__.com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest.StateLoaded"), new AObjectS46S0000000_43(370));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("state_stopped", 3, new C21247617yh("__serializable_object__.com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest.StateStopped"), new AObjectS46S0000000_43(371));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("service_version", 4, C260390A2g.LIZJ, null);
        LJFF = c21247917yk5;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(NotifyServiceCenterStateRequestSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(NotifyServiceCenterStateRequestSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
