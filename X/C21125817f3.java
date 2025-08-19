package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus_HybridStatusSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17f3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21125817f3 {
    public static final /* synthetic */ C21125817f3 LIZ = new C21125817f3();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("type", 0, C260330A2a.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("failed_info", 1, new C21247617yh("__serializable_object__.com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus.HybridStatus.FailedInfo"), new AObjectS46S0000000_43(361));
        LIZJ = c21247917yk2;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UIHandleStatus_HybridStatusSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus.HybridStatus");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(UIHandleStatus_HybridStatusSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
