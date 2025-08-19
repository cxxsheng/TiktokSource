package X;

import android.graphics.drawable.Animatable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;

/* renamed from: X.0QE3, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0QE3 extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ IImageModel LIZ;
    public final /* synthetic */ VolumeAnimUtils LIZIZ;

    public C0QE3(VolumeAnimUtils volumeAnimUtils, IImageModel iImageModel) {
        this.LIZIZ = volumeAnimUtils;
        this.LIZ = iImageModel;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
        super.onFinalImageSet(str, obj, animatable);
        if (animatable instanceof AnimatedDrawable2) {
            ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0QE1
                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
                    super.onAnimationFrame(animatedDrawable2, i);
                    if (i == animatedDrawable2.getFrameCount() - 1) {
                        VolumeAnimUtils volumeAnimUtils = this.b.LIZIZ;
                        if (volumeAnimUtils.LIZLLL && !volumeAnimUtils.LJ) {
                            volumeAnimUtils.LIZ.setController(null);
                            this.b.LIZIZ.LIZ.setVisibility(4);
                        }
                        VolumeAnimUtils volumeAnimUtils2 = this.b.LIZIZ;
                        if (volumeAnimUtils2.LIZLLL && volumeAnimUtils2.LJ) {
                            animatable.stop();
                            ((AnimatedDrawable2) animatable).jumpToFrame(1);
                        }
                        C0QE3 c0qe3 = this.b;
                        if (!c0qe3.LIZ.equals(c0qe3.LIZIZ.LIZIZ)) {
                            VolumeAnimUtils volumeAnimUtils3 = this.b.LIZIZ;
                            volumeAnimUtils3.LIZ(volumeAnimUtils3.LIZIZ);
                        }
                    }
                }
            });
        }
    }
}
