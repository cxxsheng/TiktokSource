package X;

import android.animation.Animator;
import com.bytedance.android.livesdk.gift.biggift.view.BigGiftComboDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0suw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649510suw implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final BigGiftComboDialog.AnimType a;
    public final /* synthetic */ BigGiftComboDialog b;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        int i = C1649520sux.LIZ[this.a.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.b.dismiss(BigGiftComboDialog.DismissType.NORMAL);
                return;
            }
            return;
        }
        this.b.handleRepeatSendGift();
    }

    public C1649510suw(BigGiftComboDialog bigGiftComboDialog, BigGiftComboDialog.AnimType animType) {
        Intrinsics.checkNotNullParameter(animType, "animType");
        this.b = bigGiftComboDialog;
        this.a = animType;
    }
}
