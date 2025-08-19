package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig_IStageFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AW8, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AW8 {
    public static final /* synthetic */ C0AW8 LIZ = new C0AW8();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("target_score", 1, C0A2Z.LIZJ, null);
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("end_animation_url", 2, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("end_atmosphere_url", 3, c260390A2g, null);
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBreakthroughConfig_IStageFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BreakthroughConfig.Stage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(IBreakthroughConfig_IStageFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
