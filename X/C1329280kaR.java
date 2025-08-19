package X;

import Y.AUListenerS212S0100000_28;
import android.animation.ValueAnimator;
import android.graphics.drawable.Animatable;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;

/* renamed from: X.0kaR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1329280kaR implements ControllerListener<ImageInfo> {
    public final boolean LIZ = false;
    public final SimpleDraweeView LIZIZ;

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageFailed(String str, Throwable th) {
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onRelease(String str) {
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
    }

    public C1329280kaR(SimpleDraweeView simpleDraweeView) {
        this.LIZIZ = simpleDraweeView;
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        if (animatable == null) {
            return;
        }
        AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
        int loopCount = animatedDrawable2.getLoopCount();
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, (int) animatedDrawable2.getLoopDurationMs());
        valueAnimator.setDuration(animatedDrawable2.getLoopDurationMs());
        if (loopCount == 0) {
            loopCount = -1;
        }
        valueAnimator.setRepeatCount(loopCount);
        valueAnimator.setRepeatMode(1);
        valueAnimator.setInterpolator(null);
        valueAnimator.addUpdateListener(new AUListenerS212S0100000_28(animatedDrawable2, 31));
        valueAnimator.setRepeatCount(-1);
        valueAnimator.start();
        if (this.LIZ && imageInfo != null) {
            this.LIZIZ.getLayoutParams().width = UIUtils.getScreenWidth(this.LIZIZ.getContext());
            this.LIZIZ.getLayoutParams().height = -2;
            this.LIZIZ.setAspectRatio(imageInfo.getWidth() / imageInfo.getHeight());
        }
    }
}
