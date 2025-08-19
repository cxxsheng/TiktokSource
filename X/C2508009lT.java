package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleEffectInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09lT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2508009lT {
    public static final /* synthetic */ C2508009lT LIZ = new C2508009lT();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    public static C21247817yj LIZ() {
        return LIZJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("anchor_effect_map", 1, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.AnchorEffect")), new AObjectS15S0000000_5(638));
        LIZIZ = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleEffectInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleEffectInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(IBattleEffectInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
