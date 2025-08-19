package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.core.resources.LokiExtraKt_AudioGraphSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AKO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AKO {
    public static final /* synthetic */ C0AKO LIZ = new C0AKO();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    public static C21247817yj LIZ() {
        return LJFF;
    }

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("sources", 0, new C1607280rop(C260390A2g.LIZJ), null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("use_output", 1, C260360A2d.LIZJ, null);
        LIZJ = c21247917yk2;
        C260380A2f c260380A2f = C260380A2f.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("dB_value", 2, c260380A2f, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("gain", 3, c260380A2f, null);
        LJ = c21247917yk4;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LokiExtraKt_AudioGraphSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.core.resources.LokiExtraKt.AudioGraph");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        LJFF = new C21247817yj(LokiExtraKt_AudioGraphSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
