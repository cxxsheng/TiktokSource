package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883850z0u extends C1883800z0p {
    public InterfaceC1883870z0w LIZ;
    public InterfaceC1883880z0x LIZIZ;
    public Function1<? super InterfaceC389260F7x, Unit> LIZJ;
    public ControllerListener<? super ImageInfo> LIZLLL;
    public boolean LJ;

    @Override // X.C1883800z0p, com.facebook.drawee.controller.BaseControllerListener
    public final void onControllerStart(ImageRequest imageRequest, long j) {
    }

    @Override // X.C1883800z0p, com.facebook.drawee.controller.BaseControllerListener
    public final void onFailure(String str, ImageRequest imageRequest, Throwable th) {
    }

    @Override // X.C1883800z0p, com.facebook.drawee.controller.BaseControllerListener
    public final void onRelease(String str, ImageRequest imageRequest) {
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onRelease(String str) {
        super.onRelease(str);
        ControllerListener<? super ImageInfo> controllerListener = this.LIZLLL;
        if (controllerListener != null) {
            controllerListener.onRelease(str);
        }
        this.LIZLLL = null;
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageFailed(String str, Throwable th) {
        super.onIntermediateImageFailed(str, th);
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        super.onFailure(str, th);
        ControllerListener<? super ImageInfo> controllerListener = this.LIZLLL;
        if (controllerListener != null) {
            controllerListener.onFailure(str, th);
        }
        InterfaceC1883870z0w interfaceC1883870z0w = this.LIZ;
        if (interfaceC1883870z0w != null) {
            if (th == null) {
                th = new Exception("unknown Error");
            }
            interfaceC1883870z0w.LIZ(th);
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
        super.onSubmit(str, obj);
        ControllerListener<? super ImageInfo> controllerListener = this.LIZLLL;
        if (controllerListener != null) {
            controllerListener.onSubmit(str, obj);
        }
        InterfaceC1883870z0w interfaceC1883870z0w = this.LIZ;
        if (interfaceC1883870z0w != null) {
            interfaceC1883870z0w.onLoadStart();
        }
    }

    public C1883850z0u(InterfaceC1883870z0w interfaceC1883870z0w, InterfaceC1883880z0x interfaceC1883880z0x, Function1<? super InterfaceC389260F7x, Unit> function1, ControllerListener<? super ImageInfo> controllerListener) {
        this.LIZ = interfaceC1883870z0w;
        this.LIZIZ = interfaceC1883880z0x;
        this.LIZJ = function1;
        this.LIZLLL = controllerListener;
    }

    @Override // X.C1883800z0p, com.facebook.drawee.controller.BaseControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable, ImageRequest imageRequest, Map<Object, Object> map) {
        ImageInfo imageInfo;
        final AnimatedDrawable2 animatedDrawable2;
        int width;
        BaseControllerListener baseControllerListener;
        if (obj instanceof ImageInfo) {
            imageInfo = (ImageInfo) obj;
        } else {
            imageInfo = null;
        }
        ControllerListener<? super ImageInfo> controllerListener = this.LIZLLL;
        if ((controllerListener instanceof BaseControllerListener) && (baseControllerListener = (BaseControllerListener) controllerListener) != null) {
            baseControllerListener.onFinalImageSet(str, imageInfo, animatable, imageRequest, map);
        }
        InterfaceC1883870z0w interfaceC1883870z0w = this.LIZ;
        if (interfaceC1883870z0w != null) {
            int height = 0;
            if (imageInfo != null) {
                width = imageInfo.getWidth();
                height = imageInfo.getHeight();
            } else {
                width = 0;
            }
            interfaceC1883870z0w.LIZIZ(new C0F2Z(width, height));
        }
        if (animatable != null && (animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
            animatedDrawable2.setAnimationListener(new AnimationListener() { // from class: X.0z0v
                @Override // com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable22) {
                }

                @Override // com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationReset(AnimatedDrawable2 animatedDrawable22) {
                }

                @Override // com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                    InterfaceC1883880z0x interfaceC1883880z0x = this.a.LIZIZ;
                    if (interfaceC1883880z0x != null) {
                        interfaceC1883880z0x.LIZJ();
                    }
                }

                @Override // com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                    InterfaceC1883880z0x interfaceC1883880z0x = this.a.LIZIZ;
                    if (interfaceC1883880z0x != null) {
                        interfaceC1883880z0x.LIZIZ();
                    }
                }

                @Override // com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                    C1883850z0u c1883850z0u = this.a;
                    if (!c1883850z0u.LJ) {
                        InterfaceC1883880z0x interfaceC1883880z0x = c1883850z0u.LIZIZ;
                        if (interfaceC1883880z0x != null) {
                            interfaceC1883880z0x.LIZ();
                        }
                        this.a.LJ = true;
                    }
                }
            });
            Function1<? super InterfaceC389260F7x, Unit> function1 = this.LIZJ;
            if (function1 != null) {
                function1.invoke(new InterfaceC389260F7x(animatedDrawable2) { // from class: X.0z0y
                    public final AnimatedDrawable2 LIZ;

                    @Override // X.InterfaceC389260F7x
                    public final void LIZ() {
                        this.LIZ.setLoopCount(0);
                    }

                    {
                        Intrinsics.checkNotNullParameter(animatedDrawable2, "animatedDrawable2");
                        this.LIZ = animatedDrawable2;
                    }
                });
            }
        }
    }
}
