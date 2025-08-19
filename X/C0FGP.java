package X;

import com.bytedance.kmp.shopping.host.monitor.IECExceptionMonitor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0FGP, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FGP implements IECExceptionMonitor {
    public static final C0FGP LIZ = new C0FGP();

    @Override // com.bytedance.kmp.shopping.host.monitor.IECExceptionMonitor
    public final void LJIIIIZZ(String errorMsg, String str, String str2) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        IECExceptionMonitor iECExceptionMonitor = (IECExceptionMonitor) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IECExceptionMonitor.class));
        if (iECExceptionMonitor != null) {
            iECExceptionMonitor.LJIIIIZZ(errorMsg, str, str2);
        }
    }
}
