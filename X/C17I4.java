package X;

import com.bytedance.android.live.profit.scoreboard.ScoreboardExternalServiceFacade;
import com.bytedance.android.live.profit.scoreboard.ScoreboardScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17I4, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17I4 implements C07VH, C17W3 {
    public final RevenueInstanceScope a;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C17W3
    public final void LJIILL() {
        if (LiveFlavorUtils.isDouyinOrHuoshan) {
            ScoreboardScope.__ScopeImpl __scopeimpl = new ScoreboardScope.__ScopeImpl(this.a);
            __scopeimpl.__buildScope();
            C21234017wV.LIZ(__scopeimpl);
        }
    }

    public C17I4(RevenueInstanceScope instScope, ScoreboardExternalServiceFacade facade) {
        Intrinsics.checkNotNullParameter(instScope, "instScope");
        Intrinsics.checkNotNullParameter(facade, "facade");
        this.a = instScope;
    }
}
