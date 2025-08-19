package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.main.IMainBattleAuxiliaryMessage_UpdateContentFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AUO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AUO {
    public static final /* synthetic */ C0AUO LIZ = new C0AUO();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    public static C21247817yj LIZ() {
        return LIZJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("auxiliary_score_infos", 92, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.AuxiliaryScoreInfo")), new AObjectS15S0000000_5(991));
        LIZIZ = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainBattleAuxiliaryMessage_UpdateContentFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleAuxiliaryMessage.UpdateContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(IMainBattleAuxiliaryMessage_UpdateContentFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
