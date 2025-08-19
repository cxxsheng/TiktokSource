package X;

import android.graphics.drawable.Animatable;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21391418gn extends C21391618gp {
    public final InterfaceC21372118dg LIZIZ;
    public final AdImageParams LIZJ;
    public boolean LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21391418gn(InterfaceC21372118dg interfaceC21372118dg, AdImageParams params) {
        super(interfaceC21372118dg);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = interfaceC21372118dg;
        this.LIZJ = params;
    }

    @Override // X.C21391618gp, com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final /* bridge */ /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
        onFinalImageSet(str, (ImageInfo) obj, animatable);
    }

    @Override // X.C21391618gp
    public final void onFinalImageSet(String str, ImageInfo imageInfo, final Animatable animatable) {
        super.onFinalImageSet(str, imageInfo, animatable);
        if (animatable == null) {
            return;
        }
        AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
        final AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
        final int i = this.LIZJ.LJI;
        animatedDrawable2.setAnimationBackend(new AnimationBackendDelegate<AnimationBackend>(animationBackend, i) { // from class: X.0zFR
            public final int LIZ;

            @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
            public final int getLoopCount() {
                return this.LIZ;
            }

            {
                this.LIZ = i;
            }
        });
        if (this.LIZJ.LJIIIIZZ == 1) {
            animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
            animatedDrawable2.setDrawListener(new InterfaceC1891030zCU() { // from class: X.18gk
                @Override // X.InterfaceC1891030zCU
                public final void LIZ(boolean z, long j, long j2, long j3) {
                    C21391418gn this$0 = this.LIZ;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    if (!this$0.LIZLLL && z && j3 == -1) {
                        this$0.LIZLLL = true;
                        InterfaceC21372118dg interfaceC21372118dg = this$0.LIZIZ;
                        if (interfaceC21372118dg != null) {
                            interfaceC21372118dg.LIZ();
                        }
                    }
                }
            });
        }
        animatedDrawable2.setAnimationListener(new AnimationListener() { // from class: X.18gj
            public int a = -1;

            @Override // com.facebook.fresco.animation.drawable.AnimationListener
            public final void onAnimationRepeat(AnimatedDrawable2 drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
            }

            @Override // com.facebook.fresco.animation.drawable.AnimationListener
            public final void onAnimationReset(AnimatedDrawable2 drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
            }

            @Override // com.facebook.fresco.animation.drawable.AnimationListener
            public final void onAnimationStart(AnimatedDrawable2 drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                C21391418gn c21391418gn = this.b;
                c21391418gn.LIZLLL = false;
                this.a = -1;
                InterfaceC21372118dg interfaceC21372118dg = c21391418gn.LIZIZ;
                if (interfaceC21372118dg != null) {
                    interfaceC21372118dg.LIZLLL();
                }
            }

            @Override // com.facebook.fresco.animation.drawable.AnimationListener
            public final void onAnimationStop(AnimatedDrawable2 drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                C21391418gn c21391418gn = this.b;
                if (c21391418gn.LIZLLL) {
                    return;
                }
                c21391418gn.LIZLLL = true;
                InterfaceC21372118dg interfaceC21372118dg = c21391418gn.LIZIZ;
                if (interfaceC21372118dg != null) {
                    interfaceC21372118dg.LIZ();
                }
            }

            @Override // com.facebook.fresco.animation.drawable.AnimationListener
            public final void onAnimationFrame(AnimatedDrawable2 drawable, int i2) {
                InterfaceC21372118dg interfaceC21372118dg;
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                if (i2 == 0 && this.a != -1 && (interfaceC21372118dg = this.b.LIZIZ) != null) {
                    interfaceC21372118dg.LIZIZ();
                }
                this.a = i2;
            }
        });
        if (this.LIZJ.LJII) {
            animatedDrawable2.start();
        }
        InterfaceC21372118dg interfaceC21372118dg = this.LIZIZ;
        if (interfaceC21372118dg != null) {
            interfaceC21372118dg.LIZJ(new InterfaceC21355618b1() { // from class: X.18gq
                @Override // X.InterfaceC21355618b1
                public final void start() {
                    ((AnimatedDrawable2) animatable).start();
                }

                @Override // X.InterfaceC21355618b1
                public final void stop() {
                    ((AnimatedDrawable2) animatable).stop();
                }

                @Override // X.InterfaceC21355618b1
                public final boolean isRunning() {
                    return ((AnimatedDrawable2) animatable).isRunning();
                }
            });
        }
    }
}
