package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorPermitDataExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorPermitDataBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ATm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267470ATm {
    public static final /* synthetic */ C267470ATm LIZ = new C267470ATm();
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
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("linkmic_id_str", 14, c260390A2g, null);
        LIZIZ = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("link_mic_id", 2, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rtc_ext_info", 5, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("multi_channel_info", 15, new C21247617yh("webcast.data.MultiChannelInfo"), new AObjectS15S0000000_5(529));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("channel_id", 8, c0a2z, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("layout_info", 19, new C21247617yh("webcast.data.AnchorLayoutInfo"), new AObjectS15S0000000_5(548));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("apply_version_info", 20, new C21247617yh("webcast.data.UserVersionInfo"), new AObjectS15S0000000_5(566));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("linkmic_lynx_data", 21, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("event_tracking_info", 22, c260390A2g, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("from_uid", 9, c0a2z, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("to_uid", 10, c0a2z, null);
        LJIIJJI = c21247917yk11;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk6, c21247917yk3, c21247917yk11, c21247917yk7, c21247917yk8, c21247917yk5, c21247917yk2, c21247917yk10, c21247917yk, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorPermitDataExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.PermitResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IAnchorPermitDataBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        LJIIL = new C21247817yj(IAnchorPermitDataExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
