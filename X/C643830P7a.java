package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IAudioDiagnosisLevelEnumParam;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0P7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643830P7a {
    public static final /* synthetic */ C643830P7a LIZ = new C643830P7a();
    public static final InterfaceC643840P7b LIZIZ;
    public static final InterfaceC643840P7b LIZJ;
    public static final InterfaceC643840P7b LIZLLL;

    static {
        Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(InterfaceC643840P7b.class), IAudioDiagnosisLevelEnumParam.AudioDiagnosisLevelNormal);
        Object obj = null;
        if (!(objLIZJ instanceof InterfaceC643840P7b)) {
            objLIZJ = null;
        }
        LIZIZ = (InterfaceC643840P7b) objLIZJ;
        Object objLIZJ2 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(InterfaceC643840P7b.class), IAudioDiagnosisLevelEnumParam.AudioDiagnosisLevelLow);
        if (!(objLIZJ2 instanceof InterfaceC643840P7b)) {
            objLIZJ2 = null;
        }
        LIZJ = (InterfaceC643840P7b) objLIZJ2;
        Object objLIZJ3 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(InterfaceC643840P7b.class), IAudioDiagnosisLevelEnumParam.AudioDiagnosisLevelHigh);
        if (objLIZJ3 instanceof InterfaceC643840P7b) {
            obj = objLIZJ3;
        }
        LIZLLL = (InterfaceC643840P7b) obj;
    }
}
