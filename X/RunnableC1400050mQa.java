package X;

import android.view.View;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.shortvideo.payment.view.SlideProgressView;
import com.ss.android.ugc.aweme.shortvideo.payment.view.SliderDragSeekBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0mQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class RunnableC1400050mQa implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ SlideProgressView c;
    public final /* synthetic */ SliderDragSeekBar d;

    public RunnableC1400050mQa(int i, int i2, SlideProgressView slideProgressView, SliderDragSeekBar sliderDragSeekBar) {
        this.a = i;
        this.b = i2;
        this.c = slideProgressView;
        this.d = sliderDragSeekBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SlideProgressView slideProgressView = this.c;
        float left = this.c.getLeft() + this.c.getPaddingLeft() + (((slideProgressView.getMeasuredWidth() - slideProgressView.getPaddingLeft()) - slideProgressView.getPaddingRight()) * (this.a / (this.b * 1.0f)));
        View slideRightView = this.d.getSlideRightView();
        if (slideRightView != null) {
            LayoutParamExtensionsKt.setLayoutMarginLeft(slideRightView, (int) left);
        }
    }
}
