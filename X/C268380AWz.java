package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IProfitGameStatusMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IProfitGameStatusMessageBridget;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268380AWz {
    public static final /* synthetic */ C268380AWz LIZ = new C268380AWz();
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
    public static final C21247917yk LJIILLIIL;
    public static final C21247917yk LJIIZILJ;
    public static final C21247917yk LJIJ;
    public static final C21247817yj LJIJI;

    public static C21247817yj LIZ() {
        return LJIJI;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("status", 2, c260330A2a, null);
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("room_id", 3, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("stream_url", 4, new C21247617yh("webcast.data.StreamUrl"), new AObjectS15S0000000_5(687));
        LIZLLL = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("game_id", 5, c0a2z, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(Constants.APP_ID, 6, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("link_game_id", 7, c0a2z, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("android_stream_url", 9, new C21247617yh("webcast.data.StreamUrl"), new AObjectS15S0000000_5(704));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("game_extra", 10, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("push_stream_type", 11, c260330A2a, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("game_type", 13, c0a2z, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("init_param", 14, c260390A2g, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("anchor_open_id", 15, c260390A2g, null);
        LJIIL = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("linker_extra", 12, c260390A2g, null);
        LJIILIIL = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk(MiPushCommandMessage.KEY_REASON, 16, c260330A2a, null);
        LJIILJJIL = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("server_rtc_stream", 17, C260360A2d.LIZJ, null);
        LJIILL = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("track_info", 18, new C1607300ror(c260390A2g, c260390A2g), null);
        LJIILLIIL = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("channel_id", 19, c0a2z, null);
        LJIIZILJ = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("biz_type", 20, c260330A2a, null);
        LJIJ = c21247917yk18;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk14, c21247917yk18, c21247917yk10, c21247917yk6, c21247917yk7, c21247917yk12, c21247917yk13, c21247917yk9, c21247917yk8, c21247917yk11, c21247917yk16, c21247917yk5, c21247917yk15, c21247917yk17, c21247917yk3, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IProfitGameStatusMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ProfitGameStatusMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IProfitGameStatusMessageBridget.class}[0];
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
        } while (i < 18);
        LJIJI = new C21247817yj(IProfitGameStatusMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
