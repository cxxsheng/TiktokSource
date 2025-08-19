package X;

import android.animation.Animator;
import com.ss.android.ugc.aweme.im.widget.BottomSheetNestedLayoutV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348451Gpc implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public String a = "other_type";
    public final /* synthetic */ BottomSheetNestedLayoutV2 b;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    public C2348451Gpc(BottomSheetNestedLayoutV2 bottomSheetNestedLayoutV2) {
        this.b = bottomSheetNestedLayoutV2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        BottomSheetNestedLayoutV2 bottomSheetNestedLayoutV2 = this.b;
        bottomSheetNestedLayoutV2.K = false;
        bottomSheetNestedLayoutV2.LJIIJJI();
        this.b.setMIsFocus(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        BottomSheetNestedLayoutV2 bottomSheetNestedLayoutV2 = this.b;
        bottomSheetNestedLayoutV2.K = false;
        bottomSheetNestedLayoutV2.setVisibility(8);
        this.b.LJIIJJI();
        InterfaceC2348481Gpf interfaceC2348481Gpf = this.b.v;
        if (interfaceC2348481Gpf != null) {
            interfaceC2348481Gpf.LIZ(this.a, false);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        InterfaceC2348481Gpf interfaceC2348481Gpf;
        Intrinsics.checkNotNullParameter(animation, "animation");
        BottomSheetNestedLayoutV2 bottomSheetNestedLayoutV2 = this.b;
        if ((bottomSheetNestedLayoutV2.L || (!bottomSheetNestedLayoutV2.K && bottomSheetNestedLayoutV2.getTranslationY() <= this.b.getMBSViewRealHeight())) && (interfaceC2348481Gpf = this.b.v) != null) {
            interfaceC2348481Gpf.LJ(this.a, false);
        }
        this.b.K = true;
    }
}
