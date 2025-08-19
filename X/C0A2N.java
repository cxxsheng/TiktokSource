package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig_LayoutConfig_CanvasFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A2N, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A2N {
    public static final /* synthetic */ C0A2N LIZ = new C0A2N();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("width", 1, c260330A2a, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("height", 2, c260330A2a, null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractCommonWindowConfig_LayoutConfig_CanvasFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetLayoutConfigResponse.Canvas");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(InteractCommonWindowConfig_LayoutConfig_CanvasFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
