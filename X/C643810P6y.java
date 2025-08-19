package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IMixStreamTypeEnumParam;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0P6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643810P6y {
    public static final /* synthetic */ C643810P6y LIZ = new C643810P6y();
    public static final C0P7C LIZIZ;
    public static final C0P7C LIZJ;
    public static final C0P7C LIZLLL;

    static {
        Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7C.class), IMixStreamTypeEnumParam.SERVER_MIX);
        Object obj = null;
        if (!(objLIZJ instanceof C0P7C)) {
            objLIZJ = null;
        }
        LIZIZ = (C0P7C) objLIZJ;
        Object objLIZJ2 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7C.class), IMixStreamTypeEnumParam.CLIENT_MIX);
        if (!(objLIZJ2 instanceof C0P7C)) {
            objLIZJ2 = null;
        }
        LIZJ = (C0P7C) objLIZJ2;
        Object objLIZJ3 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7C.class), IMixStreamTypeEnumParam.RTC_CLIENT_MIX);
        if (objLIZJ3 instanceof C0P7C) {
            obj = objLIZJ3;
        }
        LIZLLL = (C0P7C) obj;
    }
}
