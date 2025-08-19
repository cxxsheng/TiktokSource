package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWY, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AWY {
    public static final /* synthetic */ C0AWY LIZ = new C0AWY();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247817yj LJIIIZ;

    public static C21247817yj LIZ() {
        return LJIIIZ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("message_extra", 10, new C21247617yh("webcast.data.BattleLinkerInviteMessageExtra"), new AObjectS15S0000000_5(675));
        LIZIZ = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("from_room_id", 3, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("to_room_id", 5, c0a2z, null);
        LIZLLL = c21247917yk3;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("match_type", 7, c260330A2a, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("invite_type", 6, c260330A2a, null);
        LJFF = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("client_attached_info", 9, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("battle_attached_info", 11, c260390A2g, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("wait_sec", 8, c0a2z, null);
        LJIIIIZZ = c21247917yk8;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk2, c21247917yk8, c21247917yk3, c21247917yk4, c21247917yk6, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleMatchInviteMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleMatchInviteMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IBattleMatchInviteBridge.class}[0];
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
        } while (i < 8);
        LJIIIZ = new C21247817yj(IBattleMatchInviteMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
