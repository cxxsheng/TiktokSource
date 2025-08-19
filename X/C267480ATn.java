package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorApplyDataExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorApplyDataBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ATn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267480ATn {
    public static final /* synthetic */ C267480ATn LIZ = new C267480ATn();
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

    public static C21247817yj LIZ() {
        return LJIIL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("vendor", 1, C260330A2a.LIZJ, null);
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("sign_extra", 2, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("wait_sec", 10, C0A2Z.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("apply_version_info", 11, new C21247617yh("webcast.data.UserVersionInfo"), new AObjectS15S0000000_5(506));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("linkmic_id_str", 4, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("multi_rtc_info", 6, new C21247617yh("webcast.data.MultiRtcInfo"), new AObjectS15S0000000_5(521));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("multi_live_core_info", 7, new C21247617yh("webcast.data.MultiLiveCoreInfo"), new AObjectS15S0000000_5(539));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("multi_channel_info", 8, new C21247617yh("webcast.data.MultiChannelInfo"), new AObjectS15S0000000_5(558));
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("pre_rtc_info", 9, new C21247617yh("webcast.data.PreRTCInfo"), new AObjectS15S0000000_5(574));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("linkmic_lynx_data", 13, c260390A2g, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("event_tracking_info", 14, c260390A2g, null);
        LJIIJJI = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk3, c21247917yk, c21247917yk2, c21247917yk4, c21247917yk10, c21247917yk9, c21247917yk7, c21247917yk6, c21247917yk5, c21247917yk11};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorApplyDataExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.ApplyResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IAnchorApplyDataBridge.class}[0];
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
        } while (i < 11);
        LJIIL = new C21247817yj(IAnchorApplyDataExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
