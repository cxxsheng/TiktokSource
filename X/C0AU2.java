package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleSeasonPkResultMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IBattleSeasonPkResultMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AU2, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AU2 {
    public static final /* synthetic */ C0AU2 LIZ = new C0AU2();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("pk_result", 2, new C21247617yh("webcast.im.BattleSeasonPKResultMessage.PKResult"), new AObjectS15S0000000_5(660));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("upgrade_result", 3, new C21247617yh("webcast.im.BattleSeasonPKResultMessage.UpgradeResult"), new AObjectS15S0000000_5(677));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("get_grade_info", 4, new C21247617yh("webcast.im.BattleSeasonPKResultMessage.GetGradeInfo"), new AObjectS15S0000000_5(695));
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleSeasonPkResultMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleSeasonPKResultMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IBattleSeasonPkResultMessageBridge.class}[0];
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
        LJ = new C21247817yj(IBattleSeasonPkResultMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
