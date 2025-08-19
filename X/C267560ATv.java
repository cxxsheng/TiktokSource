package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkerMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ATv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267560ATv {
    public static final /* synthetic */ C267560ATv LIZ = new C267560ATv();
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
    public static final C21247817yj LJIJJ;

    public static C21247817yj LIZ() {
        return LJIJJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("linked_list_change_content", 13, new C21247617yh("webcast.im.LinkerLinkedListChangeContent"), new AObjectS15S0000000_5(666));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("waiting_list_change_content", 15, new C21247617yh("webcast.im.LinkerWaitingListChangeContent"), new AObjectS15S0000000_5(930));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("cancel_content", 11, new C21247617yh("webcast.im.LinkerCancelContent"), new AObjectS15S0000000_5(490));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("invite_content", 5, new C21247617yh("webcast.im.LinkerInviteContent"), new AObjectS15S0000000_5(684));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("reply_content", 6, new C21247617yh("webcast.im.LinkerReplyContent"), new AObjectS15S0000000_5(701));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("cross_room_rtc_info_content", 48, new C21247617yh("webcast.im.CrossRoomRTCInfoContent"), new AObjectS15S0000000_5(719));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("switch_scene_content", 31, new C21247617yh("webcast.im.LinkerSwitchSceneContent"), new AObjectS15S0000000_5(736));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("close_content", 8, new C21247617yh("webcast.im.LinkerCloseContent"), new AObjectS15S0000000_5(754));
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("ban_content", 16, new C21247617yh("webcast.im.LinkerBanContent"), new AObjectS15S0000000_5(772));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("anchor_update_layout_content", 50, new C21247617yh("webcast.im.AnchorUpdateLayoutContent"), new AObjectS15S0000000_5(790));
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("change_multi_pk_team_info_content", 41, new C21247617yh("webcast.im.LinkerChangeMultiPKTeamInfoContent"), new AObjectS15S0000000_5(808));
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("cross_room_update_content", 40, new C21247617yh("webcast.im.LinkerCrossRoomUpdateContent"), new AObjectS15S0000000_5(825));
        LJIIL = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("anchor_update_linkmic_config_content", 49, new C21247617yh("webcast.im.AnchorUpdateLinkmicConfigContent"), new AObjectS15S0000000_5(842));
        LJIILIIL = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("switch_channel_invite_content", 60, new C21247617yh("webcast.im.LinkerSwitchChannelInviteContent"), new AObjectS15S0000000_5(860));
        LJIILJJIL = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("switch_channel_reply_content", 61, new C21247617yh("webcast.im.LinkerSwitchChannelReplyContent"), new AObjectS15S0000000_5(878));
        LJIILL = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("switch_channel_cancel_content", 62, new C21247617yh("webcast.im.LinkerSwitchChannelCancelContent"), new AObjectS15S0000000_5(895));
        LJIILLIIL = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("version", 203, C0A2Z.LIZJ, null);
        LJIIZILJ = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("linkmic_lynx_data", 204, C260390A2g.LIZJ, null);
        LJIJ = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), new AObjectS15S0000000_5(912));
        LJIJI = c21247917yk19;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk14, c21247917yk9, c21247917yk16, c21247917yk, c21247917yk17, c21247917yk6, c21247917yk10, c21247917yk11, c21247917yk19, c21247917yk7, c21247917yk13, c21247917yk8, c21247917yk12, c21247917yk18, c21247917yk3, c21247917yk5, c21247917yk15, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkerMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkerMessageBridge.class}[0];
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
        } while (i < 19);
        LJIJJ = new C21247817yj(ILinkerMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
