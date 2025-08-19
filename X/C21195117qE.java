package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.profit.dress.config.IChorusEvaluateEffectConfigFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17qE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21195117qE {
    public static final /* synthetic */ C21195117qE LIZ = new C21195117qE();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        C21247917yk c21247917yk = new C21247917yk("perfect_icon", 1, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(204));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("good_icon", 2, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(207));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("nice_icon", 3, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(211));
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IChorusEvaluateEffectConfigFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.dress.ChorusEvaluateEffectConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(IChorusEvaluateEffectConfigFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
