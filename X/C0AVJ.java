package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorEffectFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AVJ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AVJ {
    public static final /* synthetic */ C0AVJ LIZ = new C0AVJ();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    public static C21247817yj LIZ() {
        return LIZLLL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("effect_list", 1, new C1607280rop(new C21247617yh("webcast.data.AnchorEffect.EffectInfo")), new AObjectS15S0000000_5(646));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("effect_map", 2, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.AnchorEffect.EffectInfoList")), new AObjectS15S0000000_5(665));
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorEffectFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnchorEffect");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(IAnchorEffectFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
