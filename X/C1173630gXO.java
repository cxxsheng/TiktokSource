package X;

import android.animation.Animator;
import com.ss.android.ugc.aweme.search.voice.view.VosStateLottieView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gXO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173630gXO implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public boolean a;
    public final /* synthetic */ VosStateLottieView b;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    public C1173630gXO(VosStateLottieView vosStateLottieView) {
        this.b = vosStateLottieView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        String currentAsset = this.b.getCurrentAsset();
        if (currentAsset != null) {
            VosStateLottieView vosStateLottieView = this.b;
            if (this.a) {
                vosStateLottieView.LJIIIIZZ(vosStateLottieView.getPauseLottie());
                return;
            }
            Iterator<InterfaceC1173660gXR> it = vosStateLottieView.getAssetListeners().iterator();
            while (it.hasNext()) {
                it.next().LIZ(currentAsset);
            }
        }
    }
}
