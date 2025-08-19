package X;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08tF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2301408tF extends LandscapeFragmentBasePresenter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2301408tF(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final void LLLIILIL(boolean z) {
        Boolean value = LLJLLL().a.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        if (z) {
            getView().animate().alpha(0.0f).withEndAction(new Runnable() { // from class: X.08tG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewExtensionsKt.makeGone(this.a.getView());
                }
            }).setInterpolator(new AccelerateDecelerateInterpolator()).setDuration(300L).start();
        } else {
            getView().animate().cancel();
            getView().setAlpha(0.0f);
            ViewExtensionsKt.makeGone(getView());
        }
        if (!Intrinsics.areEqual(LLJLLL().B.getValue(), bool)) {
            LLJZIJLIL().H0.setValue(Boolean.FALSE);
        }
    }

    public final void LLLIL(boolean z) {
        Boolean value = LLJZ().q4.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) || Intrinsics.areEqual(LLJLLL().B.getValue(), bool)) {
            return;
        }
        if (z) {
            getView().animate().alpha(1.0f).withStartAction(new Runnable() { // from class: X.08tH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewExtensionsKt.LJIIIIZZ(this.a.getView());
                }
            }).setInterpolator(new AccelerateDecelerateInterpolator()).setDuration(300L).start();
        } else {
            getView().animate().cancel();
            getView().setAlpha(1.0f);
            ViewExtensionsKt.LJIIIIZZ(getView());
        }
        if (!Intrinsics.areEqual(LLJLLL().B.getValue(), bool)) {
            LLJZIJLIL().H0.setValue(bool);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        LLJLLL().B.observe(getQContext().lifecycleOwner(), new C2301308tE(new ALambdaS888S0100000_4(this, 429)));
        LLJZIJLIL().v1.observe(getQContext().lifecycleOwner(), new C2301308tE(new ALambdaS888S0100000_4(this, 430)));
        LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C2301308tE(new ALambdaS888S0100000_4(this, 431)));
        LLJZIJLIL().v.observe(getQContext().lifecycleOwner(), new C2301308tE(new ALambdaS888S0100000_4(this, 432)));
    }
}
