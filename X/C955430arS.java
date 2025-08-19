package X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.ui.component.ProfileSkinCustomComponent;
import com.bytedance.android.live.profile.ui.util.DressType;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import io.reactivex.ObservableEmitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0arS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955430arS extends BaseControllerListener<Object> {
    public int LIZ = -1;
    public final /* synthetic */ ObservableEmitter<Object> LIZIZ;
    public final /* synthetic */ ProfileSkinCustomComponent LIZJ;
    public final /* synthetic */ InterfaceC954850aqW LIZLLL;
    public final /* synthetic */ HSImageView LJ;

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        this.LIZIZ.onComplete();
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
        if (animatable instanceof AnimatedDrawable2) {
            if (C955110aqw.LIZ.getValue().LJIIL()) {
                AnimatedDrawable2 animatable2 = (AnimatedDrawable2) animatable;
                Intrinsics.checkNotNullParameter(animatable2, "animatable");
                animatable2.setPrivateFrameSchedulerFactory(C1877620yqr.LIZ);
            }
            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
            final int frameCount = animatedDrawable2.getFrameCount();
            final ProfileSkinCustomComponent profileSkinCustomComponent = this.LIZJ;
            final InterfaceC954850aqW interfaceC954850aqW = this.LIZLLL;
            final HSImageView hSImageView = this.LJ;
            animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0arT
                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationFrame(AnimatedDrawable2 drawable2, int i) {
                    GenericDraweeHierarchy hierarchy;
                    Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("current frame: ");
                    sb.append(i);
                    sb.append(", frameCount: ");
                    sb.append(frameCount);
                    ALogger.i("ProfileSkinCustomComponent", StringBuilderCache.release(sb));
                    if (i < this.LIZ || i >= frameCount - 1) {
                        ((AnimatedDrawable2) animatable).jumpToFrame(frameCount - 1);
                        ((AnimatedDrawable2) animatable).stop();
                        ((AnimatedDrawable2) animatable).setAnimationListener(null);
                        ProfileSkinCustomComponent profileSkinCustomComponent2 = profileSkinCustomComponent;
                        IImageModel iImageModelNl = interfaceC954850aqW.nl(DressType.BorderLoopWebp);
                        profileSkinCustomComponent2.getClass();
                        AbstractDraweeController abstractDraweeControllerLJIIIZ = ProfileSkinCustomComponent.LJIIIZ(iImageModelNl);
                        if (abstractDraweeControllerLJIIIZ != null) {
                            HSImageView hSImageView2 = hSImageView;
                            Object obj2 = animatable;
                            ALogger.i("ProfileSkinCustomComponent", "second webp start");
                            if (C955110aqw.LIZ.getValue().LJIILIIL() && (hierarchy = hSImageView2.getHierarchy()) != null) {
                                hierarchy.setPlaceholderImage((Drawable) obj2, ScalingUtils.ScaleType.FIT_CENTER);
                            }
                            GenericDraweeHierarchy hierarchy2 = hSImageView2.getHierarchy();
                            if (hierarchy2 != null) {
                                hierarchy2.setFadeDuration(0);
                            }
                            hSImageView2.setController(abstractDraweeControllerLJIIIZ);
                        }
                    }
                    this.LIZ = i;
                }
            });
        }
        if (animatable != null) {
            animatable.start();
        }
        this.LIZIZ.onComplete();
        ALogger.i("ProfileSkinCustomComponent", "first webp start");
    }

    public C955430arS(ObservableEmitter<Object> observableEmitter, ProfileSkinCustomComponent profileSkinCustomComponent, InterfaceC954850aqW interfaceC954850aqW, HSImageView hSImageView) {
        this.LIZIZ = observableEmitter;
        this.LIZJ = profileSkinCustomComponent;
        this.LIZLLL = interfaceC954850aqW;
        this.LJ = hSImageView;
    }
}
