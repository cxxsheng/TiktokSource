package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.view.ChatDiggLayout;

/* renamed from: X.0z4V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1886080z4V extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ ChatDiggLayout LIZ;

    public C1886080z4V(ChatDiggLayout chatDiggLayout) {
        this.LIZ = chatDiggLayout;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        if (animatable instanceof AnimatedDrawable2) {
            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
            final AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
            animatedDrawable2.setAnimationBackend(new AnimationBackendDelegate(animationBackend) { // from class: X.0z4S
                public final int LIZ = 1;

                @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
                public final int getLoopCount() {
                    return this.LIZ;
                }
            });
            animatedDrawable2.setAnimationListener(new C1886090z4W(this, animatedDrawable2));
            animatedDrawable2.start();
            return;
        }
        CrashlyticsWrapper.log(4, "DmHelper", "ChatDiggLayout->animation is not");
    }
}
