package X;

import android.animation.ObjectAnimator;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540220q4f extends AbstractC1540150q4Y {
    @Override // X.AbstractC1540160q4Z
    public final int LJFF() {
        return R.drawable.__res_0x7f08315c;
    }

    @Override // X.AbstractC1540150q4Y
    public final int LJIIJJI() {
        if (LJII()) {
            return 8388693;
        }
        return 81;
    }

    @Override // X.AbstractC1540160q4Z
    public final ObjectAnimator LIZJ() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ.getPopupContainerView(), "translationX", UIUtils.LIZIZ(UIUtils.LIZJ(this.LIZ.getAct()).LIZ, this.LIZ.getAct()), 0.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(fragment.popupCo…gment.act).toFloat(), 0f)");
        return objectAnimatorOfFloat;
    }

    @Override // X.AbstractC1540160q4Z
    public final ObjectAnimator LIZLLL() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ.getPopupContainerView(), "translationX", 0.0f, UIUtils.LIZIZ(UIUtils.LIZJ(this.LIZ.getAct()).LIZ, this.LIZ.getAct()));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(fragment.popupCo… fragment.act).toFloat())");
        return objectAnimatorOfFloat;
    }

    @Override // X.AbstractC1540160q4Z
    public final float[] LJ() {
        if (this.LIZ.isConfigInitialized()) {
            return new float[]{this.LIZ.getConfig().getRadius(), this.LIZ.getConfig().getRadius(), this.LIZ.getConfig().getRadius(), this.LIZ.getConfig().getRadius(), 0.0f, 0.0f, 0.0f, 0.0f};
        }
        return new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1540220q4f(AbsPopupFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }
}
