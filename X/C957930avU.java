package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0avU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957930avU {
    public final FrameLayout LIZ;
    public final Context LIZIZ;
    public HSImageView LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public int LJFF;

    public C957930avU(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZIZ = context;
        this.LIZLLL = C0BZY.LIZJ().getLiveCommonConstants().LIZ();
        this.LJ = 1;
        this.LJFF = 0;
    }

    public final void LIZ(String str) {
        DraweeController controller;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        final HSImageView hSImageView = this.LIZJ;
        if (hSImageView == null) {
            hSImageView = new HSImageView(this.LIZIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
        hSImageView.setMaxHeight(C1621630sBy.LIZJ(170.0f));
        hSImageView.setMaxWidth(C1621630sBy.LIZJ(170.0f));
        hSImageView.setMinimumHeight(C1621630sBy.LIZJ(170.0f));
        hSImageView.setMinimumWidth(C1621630sBy.LIZJ(170.0f));
        this.LIZ.addView(hSImageView);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(str));
        HSImageView hSImageView2 = this.LIZJ;
        if (hSImageView2 != null) {
            controller = hSImageView2.getController();
        } else {
            controller = null;
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(controller);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0ava
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                super.onFinalImageSet(str2, obj, animatable);
                if (animatable instanceof AnimatedDrawable2) {
                    final AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                    final ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25(this.LIZ, hSImageView, 5);
                    Intrinsics.checkNotNullParameter(animatedDrawable2, "<this>");
                    animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0s3p
                        public int a = -1;

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 drawable) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            Function0<Unit> function0 = aLambdaS550S0200000_25;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            if (i < this.a) {
                                animatedDrawable2.stop();
                            }
                            this.a = i;
                        }
                    });
                }
            }
        });
        hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        this.LIZJ = hSImageView;
    }
}
