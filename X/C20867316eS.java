package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16eS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20867316eS {
    public static final long LIZ(long j) {
        return System.currentTimeMillis() - j;
    }

    public static final void LIZIZ(String tag, Throwable th) {
        StackTraceElement[] stackTrace;
        Intrinsics.checkNotNullParameter(tag, "tag");
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867516eU.class);
        if (objLJFF != null) {
            InterfaceC20867516eU interfaceC20867516eU = (InterfaceC20867516eU) objLJFF;
            if (th != null) {
                stackTrace = th.getStackTrace();
            } else {
                stackTrace = null;
            }
            interfaceC20867516eU.LLF(tag, stackTrace);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.alog.api.IALogTraceService");
    }
}
