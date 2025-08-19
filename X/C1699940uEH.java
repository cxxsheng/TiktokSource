package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.mix.recommend_mix2btn.MixListDialogHolder;
import com.ss.android.ugc.aweme.mix.view.CompilationRefreshView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uEH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699940uEH extends CompilationRefreshView implements InterfaceC564930Lyy {
    public final /* synthetic */ MixListDialogHolder c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1699940uEH(MixListDialogHolder mixListDialogHolder, FragmentActivity context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = mixListDialogHolder;
    }

    @Override // X.InterfaceC2287841Ea3
    public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (C617230O2s.LIZ[newState.ordinal()] == 1) {
            View view = getView();
            if ((view instanceof DmtStatusView) && (dmtStatusView = (DmtStatusView) view) != null) {
                dmtStatusView.showLoading();
            }
            C556810Lls c556810Lls = this.c.LIZ().a;
            if (c556810Lls != null) {
                c556810Lls.sl1(null);
            }
        }
    }
}
