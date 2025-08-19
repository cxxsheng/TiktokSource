package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkReplyResultExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ATp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267500ATp {
    public static final /* synthetic */ C267500ATp LIZ = new C267500ATp();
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
    public static final C21247917yk LJIILJJIL;
    public static final C21247917yk LJIILL;
    public static final C21247817yj LJIILLIIL;

    public static C21247817yj LIZ() {
        return LJIILLIIL;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("switch_to_scene", 28, c260330A2a, null);
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("access_key", 1, c260390A2g, null);
        LIZJ = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("cur_invite_num", 29, c0a2z, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("biz_join_channel", 18, C260360A2d.LIZJ, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("linked_users", 25, new C1607280rop(new C21247617yh("webcast.data.ListUser")), new AObjectS15S0000000_5(559));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("layout_info", 30, new C21247617yh("webcast.data.AnchorLayoutInfo"), new AObjectS15S0000000_5(575));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("multi_rtc_info", 32, new C21247617yh("webcast.data.MultiRtcInfo"), new AObjectS15S0000000_5(594));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("multi_live_core_info", 33, new C21247617yh("webcast.data.MultiLiveCoreInfo"), new AObjectS15S0000000_5(611));
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("pre_rtc_info", 34, new C21247617yh("webcast.data.PreRTCInfo"), new AObjectS15S0000000_5(628));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("invite_version_info", 35, new C21247617yh("webcast.data.UserVersionInfo"), new AObjectS15S0000000_5(647));
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("version", 26, c0a2z, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("to_biz_type", 37, c260330A2a, null);
        LJIIL = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("biz_type", 38, c260330A2a, null);
        LJIILIIL = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("linkmic_lynx_data", 39, c260390A2g, null);
        LJIILJJIL = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("event_tracking_info", 42, c260390A2g, null);
        LJIILL = c21247917yk15;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk13, c21247917yk12, c21247917yk9, c21247917yk11, c21247917yk7, c21247917yk15, c21247917yk5, c21247917yk2, c21247917yk10, c21247917yk14, c21247917yk4, c21247917yk8, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkReplyResultExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.ReplyResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkReplyResultBridge.class}[0];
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
        } while (i < 15);
        LJIILLIIL = new C21247817yj(ILinkReplyResultExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
