package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsgFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09uA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2561909uA {
    public static final /* synthetic */ C2561909uA LIZ = new C2561909uA();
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
    public static final C21247817yj LJIILIIL;

    public static C21247817yj LIZ() {
        return LJIILIIL;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("match_type", 21, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("preview_user_list", 5, new C1607280rop(new C21247617yh("webcast.im.BattleAutoMatchMessage.PreviewUser")), new AObjectS15S0000000_5(591));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rivals", 11, new C1607280rop(new C21247617yh("webcast.im.BattleAutoMatchMessage.RivalInfo")), new AObjectS15S0000000_5(608));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rival_room", 4, new C21247617yh("webcast.data.Room"), new AObjectS15S0000000_5(625));
        LJ = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("default_content", 1, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("default_avatar", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(644));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("expect_time", 6, c0a2z, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("can_high_way", 8, C260360A2d.LIZJ, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("max_wait_time", 9, c0a2z, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("sign_extra", 10, c260390A2g, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("battle_attached_info", 19, c260390A2g, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("rival_user_id", 3, c0a2z, null);
        LJIIL = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk2, c21247917yk10, c21247917yk12, c21247917yk4, c21247917yk, c21247917yk6, c21247917yk7, c21247917yk9, c21247917yk11, c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkAutoMatchModelMsgFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleAutoMatchMessage.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        LJIILIIL = new C21247817yj(ILinkAutoMatchModelMsgFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
