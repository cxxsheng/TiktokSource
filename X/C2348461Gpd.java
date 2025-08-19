package X;

import android.animation.Animator;
import com.ss.android.ugc.aweme.im.widget.BottomSheetNestedLayoutV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348461Gpd implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public String a = "other_type";
    public final /* synthetic */ BottomSheetNestedLayoutV2 b;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    public C2348461Gpd(BottomSheetNestedLayoutV2 bottomSheetNestedLayoutV2) {
        this.b = bottomSheetNestedLayoutV2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        BottomSheetNestedLayoutV2 bottomSheetNestedLayoutV2 = this.b;
        bottomSheetNestedLayoutV2.L = false;
        bottomSheetNestedLayoutV2.LJIIJJI();
        this.b.setMIsFocus(true);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        BottomSheetNestedLayoutV2 bottomSheetNestedLayoutV2 = this.b;
        bottomSheetNestedLayoutV2.L = false;
        bottomSheetNestedLayoutV2.LJIIJJI();
        this.b.setMIsFocus(true);
        InterfaceC2348481Gpf interfaceC2348481Gpf = this.b.v;
        if (interfaceC2348481Gpf != null) {
            interfaceC2348481Gpf.LIZ(this.a, true);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        InterfaceC2348481Gpf interfaceC2348481Gpf;
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (!this.b.LJIIJ() && (interfaceC2348481Gpf = this.b.v) != null) {
            interfaceC2348481Gpf.LJ(this.a, true);
        }
        this.b.setVisibility(0);
        this.b.L = true;
    }
}
