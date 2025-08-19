package X;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.profile.panda.PandaProfilePagerInfo;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.10QA, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10QA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PandaProfilePagerInfo a;
    public final /* synthetic */ ConstraintLayout b;

    public C10QA(ConstraintLayout constraintLayout, PandaProfilePagerInfo pandaProfilePagerInfo) {
        this.a = pandaProfilePagerInfo;
        this.b = constraintLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10TV c10tvLJJIJ;
        View viewLJJJJZ;
        Object viewParent;
        int height;
        View view;
        if (this.a.isViewValid()) {
            ConstraintLayout constraintLayout = this.b;
            Lazy lazy = PandaViewUtils.LIZ;
            if (constraintLayout != null && constraintLayout.getVisibility() == 0 && this.b.getChildCount() > 0) {
                C10UV c10uv = (C10UV) this.a.i.getValue();
                Object viewParent2 = null;
                if (c10uv != null && c10uv.getViewParent() != null && (c10tvLJJIJ = this.a.LJJIJ(C19295410Ub.class)) != null && (viewLJJJJZ = c10tvLJJIJ.LJJJJZ()) != null) {
                    PandaProfilePagerInfo pandaProfilePagerInfo = this.a;
                    ConstraintLayout constraintLayout2 = this.b;
                    C10UV c10uv2 = (C10UV) pandaProfilePagerInfo.i.getValue();
                    if (c10uv2 != null) {
                        viewParent = c10uv2.getViewParent();
                    } else {
                        viewParent = null;
                    }
                    Intrinsics.checkNotNull(viewParent, "null cannot be cast to non-null type android.view.View");
                    int height2 = ((View) viewParent).getHeight() - viewLJJJJZ.getBottom();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(constraintLayout2, 0);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(pandaProfilePagerInfo.LJJIJIIJI()), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                    int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight(), height2);
                    if (constraintLayout2.getHeight() != iCoerceAtLeast) {
                        constraintLayout2.getLayoutParams().height = iCoerceAtLeast;
                        constraintLayout2.requestLayout();
                    }
                    int bottom = viewLJJJJZ.getBottom() + iCoerceAtLeast;
                    C10UV c10uv3 = (C10UV) pandaProfilePagerInfo.i.getValue();
                    if (c10uv3 != null) {
                        viewParent2 = c10uv3.getViewParent();
                    }
                    if ((viewParent2 instanceof View) && (view = (View) viewParent2) != null) {
                        height = view.getHeight();
                    } else {
                        height = 0;
                    }
                    pandaProfilePagerInfo.g = Math.max(0, bottom - height);
                    C10UV c10uv4 = (C10UV) pandaProfilePagerInfo.i.getValue();
                    if (c10uv4 != null) {
                        c10uv4.setMaxScrollHeight(pandaProfilePagerInfo.g);
                    }
                }
            }
        }
    }
}
