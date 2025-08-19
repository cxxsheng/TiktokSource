package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContentExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ATu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267550ATu {
    public static final /* synthetic */ C267550ATu LIZ = new C267550ATu();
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
    public static final C21247917yk LJIJI;
    public static final C21247917yk LJIJJ;
    public static final C21247917yk LJIJJLI;
    public static final C21247917yk LJIL;
    public static final C21247917yk LJJ;
    public static final C21247917yk LJJI;
    public static final C21247917yk LJJIFFI;
    public static final C21247917yk LJJII;
    public static final C21247817yj LJJIII;

    public static C21247817yj LIZ() {
        return LJJIII;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from_room_id", 2, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("to_room_id", 24, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("multi_channel_info", 17, new C21247617yh("webcast.data.MultiChannelInfo"), new AObjectS15S0000000_5(859));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("from_user_linkmic_info", 11, new C21247617yh("webcast.im.LinkmicInfo"), new AObjectS15S0000000_5(877));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("applied_user", 25, new C21247617yh("webcast.data.ListUser"), new AObjectS15S0000000_5(894));
        LJFF = c21247917yk5;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("support_multi_invite", 27, c260360A2d, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("cur_invite_num", 28, c0a2z, null);
        LJII = c21247917yk7;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("to_linkmic_id_str", 7, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("multi_rtc_info", 12, new C21247617yh("webcast.data.MultiRtcInfo"), new AObjectS15S0000000_5(911));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("multi_live_core_info", 13, new C21247617yh("webcast.data.MultiLiveCoreInfo"), new AObjectS15S0000000_5(929));
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("to_rtc_ext_info", 3, c260390A2g, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("client_attached_info", 32, c260390A2g, null);
        LJIIL = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("invite_user", 31, new C21247617yh("webcast.data.ListUser"), new AObjectS15S0000000_5(489));
        LJIILIIL = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("tags", 30, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), new AObjectS15S0000000_5(507));
        LJIILJJIL = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("wait_sec", 29, c0a2z, null);
        LJIILL = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("support_multi_pk_team_mode", 15, c260360A2d, null);
        LJIILLIIL = c21247917yk16;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk17 = new C21247917yk("multi_pk_mode", 14, c260330A2a, null);
        LJIIZILJ = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("invite_reject_temporary_text", 18, c260390A2g, null);
        LJIJ = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("open_game_app_id", 37, c260390A2g, null);
        LJIJI = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("inviter_version_info", 33, new C21247617yh("webcast.data.UserVersionInfo"), new AObjectS15S0000000_5(523));
        LJIJJ = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("pre_rtc_info", 26, new C21247617yh("webcast.data.PreRTCInfo"), new AObjectS15S0000000_5(541));
        LJIJJLI = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("to_join_channel_id", 34, c0a2z, null);
        LJIL = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("battle_attached_info", 38, c260390A2g, null);
        LJJ = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("biz_type", 39, c260330A2a, null);
        LJJI = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("peer_desc", 45, c260390A2g, null);
        LJJIFFI = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("event_tracking_info", 42, c260390A2g, null);
        LJJII = c21247917yk26;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk25, c21247917yk3, c21247917yk, c21247917yk20, c21247917yk22, c21247917yk21, c21247917yk23, c21247917yk9, c21247917yk4, c21247917yk6, c21247917yk8, c21247917yk10, c21247917yk12, c21247917yk7, c21247917yk13, c21247917yk15, c21247917yk24, c21247917yk5, c21247917yk16, c21247917yk19, c21247917yk14, c21247917yk26, c21247917yk11, c21247917yk18, c21247917yk2, c21247917yk17};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkerInviteContentExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerInviteContent");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkerInviteContentBridge.class}[0];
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
        } while (i < 26);
        LJJIII = new C21247817yj(ILinkerInviteContentExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
