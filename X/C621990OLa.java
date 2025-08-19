package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621990OLa {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String url, HSImageView view, final AnimationListener animationListener, final Function1 onSuccess, final Function1 onFailure) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(url)).build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(new ImageRequest[]{imageRequestBuild});
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0OLb
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                String string;
                Function1<String, Unit> function1 = onFailure;
                if (th == null || (string = th.toString()) == null) {
                    string = "";
                }
                function1.invoke(string);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
                if (animatable instanceof AnimatedDrawable2) {
                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                    final AnimationListener animationListener2 = animationListener;
                    animatedDrawable2.setAnimationListener(new BaseAnimationListener(animatable, animationListener2) { // from class: X.0OLc
                        public final int a;
                        public int b = -1;
                        public final /* synthetic */ Animatable c;
                        public final /* synthetic */ AnimationListener d;

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                            AnimationListener animationListener3 = this.d;
                            if (animationListener3 != null) {
                                animationListener3.onAnimationStop(animatedDrawable22);
                            }
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                            this.b = -1;
                            AnimationListener animationListener3 = this.d;
                            if (animationListener3 != null) {
                                animationListener3.onAnimationStart(animatedDrawable22);
                            }
                        }

                        {
                            this.c = animatable;
                            this.d = animationListener2;
                            this.a = ((AnimatedDrawable2) animatable).getFrameCount();
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                            AnimationListener animationListener3 = this.d;
                            if (animationListener3 != null) {
                                animationListener3.onAnimationFrame(animatedDrawable22, i);
                            }
                            if (i < this.b || i >= this.a - 1) {
                                ((AnimatedDrawable2) this.c).stop();
                            }
                            this.b = i;
                        }
                    });
                    animatedDrawable2.setLoopCount(1);
                    C1874830ymM.LIZ(animatable);
                    onSuccess.invoke(animatable);
                    return;
                }
                onFailure.invoke("fail to parse into AnimatedDrawable2");
            }
        });
        view.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }
}
