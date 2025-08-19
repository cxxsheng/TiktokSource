package X;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* renamed from: X.0ZcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907730ZcW {
    public static final /* synthetic */ int LJ = 0;
    public UrlModel LIZ;
    public FrameLayout LIZIZ;
    public C2206508dw LIZJ;
    public AnimatorSet LIZLLL;

    public final void LIZ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.LIZLLL;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.LIZLLL) != null) {
            animatorSet.cancel();
        }
    }
}
