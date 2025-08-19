package X;

import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OEpisodePanelPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08tj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class RunnableC2304408tj implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ OEpisodePanelPresenter a;

    public RunnableC2304408tj(OEpisodePanelPresenter oEpisodePanelPresenter) {
        this.a = oEpisodePanelPresenter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout = this.a.u;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            frameLayout = null;
        }
        int width = frameLayout.getWidth();
        FrameLayout frameLayout3 = this.a.u;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            frameLayout2 = frameLayout3;
        }
        ViewPropertyAnimator viewPropertyAnimatorTranslationX = frameLayout2.animate().translationX(width);
        final OEpisodePanelPresenter oEpisodePanelPresenter = this.a;
        viewPropertyAnimatorTranslationX.withEndAction(new Runnable() { // from class: X.08tk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout frameLayout4 = oEpisodePanelPresenter.u;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    frameLayout4 = null;
                }
                ViewExtensionsKt.makeGone(frameLayout4);
            }
        });
        this.a.LLJZIJLIL().z.postValue(Boolean.FALSE);
    }
}
