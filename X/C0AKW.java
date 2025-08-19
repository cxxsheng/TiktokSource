package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorLayoutInfoExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AKW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AKW {
    public static final /* synthetic */ C0AKW LIZ = new C0AKW();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    public static C21247817yj LIZ() {
        return LIZJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("big_anchor_id", 3, C0A2Z.LIZJ, null);
        LIZIZ = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorLayoutInfoExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnchorLayoutInfo");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IAnchorLayoutInfoBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(IAnchorLayoutInfoExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
