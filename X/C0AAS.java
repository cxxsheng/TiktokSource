package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkmicMediaInfoExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AAS, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AAS {
    public static final /* synthetic */ C0AAS LIZ = new C0AAS();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    public static C21247817yj LIZ() {
        return LJFF;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rtc_ext_info", 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linkmic_id_str", 2, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("multi_rtc_info", 4, new C21247617yh("webcast.data.MultiRtcInfo"), new AObjectS15S0000000_5(861));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("multi_live_core_info", 5, new C21247617yh("webcast.data.MultiLiveCoreInfo"), new AObjectS15S0000000_5(879));
        LJ = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicMediaInfoExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicMediaInfo");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkmicMediaInfoBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        LJFF = new C21247817yj(ILinkmicMediaInfoExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
