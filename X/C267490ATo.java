package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ISwitchSceneDataExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ATo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267490ATo {
    public static final /* synthetic */ C267490ATo LIZ = new C267490ATo();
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
    public static final C21247917yk LJIIL;
    public static final C21247917yk LJIILIIL;
    public static final C21247817yj LJIILJJIL;

    public static C21247817yj LIZ() {
        return LJIILJJIL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("multi_channel_info", 9, new C21247617yh("webcast.data.MultiChannelInfo"), new AObjectS15S0000000_5(795));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("pre_rtc_info", 16, new C21247617yh("webcast.data.PreRTCInfo"), new AObjectS15S0000000_5(813));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("multi_live_core_info", 8, new C21247617yh("webcast.data.MultiLiveCoreInfo"), new AObjectS15S0000000_5(830));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("multi_rtc_info", 7, new C21247617yh("webcast.data.MultiRtcInfo"), new AObjectS15S0000000_5(847));
        LJ = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("anchor_ui_layout", 12, c260330A2a, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(Scene.SCENE_SERVICE, 4, c260330A2a, null);
        LJI = c21247917yk6;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("live_core_ext_info", 2, c260390A2g, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("rtc_ext_info", 1, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("layout_info", 14, new C21247617yh("webcast.data.AnchorLayoutInfo"), new AObjectS15S0000000_5(865));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("linked_users", 3, new C1607280rop(new C21247617yh("webcast.data.ListUser")), new AObjectS15S0000000_5(883));
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("version", 15, C0A2Z.LIZJ, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("battle_attached_info", 17, c260390A2g, null);
        LJIIL = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("event_tracking_info", 18, c260390A2g, null);
        LJIILIIL = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk7, c21247917yk9, c21247917yk8, c21247917yk2, c21247917yk11, c21247917yk12, c21247917yk4, c21247917yk6, c21247917yk13, c21247917yk10, c21247917yk5, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ISwitchSceneDataExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SwitchSceneData");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ISwitchSceneDataBridge.class}[0];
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
        } while (i < 13);
        LJIILJJIL = new C21247817yj(ISwitchSceneDataExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
