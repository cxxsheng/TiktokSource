package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21099017aj {
    public static InterfaceC21097617aV LIZ(int i, String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC21099117ak.class);
        if (objLJFF != null) {
            return ((InterfaceC21099117ak) objLJFF).LIZ(i, repoName);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.keva.api.IKevaService");
    }
}
