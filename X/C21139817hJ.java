package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.platform.aio.router.param.model.AioInitialModelSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17hJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21139817hJ {
    public static final /* synthetic */ C21139817hJ LIZ = new C21139817hJ();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("rpcs", 0, new C1607300ror(c260390A2g, new C21247617yh("__serializable_object__.com.bytedance.platform.aio.router.param.model.AioInitialRpcInfo")), new AObjectS46S0000000_43(171));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("constants", 1, new C1607300ror(c260390A2g, new C21247617yh("__serializable_object__.com.bytedance.platform.aio.router.param.model.AioPropertyInfo")), new AObjectS46S0000000_43(172));
        LIZJ = c21247917yk2;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AioInitialModelSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.platform.aio.router.param.model.AioInitialModel");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(AioInitialModelSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
