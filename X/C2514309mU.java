package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleTeamTaskMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09mU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2514309mU {
    public static final /* synthetic */ C2514309mU LIZ = new C2514309mU();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    public static C21247817yj LIZ() {
        return LIZLLL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("team_task", 2, new C21247617yh("webcast.data.TeamTask"), new AObjectS15S0000000_5(699));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("team_task_json", 3, C260390A2g.LIZJ, null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkMicBattleTeamTaskMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleTeamTaskMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkMicBattleTeamTaskMessageBridge.class}[0];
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
        } while (i < 2);
        LIZLLL = new C21247817yj(ILinkMicBattleTeamTaskMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
