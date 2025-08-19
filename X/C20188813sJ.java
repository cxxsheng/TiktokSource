package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.ug.guide.GuideView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13sJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20188813sJ {
    public final ViewGroup LIZ;
    public final InterfaceC1965107g6 LIZIZ;
    public final String LIZJ;
    public View LIZLLL;
    public DmtTextView LJ;
    public AnimationImageView LJFF;
    public GuideView LJI;

    public final void LIZ() {
        final View view = this.LIZLLL;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: X.13sK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    view.setVisibility(8);
                    AnimationImageView animationImageView = this.LJFF;
                    if (animationImageView != null) {
                        animationImageView.cancelAnimation();
                    }
                    C20188813sJ c20188813sJ = this;
                    c20188813sJ.LJFF = null;
                    GuideView guideView = c20188813sJ.LJI;
                    if (guideView != null) {
                        guideView.LIZ();
                    }
                    this.LJI = null;
                }
            }).start();
        }
    }

    public C20188813sJ(ViewGroup viewContainer, InterfaceC1965107g6 viewPager, String str) {
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.LIZ = viewContainer;
        this.LIZIZ = viewPager;
        this.LIZJ = str;
    }
}
