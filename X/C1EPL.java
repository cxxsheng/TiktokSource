package X;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.bytedance.android.live.uikit.refresh.I18nSwipeRefreshLayout;

/* renamed from: X.1EPL, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EPL extends Animation {
    public final /* synthetic */ I18nSwipeRefreshLayout a;

    public C1EPL(I18nSwipeRefreshLayout i18nSwipeRefreshLayout) {
        this.a = i18nSwipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        this.a.setAnimationProgress(1.0f - f);
    }
}
