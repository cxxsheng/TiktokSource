package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkMicMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AVB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AVB {
    public static final /* synthetic */ C0AVB LIZ = new C0AVB();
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
        C21247917yk c21247917yk = new C21247917yk("user_scores", 17, new C1607280rop(new C21247617yh("webcast.im.LinkMicMethod.UserScores")), new AObjectS15S0000000_5(805));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("score_update_log_id", 82, C260390A2g.LIZJ, null);
        LIZJ = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("update_message_from", 84, c260330A2a, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("breakthrough_info", 87, new C21247617yh("webcast.data.BreakthroughInfo"), new AObjectS15S0000000_5(823));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("switch_play_mode", 83, c260330A2a, null);
        LJFF = c21247917yk5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("match_type", 18, c0a2z, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("battle_bar_config", 90, new C21247617yh("webcast.data.BattleBarConfig"), new AObjectS15S0000000_5(839));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("from_user", 91, new C21247617yh("webcast.data.User"), new AObjectS15S0000000_5(857));
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("auxiliary_score_infos", 92, new C1607300ror(c0a2z, new C21247617yh("webcast.data.AuxiliaryScoreInfo")), new AObjectS15S0000000_5(875));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), new AObjectS15S0000000_5(892));
        LJIIJ = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk10, c21247917yk4, c21247917yk7, c21247917yk3, c21247917yk, c21247917yk6, c21247917yk2, c21247917yk5, c21247917yk8, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkMicMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicMethod");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkMicMessageBridge.class}[0];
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
        LJIIJJI = new C21247817yj(ILinkMicMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
