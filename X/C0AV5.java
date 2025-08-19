package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge;
import com.bytedance.android.livesdk.link.model.main.IMainBattleAuxiliaryMessageExtensionImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AV5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AV5 {
    public static final /* synthetic */ C0AV5 LIZ = new C0AV5();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247817yj LJIIIIZZ;

    public static C21247817yj LIZ() {
        return LJIIIIZZ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("update_content", 8, new C21247617yh("webcast.im.BattleAuxiliaryMessage.UpdateContent"), new AObjectS15S0000000_5(985));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("invite_content", 3, new C21247617yh("webcast.im.BattleAuxiliaryMessage.InviteContent"), new AObjectS15S0000000_5(986));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("reply_content", 4, new C21247617yh("webcast.im.BattleAuxiliaryMessage.ReplyContent"), new AObjectS15S0000000_5(987));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("switch_content", 5, new C21247617yh("webcast.im.BattleAuxiliaryMessage.SwitchContent"), new AObjectS15S0000000_5(988));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("close_content", 6, new C21247617yh("webcast.im.BattleAuxiliaryMessage.CloseContent"), new AObjectS15S0000000_5(989));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("reject_content", 7, new C21247617yh("webcast.im.BattleAuxiliaryMessage.RejectContent"), new AObjectS15S0000000_5(990));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("type", 2, C260330A2a.LIZJ, null);
        LJII = c21247917yk7;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk, c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainBattleAuxiliaryMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleAuxiliaryMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IBattleAuxiliaryMessageBridge.class}[0];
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
        } while (i < 7);
        LJIIIIZZ = new C21247817yj(IMainBattleAuxiliaryMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
