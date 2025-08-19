package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17MR, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17MR {
    public static final void LIZ(String uriString) {
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC21124717es.class);
        if (objLJFF != null) {
            ((InterfaceC21124717es) objLJFF).LLIIIILZ(uriString).getSuccess();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.schema.api.IRouterService");
    }
}
