package X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.text.style.ReplacementSpan;
import android.view.View;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.DraweeHolder;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883740z0j extends ReplacementSpan implements InterfaceC1877730yr2 {
    public int a;
    public WeakReference<View> b = new WeakReference<>(null);
    public Drawable c;
    public final DraweeHolder<GenericDraweeHierarchy> d;
    public final String e;
    public final int f;
    public final int g;
    public final float h;
    public final String i;
    public final PipelineDraweeControllerBuilder j;
    public final Object k;

    @Override // X.InterfaceC1877730yr2
    public final Drawable getDrawable() {
        return this.c;
    }

    @Override // X.InterfaceC1877730yr2
    public final void LIZJ() {
        this.d.onDetach();
    }

    @Override // X.InterfaceC1877730yr2
    public final void LIZIZ() {
        if (!this.d.isAttached()) {
            this.d.onAttach();
        }
    }

    public final int LIZLLL() {
        int i = this.f;
        if (i >= 0) {
            return i;
        }
        int i2 = this.g;
        if (i2 > 0) {
            float f = this.h;
            if (f > 0) {
                return (int) (i2 * f);
            }
        }
        return this.a;
    }

    @Override // X.InterfaceC1877730yr2
    public final void LIZ(View view) {
        this.b = new WeakReference<>(view);
        if (this.c == null) {
            ImageRequest imageRequestFromUri = ImageRequest.fromUri(this.i);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = this.j;
            pipelineDraweeControllerBuilder.reset();
            pipelineDraweeControllerBuilder.setOldController(this.d.getController());
            pipelineDraweeControllerBuilder.setAutoPlayAnimations(true);
            pipelineDraweeControllerBuilder.setCallerContext(this.k);
            pipelineDraweeControllerBuilder.setImageRequest(imageRequestFromUri);
            pipelineDraweeControllerBuilder.setControllerListener(new ControllerListener<ImageInfo>() { // from class: X.0z0i
                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageFailed(String str, Throwable th) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onRelease(String str) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String str, Object obj) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    int width;
                    ImageInfo imageInfo2 = imageInfo;
                    C1883740z0j c1883740z0j = this.LIZ;
                    if (c1883740z0j.f < 0 && c1883740z0j.a == 0) {
                        if (imageInfo2 != null && imageInfo2.getHeight() != 0) {
                            width = (int) ((imageInfo2.getWidth() / imageInfo2.getHeight()) * this.LIZ.g);
                        } else {
                            width = 0;
                        }
                        c1883740z0j.a = width;
                        C1883740z0j c1883740z0j2 = this.LIZ;
                        Drawable drawable = c1883740z0j2.c;
                        if (drawable != null) {
                            drawable.setBounds(0, 0, c1883740z0j2.LIZLLL(), this.LIZ.g);
                        }
                        View view2 = this.LIZ.b.get();
                        if (view2 != null) {
                            view2.requestLayout();
                            return;
                        }
                        return;
                    }
                    View view3 = c1883740z0j.b.get();
                    if (view3 == null) {
                        return;
                    }
                    view3.invalidate();
                }
            });
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
            this.j.reset();
            this.d.setController(abstractDraweeControllerBuild);
            Drawable topLevelDrawable = this.d.getTopLevelDrawable();
            if (topLevelDrawable != null) {
                this.c = topLevelDrawable;
                topLevelDrawable.setBounds(0, 0, LIZLLL(), this.g);
            }
        }
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setCallback(view);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            if (fontMetricsInt.ascent == 0 && fontMetricsInt.descent == 0 && fontMetricsInt.top == 0 && fontMetricsInt.bottom == 0) {
                paint.getFontMetricsInt(fontMetricsInt);
            }
            int i3 = fontMetricsInt.descent;
            int i4 = fontMetricsInt.ascent;
            int i5 = this.g;
            int i6 = (((i3 - i4) - i5) / 2) + i4;
            int i7 = i5 + i6;
            if (i6 < i4) {
                fontMetricsInt.ascent = i6;
            }
            if (i6 < fontMetricsInt.top) {
                fontMetricsInt.top = i6;
            }
            if (i7 > i3) {
                fontMetricsInt.descent = i7;
            }
            if (i7 > fontMetricsInt.bottom) {
                fontMetricsInt.bottom = i7;
            }
        }
        return LIZLLL();
    }

    public C1883740z0j(Resources resources, String str, int i, int i2, float f, String str2, PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder, Object obj) {
        this.e = str;
        this.f = i;
        this.g = i2;
        this.h = f;
        this.i = str2;
        this.j = pipelineDraweeControllerBuilder;
        this.k = obj;
        DraweeHolder<GenericDraweeHierarchy> draweeHolder = new DraweeHolder<>(GenericDraweeHierarchyBuilder.newInstance(resources).build());
        ((GenericDraweeHierarchy) draweeHolder.getHierarchy()).setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
        this.d = draweeHolder;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable;
        float f2;
        if (!Intrinsics.areEqual(this.e, "hidden") && (drawable = this.c) != null) {
            canvas.save();
            if (i5 - i3 == this.g) {
                f2 = i3;
            } else {
                f2 = i4 + (((paint.getFontMetricsInt().ascent + paint.getFontMetricsInt().descent) - this.g) / 2.0f);
            }
            canvas.translate(f, Math.round(f2));
            drawable.draw(canvas);
            canvas.restore();
        }
    }
}
