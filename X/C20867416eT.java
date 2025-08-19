package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16eT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20867416eT {
    public static final void LIZ(String tag, StackTraceElement[] stackTraceElementArr) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867516eU.class);
        if (objLJFF != null) {
            ((InterfaceC20867516eU) objLJFF).LLF(tag, stackTraceElementArr);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.alog.api.IALogTraceService");
    }
}
