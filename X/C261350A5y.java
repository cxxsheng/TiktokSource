package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfoExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261350A5y {
    public static final /* synthetic */ C261350A5y LIZ = new C261350A5y();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    public static C21247817yj LIZ() {
        return LIZJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, C260330A2a.LIZJ, null);
        LIZIZ = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMultiLiveCoreInfoExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiLiveCoreInfo");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IMultiLiveCoreInfoBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(IMultiLiveCoreInfoExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
