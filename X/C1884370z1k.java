package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.aweme.groupon.guesslike.view.base.RichTextTagView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.components.DeferredReleaser;
import com.facebook.drawee.drawable.ForwardingDrawable;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z1k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884370z1k extends DynamicDrawableSpan implements DeferredReleaser.Releasable {
    public final String a;
    public final Drawable b;
    public final DeferredReleaser c;
    public final ForwardingDrawable d;
    public CloseableReference<CloseableImage> e;
    public DataSource<CloseableReference<CloseableImage>> f;
    public boolean g;
    public Drawable h;
    public RichTextTagView i;
    public final Point j;
    public final Rect k;
    public boolean l;

    @Override // android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        return this.d;
    }

    @Override // com.facebook.drawee.components.DeferredReleaser.Releasable
    public final void release() {
        this.g = false;
        this.l = false;
        this.i = null;
        DataSource<CloseableReference<CloseableImage>> dataSource = this.f;
        if (dataSource != null) {
            dataSource.close();
            this.f = null;
        }
        Drawable drawable = this.h;
        if (drawable != null) {
            LIZJ(drawable);
        }
        this.h = null;
        CloseableReference<CloseableImage> closeableReference = this.e;
        if (closeableReference != null) {
            CloseableReference.closeSafely(closeableReference);
            this.e = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(Drawable drawable) {
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
        if (drawable instanceof InterfaceC1331420kdt) {
            ((InterfaceC1331420kdt) drawable).dropCaches();
        }
    }

    public final Drawable LIZ(CloseableReference<CloseableImage> closeableReference) {
        CloseableAnimatedImage closeableAnimatedImage;
        C1889790zAU imageResult;
        int frameForPreview;
        CloseableReference<Bitmap> previewBitmap;
        BitmapDrawable bitmapDrawable;
        CloseableImage closeableImage = closeableReference.get();
        Resources resources = null;
        if (closeableImage instanceof CloseableStaticBitmap) {
            CloseableStaticBitmap closeableStaticBitmap = (CloseableStaticBitmap) closeableImage;
            Bitmap underlyingBitmap = closeableStaticBitmap.getUnderlyingBitmap();
            if (underlyingBitmap == null) {
                bitmapDrawable = new BitmapDrawable();
            } else {
                Bitmap bitmapCopy = underlyingBitmap.copy(underlyingBitmap.getConfig(), true);
                RichTextTagView richTextTagView = this.i;
                if (richTextTagView != null) {
                    Context context = richTextTagView.getContext();
                    if (context != null) {
                        resources = context.getResources();
                    }
                    bitmapDrawable = new BitmapDrawable(resources, bitmapCopy);
                } else {
                    bitmapDrawable = new BitmapDrawable((Resources) null, bitmapCopy);
                }
            }
            if (closeableStaticBitmap.getRotationAngle() != 0 && closeableStaticBitmap.getRotationAngle() != -1) {
                return new C1892290zEW(bitmapDrawable, closeableStaticBitmap.getRotationAngle(), 0);
            }
            return bitmapDrawable;
        }
        if ((closeableImage instanceof CloseableAnimatedImage) && ((((frameForPreview = (imageResult = (closeableAnimatedImage = (CloseableAnimatedImage) closeableImage).getImageResult()).getFrameForPreview()) >= 0 && (previewBitmap = imageResult.getDecodedFrame(frameForPreview)) != null) || (previewBitmap = imageResult.getPreviewBitmap()) != null) && previewBitmap.get() != null)) {
            Bitmap bitmap = previewBitmap.get();
            RichTextTagView richTextTagView2 = this.i;
            if (richTextTagView2 != null) {
                DrawableFactory animatedDrawableFactory = Fresco.getImagePipelineFactory().getAnimatedDrawableFactory(richTextTagView2.getContext());
                if (animatedDrawableFactory == null) {
                    return null;
                }
                return animatedDrawableFactory.createDrawable(closeableAnimatedImage);
            }
            if (bitmap == null) {
                return new BitmapDrawable();
            }
            return new BitmapDrawable((Resources) null, bitmap.copy(bitmap.getConfig(), true));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unrecognized image class: ");
        sb.append(closeableImage);
        throw new UnsupportedOperationException(StringBuilderCache.release(sb));
    }

    public C1884370z1k(int i, Drawable drawable, String str) {
        super(i);
        this.a = str;
        this.b = drawable;
        this.c = DeferredReleaser.getInstance();
        this.d = new ForwardingDrawable(drawable);
        this.j = new Point();
        this.k = new Rect();
    }

    public final void LIZIZ(String str, DataSource<CloseableReference<CloseableImage>> dataSource, Throwable th, boolean z) {
        int iHashCode;
        if (FLog.isLoggable(5)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" load failure");
            FLog.w((Class<?>) C1884370z1k.class, StringBuilderCache.release(sb), th);
        }
        String str2 = this.a;
        if (str2 != null) {
            iHashCode = str2.hashCode();
        } else {
            iHashCode = 0;
        }
        if (Intrinsics.areEqual(String.valueOf(iHashCode), str) && Intrinsics.areEqual(dataSource, this.f) && this.g) {
            if (z) {
                this.f = null;
                Drawable drawable = this.h;
                if (drawable != null) {
                    this.d.setDrawable(drawable);
                    return;
                }
                return;
            }
            return;
        }
        if (dataSource != null) {
            dataSource.close();
        }
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        Rect bounds = this.d.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        if (fontMetricsInt != null) {
            int i3 = (-bounds.bottom) - this.k.top;
            fontMetricsInt.ascent = i3;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i3;
            fontMetricsInt.bottom = 0;
        }
        int i4 = bounds.right;
        Rect rect = this.k;
        return i4 + rect.left + rect.right;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        try {
            super.draw(canvas, text, i, i2, f + this.k.left, i3, i4, i5, paint);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.v.ba.dra42", "dra", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }
}
