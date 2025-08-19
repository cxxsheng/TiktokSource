package com.bytedance.android.ec.core.kmp.monitor;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.kmp.shopping.host.monitor.IECExceptionMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ECKmpExceptionMonitor implements IECExceptionMonitor {
    public static volatile ECKmpExceptionMonitor LIZ;

    public static ECKmpExceptionMonitor LJJLIIJ() {
        if (LIZ == null) {
            synchronized (ECKmpExceptionMonitor.class) {
                if (LIZ == null) {
                    LIZ = new ECKmpExceptionMonitor();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.shopping.host.monitor.IECExceptionMonitor
    public final void LJIIIIZZ(String errorMsg, String str, String str2) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ECExceptionMonitor.ensureNotReachHere(errorMsg);
    }
}
