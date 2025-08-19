package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AV6, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AV6 {
    public static final /* synthetic */ C0AV6 LIZ = new C0AV6();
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
        C21247917yk c21247917yk = new C21247917yk("invite_content", 3, new C21247617yh("webcast.im.BattleAuxiliaryMessage.InviteContent"), new AObjectS15S0000000_5(584));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("reply_content", 4, new C21247617yh("webcast.im.BattleAuxiliaryMessage.ReplyContent"), new AObjectS15S0000000_5(602));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("switch_content", 5, new C21247617yh("webcast.im.BattleAuxiliaryMessage.SwitchContent"), new AObjectS15S0000000_5(619));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("close_content", 6, new C21247617yh("webcast.im.BattleAuxiliaryMessage.CloseContent"), new AObjectS15S0000000_5(637));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("reject_content", 7, new C21247617yh("webcast.im.BattleAuxiliaryMessage.RejectContent"), new AObjectS15S0000000_5(656));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("type", 2, C260330A2a.LIZJ, null);
        LJI = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleAuxiliaryMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleAuxiliaryMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IBattleAuxiliaryMessageBridge.class}[0];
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
        } while (i < 6);
        LJII = new C21247817yj(IBattleAuxiliaryMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
