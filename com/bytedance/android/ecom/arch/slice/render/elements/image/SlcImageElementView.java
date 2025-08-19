package com.bytedance.android.ecom.arch.slice.render.elements.image;

import X.C0XNL;
import X.C1884750z2M;
import X.C1895560zJn;
import X.C1895570zJo;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ForwardingDrawable;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RootDrawable;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS562S0200000_37;

/* loaded from: classes32.dex */
public final class SlcImageElementView extends SimpleDraweeView {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public Object e;
    public ISlcImageLoaderHook f;

    public SlcImageElementView() {
        throw null;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public SlcImageElementView(Context context) {
        super(context, (AttributeSet) null);
    }

    public final void setSlcScaleType(String str) {
        GenericDraweeHierarchy hierarchy = getHierarchy();
        C1884750z2M.LIZ.getClass();
        hierarchy.setActualImageScaleType(C1884750z2M.LIZIZ(str));
    }

    public final void LJIILIIL(String str) {
        this.a++;
        DraweeController controller = getController();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        pipelineDraweeControllerBuilder.setUri(str);
        pipelineDraweeControllerBuilder.setOldController(controller);
        final int i = this.a;
        pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>(i) { // from class: X.0Dc1
            public final int LIZ;

            {
                this.LIZ = i;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                ImageInfo imageInfo = (ImageInfo) obj;
                super.onFinalImageSet(str2, imageInfo, animatable);
                if (this.LIZIZ.a == this.LIZ && imageInfo != null) {
                    this.LIZIZ.LJIIL(imageInfo.getWidth(), imageInfo.getHeight());
                }
            }
        });
        Object obj = this.e;
        if (obj != null) {
            pipelineDraweeControllerBuilder.setCallerContext(obj);
        }
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
        ISlcImageLoaderHook iSlcImageLoaderHook = this.f;
        if (iSlcImageLoaderHook != null) {
            iSlcImageLoaderHook.LIZJ(abstractDraweeControllerBuild);
        }
        setController(abstractDraweeControllerBuild);
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.ele.ima.SlcImageElementView", "com_bytedance_android_ecom_arch_slice_render_elements_image_SlcImageElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSlcAspectRatio(Float f) {
        float fFloatValue;
        Drawable drawable;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        this.d = fFloatValue;
        if (fFloatValue != 0.0f) {
            setAspectRatio(0.0f);
            return;
        }
        Drawable drawable2 = getDrawable();
        if (!(drawable2 instanceof RootDrawable)) {
            drawable2 = null;
        }
        ForwardingDrawable forwardingDrawable = (ForwardingDrawable) drawable2;
        if (forwardingDrawable == null || (drawable = forwardingDrawable.getDrawable()) == null || drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return;
        }
        LJIIL(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        C1895560zJn c1895560zJn;
        if (C1895570zJo.LJIILJJIL) {
            Drawable background = getBackground();
            if (!(background instanceof C1895570zJo)) {
                background = null;
            }
            C1895570zJo c1895570zJo = (C1895570zJo) background;
            if (c1895570zJo != null && (c1895560zJn = c1895570zJo.LJI) != null && c1895560zJn.LJ) {
                c1895560zJn.LIZJ(this);
                Path pathLIZIZ = c1895560zJn.LIZIZ();
                int iSave = canvas.save();
                canvas.clipPath(pathLIZIZ);
                try {
                    super.onDraw(canvas);
                    return;
                } finally {
                    canvas.restoreToCount(iSave);
                }
            }
            super.onDraw(canvas);
            return;
        }
        SlcViewExtensionsKt.LIZIZ(this, canvas, new ALambdaS562S0200000_37(this, canvas, 11));
    }

    public final void LJIIL(int i, int i2) {
        if (i == 0 || i2 == 0 || this.d != 0.0f) {
            return;
        }
        if (this.b || this.c) {
            setAspectRatio(i / i2);
            requestLayout();
        }
    }
}
