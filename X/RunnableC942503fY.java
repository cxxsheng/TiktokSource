package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.LayerMaskNestedScrollView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.03fY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class RunnableC942503fY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1230580i1F a;

    public RunnableC942503fY(C1230580i1F c1230580i1F) {
        this.a = c1230580i1F;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int top;
        int height;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        ViewGroup viewGroup = this.a.v;
        if (viewGroup != null) {
            top = viewGroup.getTop();
        } else {
            top = 0;
        }
        LayerMaskNestedScrollView layerMaskNestedScrollView = this.a.f3096t;
        if (layerMaskNestedScrollView != null) {
            height = layerMaskNestedScrollView.getHeight();
        } else {
            height = 0;
        }
        View view = this.a.y;
        Integer numValueOf = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            int i = height - top;
            View view2 = this.a.y;
            if (view2 != null) {
                numValueOf = Integer.valueOf(view2.getMeasuredHeight());
            }
            int iMax = Math.max((i - C0G0D.LJI(numValueOf)) / 2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams2.topMargin = iMax;
            layoutParams2.bottomMargin = iMax;
        }
        View view3 = this.a.y;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.a.y;
        if (view4 != null) {
            view4.requestLayout();
        }
    }
}
