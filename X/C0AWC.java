package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IReserveRecordFlexImpl;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AWC {
    public static final /* synthetic */ C0AWC LIZ = new C0AWC();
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
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("reserve_id", 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), new AObjectS15S0000000_5(933));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room", 3, new C21247617yh("webcast.data.Room"), new AObjectS15S0000000_5(493));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("tags", 4, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), new AObjectS15S0000000_5(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("desc_text", 5, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("invite_button", 6, new C21247617yh("webcast.api.battle.ReserveRecord.Button"), new AObjectS15S0000000_5(526));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("reply_button", 7, new C21247617yh("webcast.api.battle.ReserveRecord.Button"), new AObjectS15S0000000_5(545));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("battle_attached_info", 8, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk8, c21247917yk3, c21247917yk4, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IReserveRecordFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.ReserveRecord");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        LJIIIZ = new C21247817yj(IReserveRecordFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
