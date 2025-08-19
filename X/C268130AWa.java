package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IBattleReserveInviteMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268130AWa {
    public static final /* synthetic */ C268130AWa LIZ = new C268130AWa();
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
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from_user_id", 2, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("from_room_id", 3, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("to_user_id", 4, c0a2z, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("to_room_id", 5, c0a2z, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("wait_sec", 6, c0a2z, null);
        LJFF = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("client_attached_info", 7, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("reserve_id", 8, c260390A2g, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("invite_room", 9, new C21247617yh("webcast.data.Room"), new AObjectS15S0000000_5(728));
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("tips", 10, c260390A2g, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("option", 11, new C21247617yh("webcast.data.BattleReserveOption"), new AObjectS15S0000000_5(746));
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("tags", 12, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), new AObjectS15S0000000_5(764));
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("from_open_id", 5000, c260390A2g, null);
        LJIIL = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("to_open_id", 5001, c260390A2g, null);
        LJIILIIL = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk12, c21247917yk8, c21247917yk9, c21247917yk11, c21247917yk13, c21247917yk3, c21247917yk4, c21247917yk7, c21247917yk6, c21247917yk, c21247917yk10};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleReserveInviteMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleReserveInviteMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IBattleReserveInviteMessageBridge.class}[0];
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
        LJIILJJIL = new C21247817yj(IBattleReserveInviteMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
