package X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;

/* renamed from: X.18lR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21420218lR extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ boolean LIZ;

    public C21420218lR(boolean z) {
        this.LIZ = z;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
        AnimatedDrawable2 animatedDrawable2;
        if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
            final boolean z = this.LIZ;
            final int frameCount = animatedDrawable2.getFrameCount();
            animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.18lQ
                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                    if (i == frameCount - 1 && !z) {
                        if (C21420318lS.LIZIZ == null) {
                            C21420318lS.LIZIZ = ((Drawable) animatable).getCurrent();
                        }
                        C21420318lS.LIZ = System.currentTimeMillis();
                        ((AnimatedDrawable2) animatable).stop();
                    }
                }
            });
        }
    }
}
