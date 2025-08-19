package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.container.api.model.GrouponColumn;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiamondPresenter;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bgB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986880bgB extends AbstractC988070bi6 implements InterfaceC985860beX {
    public final C985670beE q;
    public final int r;
    public NearbyC2DiamondPresenter s;

    @Override // X.AbstractC988250biO
    public final void LJJIL() {
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0bhf, X.0buN] */
    @Override // X.InterfaceC985860beX
    public final View LLLLZ() {
        ?? r1;
        NearbyC2DiamondPresenter nearbyC2DiamondPresenter = this.s;
        if (nearbyC2DiamondPresenter == null || (r1 = nearbyC2DiamondPresenter.o) == 0) {
            return null;
        }
        return r1.getContainerView();
    }

    @Override // X.InterfaceC985860beX
    public final View d0() {
        NearbyC2DiamondPresenter nearbyC2DiamondPresenter = this.s;
        if (nearbyC2DiamondPresenter != null) {
            return nearbyC2DiamondPresenter.d0();
        }
        return null;
    }

    @Override // X.InterfaceC985860beX
    public final int getCardType() {
        NearbyC2DiamondPresenter nearbyC2DiamondPresenter = this.s;
        if (nearbyC2DiamondPresenter != null) {
            return nearbyC2DiamondPresenter.getCardType();
        }
        return -1;
    }

    @Override // X.InterfaceC985860beX
    public final String getLynxSchema() {
        NearbyC2DiamondPresenter nearbyC2DiamondPresenter = this.s;
        if (nearbyC2DiamondPresenter != null) {
            return nearbyC2DiamondPresenter.getLynxSchema();
        }
        return null;
    }

    @Override // X.AbstractC988070bi6, X.AbstractC988250biO, X.InterfaceC988140biD
    public final void onViewAttachedToWindow() {
        super.onViewAttachedToWindow();
        if (this.r == GrouponColumn.FULL.getValue()) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
                layoutParams2.setFullSpan(true);
                layoutParams2.setMarginStart(-ExtKt.LJ(this.q.LJFF));
                layoutParams2.setMarginEnd(-ExtKt.LJ(this.q.LJI));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, layoutParams);
            }
        }
    }

    @Override // X.AbstractC988070bi6
    public final void o2(C988080bi7 group) {
        Intrinsics.checkNotNullParameter(group, "group");
        NearbyC2DiamondPresenter nearbyC2DiamondPresenter = new NearbyC2DiamondPresenter(this);
        group.LIZLLL(nearbyC2DiamondPresenter);
        this.s = nearbyC2DiamondPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C986880bgB(AbsCard mDisplayListener, View itemView, C985910bec vhContext, C985670beE sizeConfig, int i) {
        super(itemView, vhContext, mDisplayListener);
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        this.q = sizeConfig;
        this.r = i;
    }
}
