package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IListUserLinkmicContentExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ANm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265910ANm {
    public static final /* synthetic */ C265910ANm LIZ = new C265910ANm();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    public static C21247817yj LIZ() {
        return LIZLLL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("pk_user_role", 3, C260330A2a.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("fan_ticket", 5, C260390A2g.LIZJ, null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IListUserLinkmicContentExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ListUserLinkmicContent");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IListUserLinkmicContentBridge.class}[0];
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
        LIZLLL = new C21247817yj(IListUserLinkmicContentExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
