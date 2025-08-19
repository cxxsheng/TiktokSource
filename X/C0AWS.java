package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleInviteMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWS, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AWS {
    public static final /* synthetic */ C0AWS LIZ = new C0AWS();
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
    public static final C21247817yj LJIIJJI;

    public static C21247817yj LIZ() {
        return LJIIJJI;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("channel_id", 3, c0a2z, null);
        LIZIZ = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("invite_type", 2, c260330A2a, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("battle_config_setting", 14, new C21247617yh("webcast.data.BattleConfigSetting"), new AObjectS15S0000000_5(592));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("duration_time", 15, c0a2z, null);
        LJ = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("client_attached_info", 17, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("invite_title", 10, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("multi_pk_mode", 16, c260330A2a, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("multiple_again_prompts", 7, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("battle_id", 6, c0a2z, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("event_tracking_info", 19, c260390A2g, null);
        LJIIJ = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk8, c21247917yk9, c21247917yk6, c21247917yk4, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk7, c21247917yk10};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkMicBattleInviteMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleInviteMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkMicBattleInviteMessageBridge.class}[0];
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
        } while (i < 10);
        LJIIJJI = new C21247817yj(ILinkMicBattleInviteMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
