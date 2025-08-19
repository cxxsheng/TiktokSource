package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.animated.base.AnimatedImageFrame;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.ImageInfo;

/* renamed from: X.0QE6, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0QE6 extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ VolumeAnimUtils LIZIZ;

    public C0QE6(VolumeAnimUtils volumeAnimUtils, String str) {
        this.LIZIZ = volumeAnimUtils;
        this.LIZ = str;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        C1889790zAU imageResult;
        ImageInfo imageInfo = (ImageInfo) obj;
        super.onFinalImageSet(str, imageInfo, animatable);
        if ((imageInfo instanceof CloseableAnimatedImage) && (imageResult = ((CloseableAnimatedImage) imageInfo).getImageResult()) != null && imageResult.getImage().getFrameCount() > 0) {
            AnimatedImageFrame frame = imageResult.getImage().getFrame(0);
            VolumeAnimUtils volumeAnimUtils = this.LIZIZ;
            volumeAnimUtils.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(volumeAnimUtils.LIZ.getWidth(), this.LIZIZ.LIZ.getHeight(), Bitmap.Config.ARGB_8888);
            frame.renderFrame(this.LIZIZ.LIZ.getWidth(), this.LIZIZ.LIZ.getHeight(), this.LIZIZ.LJFF);
        }
        if (animatable instanceof AnimatedDrawable2) {
            ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0QE2
                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
                    super.onAnimationFrame(animatedDrawable2, i);
                    if (i == animatedDrawable2.getFrameCount() - 1) {
                        VolumeAnimUtils volumeAnimUtils2 = this.a.LIZIZ;
                        if (volumeAnimUtils2.LIZLLL) {
                            volumeAnimUtils2.LIZ.setController(null);
                            this.a.LIZIZ.LIZ.setVisibility(4);
                        }
                        C0QE6 c0qe6 = this.a;
                        if (!TextUtils.equals(c0qe6.LIZ, c0qe6.LIZIZ.LIZJ)) {
                            VolumeAnimUtils volumeAnimUtils3 = this.a.LIZIZ;
                            volumeAnimUtils3.LIZIZ(volumeAnimUtils3.LIZJ);
                        }
                    }
                }
            });
        }
    }
}
