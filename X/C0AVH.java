package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleStarActivityGradeMedalFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AVH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AVH {
    public static final /* synthetic */ C0AVH LIZ = new C0AVH();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    public static C21247817yj LIZ() {
        return LIZLLL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("grade_medal", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(765));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("level_image", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(783));
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleStarActivityGradeMedalFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleStarActivityGradeMedal");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(IBattleStarActivityGradeMedalFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
