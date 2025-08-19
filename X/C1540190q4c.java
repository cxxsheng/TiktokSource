package X;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540190q4c extends AbstractC1540150q4Y {
    @Override // X.AbstractC1540160q4Z
    public final int LJFF() {
        return R.drawable.__res_0x7f08315e;
    }

    @Override // X.AbstractC1540150q4Y
    public final int LJIIJJI() {
        return 17;
    }

    @Override // X.AbstractC1540160q4Z
    public final ObjectAnimator LIZJ() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ.getPopupContainerView(), "alpha", 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(fragment.popupCo…nerView, \"alpha\", 0f, 1f)");
        return objectAnimatorOfFloat;
    }

    @Override // X.AbstractC1540160q4Z
    public final ObjectAnimator LIZLLL() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ.getPopupContainerView(), "alpha", 1.0f, 0.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(fragment.popupCo…nerView, \"alpha\", 1f, 0f)");
        return objectAnimatorOfFloat;
    }

    @Override // X.AbstractC1540160q4Z
    public final float[] LJ() {
        if (this.LIZ.isConfigInitialized()) {
            return new float[]{this.LIZ.getConfig().getRadius(), this.LIZ.getConfig().getRadius(), this.LIZ.getConfig().getRadius(), this.LIZ.getConfig().getRadius(), this.LIZ.getConfig().getRadius(), this.LIZ.getConfig().getRadius(), this.LIZ.getConfig().getRadius(), this.LIZ.getConfig().getRadius()};
        }
        return new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1540190q4c(AbsPopupFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC1540160q4Z
    public final void LJIIIZ(int i, boolean z, Integer num) {
        FrameLayout.LayoutParams layoutParams;
        int i2;
        if (!this.LIZ.isContainerViewInitialized()) {
            super.LJIIIZ(i, z, num);
            return;
        }
        Dialog dialog = this.LIZ.getDialog();
        View viewFindViewById = null;
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(android.R.id.content);
        }
        if ((viewFindViewById instanceof FrameLayout) && viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.getPopupContainerView(), R.id.csr).getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                if (z) {
                    i2 = 81;
                } else {
                    i2 = 17;
                }
                layoutParams.gravity = i2;
            }
            if (z) {
                i += viewFindViewById.getBottom() - this.LIZ.getPopupContainerView().getBottom();
            }
            super.LJIIIZ(i, z, num);
        }
    }
}
