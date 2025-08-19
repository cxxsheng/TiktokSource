package X;

import android.view.View;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastLoadingView;
import com.bytedance.ott.sourceui.api.bean.ICastLoadingView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2389001IXf implements ICastLoadingView {
    public ILiveCastLoadingView a;

    @Override // com.bytedance.ott.sourceui.api.bean.ICastLoadingView
    public final View getView() {
        return this.a.getView();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.ICastLoadingView
    public final boolean isAnimating() {
        return this.a.isAnimating();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.ICastLoadingView
    public final void startAnimation() {
        this.a.startAnimation();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.ICastLoadingView
    public final void stopAnimation() {
        this.a.stopAnimation();
    }

    public C2389001IXf(ILiveCastLoadingView loadingView) {
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        this.a = loadingView;
    }
}
