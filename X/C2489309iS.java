package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleEndPunishMessageExtensionImpl;
import com.bytedance.android.livesdk.message.model.ILinkMicBattleEndPunishMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09iS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2489309iS {
    public static final /* synthetic */ C2489309iS LIZ = new C2489309iS();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    public static C21247817yj LIZ() {
        return LIZLLL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("end_battle_punish_reason", 3, C260330A2a.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("battle_settings", 2, new C21247617yh("webcast.im.BattleSettings"), new AObjectS15S0000000_5(874));
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkMicBattleEndPunishMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleEndPunishMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkMicBattleEndPunishMessageBridge.class}[0];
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
        LIZLLL = new C21247817yj(ILinkMicBattleEndPunishMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
