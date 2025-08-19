package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonBallLoadingView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonHeadBarView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonMaskView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonShopSkeletonLoadingView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.ShowBarType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC361840E0l {
    public final BaseLinkedScrollView LIZ;
    public final OrderCommonHeadBarView LIZIZ;
    public final View LIZJ;
    public final OrderCommonShopSkeletonLoadingView LIZLLL;
    public final OrderCommonBallLoadingView LJ;
    public final OrderCommonMaskView LJFF;
    public int LJI;

    public ShowBarType LIZ() {
        return ShowBarType.ONLY_BACK;
    }

    public final void LIZLLL() {
        this.LJI = 2;
        this.LJFF.setVisibility(8);
        this.LJ.E1();
        this.LIZIZ.E1(false, null, null, false, false, null);
        this.LIZJ.setVisibility(8);
        this.LIZLLL.setVisibility(8);
        C362080E1j c362080E1j = this.LIZ.a;
        c362080E1j.c = false;
        c362080E1j.b.setVisibility(8);
        c362080E1j.a.setVisibility(0);
    }

    public final void LIZIZ(C0E12 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJI = 1;
        this.LJFF.setVisibility(8);
        this.LJ.E1();
        this.LIZLLL.setVisibility(8);
        this.LIZIZ.E1(config.LIZIZ, LIZ(), config.LIZJ, false, false, null);
        if (!config.LIZIZ) {
            this.LIZJ.setVisibility(8);
        } else {
            this.LIZJ.setVisibility(0);
        }
        if (config.LIZ) {
            C362080E1j c362080E1j = this.LIZ.a;
            c362080E1j.c = true;
            c362080E1j.b.setVisibility(0);
            c362080E1j.a.setVisibility(8);
            return;
        }
        C362080E1j c362080E1j2 = this.LIZ.a;
        c362080E1j2.c = false;
        c362080E1j2.b.setVisibility(8);
        c362080E1j2.a.setVisibility(0);
    }

    public final void LIZJ(C361860E0n config, SlcRenderContext slcRenderContext) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJI = 0;
        if (config.LIZ) {
            this.LJFF.setVisibility(0);
        } else {
            this.LJFF.setVisibility(8);
        }
        if (config.LIZIZ) {
            this.LJ.D1();
        } else {
            this.LJ.E1();
        }
        this.LIZIZ.E1(config.LIZJ, config.LIZLLL, config.LJ, config.LJI, config.LJFF, slcRenderContext);
        if (!config.LIZJ && !config.LJI) {
            this.LIZJ.setVisibility(8);
        } else {
            this.LIZJ.setVisibility(0);
        }
        if (config.LJII) {
            this.LJI = 3;
            this.LIZLLL.setVisibility(0);
        } else {
            this.LIZLLL.setVisibility(8);
        }
    }

    public AbstractC361840E0l(BaseLinkedScrollView linkedScrollView, OrderCommonHeadBarView headBarView, View headMakeUpView, OrderCommonShopSkeletonLoadingView shopSkeletonLoadingView, OrderCommonBallLoadingView ballLoadingView, OrderCommonMaskView maskView) {
        Intrinsics.checkNotNullParameter(linkedScrollView, "linkedScrollView");
        Intrinsics.checkNotNullParameter(headBarView, "headBarView");
        Intrinsics.checkNotNullParameter(headMakeUpView, "headMakeUpView");
        Intrinsics.checkNotNullParameter(shopSkeletonLoadingView, "shopSkeletonLoadingView");
        Intrinsics.checkNotNullParameter(ballLoadingView, "ballLoadingView");
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        this.LIZ = linkedScrollView;
        this.LIZIZ = headBarView;
        this.LIZJ = headMakeUpView;
        this.LIZLLL = shopSkeletonLoadingView;
        this.LJ = ballLoadingView;
        this.LJFF = maskView;
        this.LJI = 2;
    }
}
