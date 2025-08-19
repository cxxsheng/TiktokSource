package Y;

import X.C0DFS;
import X.C332720CuJ;
import X.C334740CxZ;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.common.impl.sku.SkuPanelFragment;
import com.bytedance.android.ec.common.impl.sku.SkuPanelOptimizeFragment;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.presenter.ButtonOptimizePresenter;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.matchpurchase.repository.MatchPurchaseRepository;
import com.bytedance.android.shopping.anchorv3.matchpurchase.view.MatchPurchaseFragment;
import com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4VideoPlayerCompatVH;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.new_cart.container.CartDialogFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class ATListenerS617S0100000_7 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            case 10:
                return onTouch$10(this, view, motionEvent);
            case 11:
                return onTouch$11(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS617S0100000_7(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$4(ATListenerS617S0100000_7 aTListenerS617S0100000_7, View view, MotionEvent motionEvent) {
        ((AnchorV4VideoPlayerCompatVH) aTListenerS617S0100000_7.l0).f.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }

    public static final boolean onTouch$5(ATListenerS617S0100000_7 aTListenerS617S0100000_7, View view, MotionEvent motionEvent) {
        return ((C332720CuJ) aTListenerS617S0100000_7.l0).LJI.LIZ(motionEvent);
    }

    public static final boolean onTouch$6(ATListenerS617S0100000_7 aTListenerS617S0100000_7, View view, MotionEvent motionEvent) {
        ((GestureDetector) aTListenerS617S0100000_7.l0).onTouchEvent(motionEvent);
        return true;
    }

    public static final boolean onTouch$7(ATListenerS617S0100000_7 aTListenerS617S0100000_7, View view, MotionEvent motionEvent) {
        ((ProductFeedContentFragment) aTListenerS617S0100000_7.l0).xV().x = true;
        return true;
    }

    public static final boolean onTouch$9(ATListenerS617S0100000_7 aTListenerS617S0100000_7, View view, MotionEvent motionEvent) {
        ((C334740CxZ) aTListenerS617S0100000_7.l0).c.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }

    public static final boolean onTouch$0(ATListenerS617S0100000_7 aTListenerS617S0100000_7, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            SkuViewModel viewModel = ((SkuPanelFragment) aTListenerS617S0100000_7.l0).getViewModel();
            viewModel.getClass();
            viewModel.v1 = "slide";
        }
        view.performClick();
        return false;
    }

    public static final boolean onTouch$1(ATListenerS617S0100000_7 aTListenerS617S0100000_7, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            SkuViewModel viewModel = ((SkuPanelOptimizeFragment) aTListenerS617S0100000_7.l0).getViewModel();
            viewModel.getClass();
            viewModel.v1 = "slide";
        }
        view.performClick();
        return false;
    }

    public static final boolean onTouch$10(ATListenerS617S0100000_7 aTListenerS617S0100000_7, View view, MotionEvent motionEvent) {
        if (view.getVisibility() != 0) {
            return false;
        }
        if (!((CartDialogFragment) aTListenerS617S0100000_7.l0).gestureDetector.onTouchEvent(motionEvent)) {
            CartDialogFragment cartDialogFragment = (CartDialogFragment) aTListenerS617S0100000_7.l0;
            Intrinsics.checkNotNull(view);
            Intrinsics.checkNotNull(motionEvent);
            return cartDialogFragment.setBodyTouchEventListener(view, motionEvent);
        }
        return true;
    }

    public static final boolean onTouch$11(ATListenerS617S0100000_7 aTListenerS617S0100000_7, View view, MotionEvent motionEvent) {
        if (view.getVisibility() != 0) {
            return false;
        }
        if (!((CartDialogFragment) aTListenerS617S0100000_7.l0).gestureDetector.onTouchEvent(motionEvent)) {
            CartDialogFragment cartDialogFragment = (CartDialogFragment) aTListenerS617S0100000_7.l0;
            Intrinsics.checkNotNull(view);
            Intrinsics.checkNotNull(motionEvent);
            return cartDialogFragment.setHeaderEventListener(view, motionEvent);
        }
        return true;
    }

    public static final boolean onTouch$3(ATListenerS617S0100000_7 aTListenerS617S0100000_7, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            MatchPurchaseGroupViewModel viewModel = ((MatchPurchaseFragment) aTListenerS617S0100000_7.l0).getViewModel();
            viewModel.n.setValue(Boolean.TRUE);
            viewModel.c.getClass();
            MatchPurchaseRepository.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        view.performClick();
        return false;
    }

    public static final boolean onTouch$2(ATListenerS617S0100000_7 aTListenerS617S0100000_7, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (((ButtonOptimizePresenter) aTListenerS617S0100000_7.l0).getQuery().find(R.id.pr_).view().hasOnClickListeners()) {
            if (motionEvent != null) {
                numValueOf = Integer.valueOf(motionEvent.getAction());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 2)) {
                ((ButtonOptimizePresenter) aTListenerS617S0100000_7.l0).getQuery().find(R.id.yhq).view().setVisibility(0);
            } else {
                ((ButtonOptimizePresenter) aTListenerS617S0100000_7.l0).getQuery().find(R.id.yhq).view().setVisibility(8);
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$8(ATListenerS617S0100000_7 aTListenerS617S0100000_7, View view, MotionEvent motionEvent) {
        ((ProductFeedContentFragment) aTListenerS617S0100000_7.l0).xV().x = true;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                ((ProductFeedContentFragment) aTListenerS617S0100000_7.l0).xV().x = false;
            }
        } else {
            ((ProductFeedContentFragment) aTListenerS617S0100000_7.l0).xV().s.setValue(new C0DFS(Boolean.FALSE, 2));
        }
        ECLogService.INSTANCE.tag("lgz_log_debug").d("recyclerView touch");
        return false;
    }
}
