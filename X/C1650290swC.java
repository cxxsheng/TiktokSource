package X;

import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0swC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650290swC implements C07VH, InterfaceC20868916ei {
    public final InterfaceC1650850sx6 a;
    public final C21041017Fl b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20868916ei
    public final RevenueDataScope d4() {
        LivePlayScope livePlayScopeS80 = this.a.S80();
        if (livePlayScopeS80 != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1650830sx4 interfaceC1650830sx4 = (InterfaceC1650830sx4) ScopeManager.LJFF(livePlayScopeS80, InterfaceC1650830sx4.class);
            if (interfaceC1650830sx4 != null) {
                return interfaceC1650830sx4.d4();
            }
            return null;
        }
        return this.b.b;
    }

    public C1650290swC(InterfaceC1650850sx6 livePlayScopeFinder, C21041017Fl linkDataScopeProviderServiceAnchor) {
        Intrinsics.checkNotNullParameter(livePlayScopeFinder, "livePlayScopeFinder");
        Intrinsics.checkNotNullParameter(linkDataScopeProviderServiceAnchor, "linkDataScopeProviderServiceAnchor");
        this.a = livePlayScopeFinder;
        this.b = linkDataScopeProviderServiceAnchor;
    }
}
