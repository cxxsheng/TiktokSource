package X;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06EX, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06EX implements ViewProxy {
    public final View LIZ;

    @Override // com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy
    public final ViewPropertyAnimator LIZ() {
        return this.LIZ.animate();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy
    public final int getVisibility() {
        return this.LIZ.getVisibility();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy
    public final int getWidth() {
        return this.LIZ.getWidth();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy
    public final void setAlpha(float f) {
        this.LIZ.setAlpha(f);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy
    public final void setTranslationY(float f) {
        this.LIZ.setTranslationY(f);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy
    public final void setVisibility(int i) {
        this.LIZ.setVisibility(i);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy
    public final void setX(float f) {
        this.LIZ.setX(f);
    }

    public C06EX(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy
    public final void LIZIZ(int i, int i2, int i3, int i4) {
        UIUtils.updateLayoutMargin(this.LIZ, i, i2, i3, i4);
    }
}
