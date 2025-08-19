package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.mix.view.CompilationRefreshView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uEI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699950uEI extends CompilationRefreshView implements InterfaceC2287851Ea4 {
    public final Function0<Unit> c;

    @Override // X.InterfaceC2287851Ea4
    public final boolean LIZIZ(boolean z) {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1699950uEI(Context context, Function0<Unit> loadMore) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadMore, "loadMore");
        this.c = loadMore;
    }

    @Override // X.InterfaceC2287841Ea3
    public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (C617380O3h.LIZ[newState.ordinal()] == 1) {
            View view = getView();
            if ((view instanceof DmtStatusView) && (dmtStatusView = (DmtStatusView) view) != null) {
                dmtStatusView.showLoading();
            }
            this.c.invoke();
        }
    }
}
