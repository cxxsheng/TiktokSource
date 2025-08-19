package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IMultiAnchorExtraExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorExtraBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09pO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2532309pO {
    public static final /* synthetic */ C2532309pO LIZ = new C2532309pO();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    public static C21247817yj LIZ() {
        return LIZLLL;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("match_type", 2, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("role_linkmic_map", 3, new C1607300ror(c0a2z, C260390A2g.LIZJ), null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMultiAnchorExtraExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiAnchorExtra");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IMultiAnchorExtraBridge.class}[0];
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
        LIZLLL = new C21247817yj(IMultiAnchorExtraExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
