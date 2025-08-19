package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260500A2r {
    public static final /* synthetic */ C260500A2r LIZ = new C260500A2r();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247917yk LJIIIZ;
    public static final C21247817yj LJIIJ;

    public static C21247817yj LIZ() {
        return LJIIJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("battle_settings", 2, new C21247617yh("webcast.im.BattleSettings"), new AObjectS15S0000000_5(609));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("skin_type", 5, C260330A2a.LIZJ, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("skin_config", 11, new C21247617yh("webcast.data.BattleSkinConfig"), new AObjectS15S0000000_5(626));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("normal_to_multiple", 10, C260360A2d.LIZJ, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("link_icon_config", 12, new C21247617yh("webcast.data.LinkIconConfig"), new AObjectS15S0000000_5(645));
        LJFF = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("request_source", 13, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("event_tracking_info", 14, c260390A2g, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("battle_attached_info", 15, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("user_infos", 6, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.BattleUserInfo")), new AObjectS15S0000000_5(664));
        LJIIIZ = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk8, c21247917yk6, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkMicBattleMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicBattle");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkMicBattleMessageBridge.class}[0];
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
        } while (i < 9);
        LJIIJ = new C21247817yj(ILinkMicBattleMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
