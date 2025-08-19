package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleStateSyncMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IBattleStateSyncMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2491109ik {
    public static final /* synthetic */ C2491109ik LIZ = new C2491109ik();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("battle_settings", 2, new C21247617yh("webcast.im.BattleSettings"), new AObjectS15S0000000_5(801));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("survival_info", 3, new C21247617yh("webcast.data.SurvivalInfo"), new AObjectS15S0000000_5(819));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("score_version", 5, C0A2Z.LIZJ, null);
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleStateSyncMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleStateSyncMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IBattleStateSyncMessageBridge.class}[0];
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
        } while (i < 3);
        LJ = new C21247817yj(IBattleStateSyncMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
