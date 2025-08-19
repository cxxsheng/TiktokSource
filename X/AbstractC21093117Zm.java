package X;

import android.view.View;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;

/* renamed from: X.17Zm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21093117Zm extends AbstractC1546330qEW implements InterfaceC1641950sik {
    public C21133517gI b;

    public abstract View getHybridView();

    @Override // X.AbstractC1546330qEW
    public void LIZ() {
        C21133517gI c21133517gI = this.b;
        if (c21133517gI != null) {
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC21093617Zr.class);
            if (objLJFF != null) {
                ((InterfaceC21093617Zr) objLJFF).LJIIIZ(c21133517gI);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.container.api.IAioLinkRpcService");
        }
    }
}
