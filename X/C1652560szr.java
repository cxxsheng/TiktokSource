package X;

import android.graphics.drawable.Animatable;
import com.bytedance.android.live.core.utils.fresco.FrescoHackExtKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;

/* renamed from: X.0szr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1652560szr extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ LiveSendGiftAnimationView LIZ;

    public C1652560szr(LiveSendGiftAnimationView liveSendGiftAnimationView) {
        this.LIZ = liveSendGiftAnimationView;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        if (animatable instanceof AnimatedDrawable2) {
            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
            this.LIZ.q = animatedDrawable2;
            FrescoHackExtKt.LIZIZ(animatedDrawable2);
            animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.18hn
                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                    this.a.LIZ.setGiftImageVisible(false);
                }

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                    this.a.LIZ.setGiftImageVisible(true);
                }
            });
            this.LIZ.LJII();
        }
    }
}
