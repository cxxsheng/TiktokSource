package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.ILinkRoomBattleReplyContentBridgeFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09yw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2591509yw {
    public static final /* synthetic */ C2591509yw LIZ = new C2591509yw();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    public static C21247817yj LIZ() {
        return LJII;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("reply_type", 1, c260330A2a, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("start_type", 2, c260330A2a, null);
        LIZJ = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("invitee_room_id", 3, c0a2z, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("follow_status", 5, c0a2z, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("reply_toast", 7, C260390A2g.LIZJ, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("reply_operate", 8, c260330A2a, null);
        LJI = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk4, c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkRoomBattleReplyContentBridgeFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicRoomBattleReplyContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        LJII = new C21247817yj(ILinkRoomBattleReplyContentBridgeFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
