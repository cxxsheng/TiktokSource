package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.04GH, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04GH extends ReplacementSpan {
    public final Context a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final int g;
    public final View h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f1164m;
    public boolean n;
    public Paint o;
    public Paint p;
    public WeakReference<Drawable> q;
    public float r;

    public final Drawable LIZ() throws Resources.NotFoundException {
        Drawable drawable = this.a.getResources().getDrawable(this.d);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        return drawable;
    }

    public final void LIZIZ() {
        if (!TextUtils.isEmpty(this.b) && this.p == null) {
            this.p = new TextPaint();
            try {
                if (TextUtils.isEmpty(this.c)) {
                    Paint paint = this.p;
                    Intrinsics.checkNotNull(paint);
                    paint.setColor(this.g);
                } else {
                    Paint paint2 = this.p;
                    Intrinsics.checkNotNull(paint2);
                    paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.c));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.w.url1", "intepai", "java/lang/Exception", ProfileManager.VERSION);
                Paint paint3 = this.p;
                Intrinsics.checkNotNull(paint3);
                paint3.setColor(this.g);
            }
            Paint paint4 = this.p;
            Intrinsics.checkNotNull(paint4);
            paint4.setTextSize(this.f1164m);
            Paint paint5 = this.p;
            Intrinsics.checkNotNull(paint5);
            paint5.setAntiAlias(true);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        return (int) this.i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C04GH(Context context, String str, String str2, int i, String str3, String str4) {
        this(context, str, str2, i, null, str3, str4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [T, android.graphics.drawable.Drawable] */
    public C04GH(Context context, String str, String str2, int i, String str3, String str4, String str5, View view) throws Resources.NotFoundException {
        Drawable drawableLIZ;
        float intrinsicWidth;
        Intrinsics.checkNotNullParameter(context, "context");
        this.r = 4.0f;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.a = applicationContext;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15");
        float fApplyDimension = TypedValue.applyDimension(2, 1.0f, applicationContext.getResources().getDisplayMetrics());
        this.l = fApplyDimension;
        this.f1164m = 10 * fApplyDimension;
        this.j = 17 * fApplyDimension;
        this.k = 2 * fApplyDimension;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str4;
        this.f = str5;
        if (TextUtils.isEmpty(str)) {
            intrinsicWidth = 0.0f;
        } else {
            LIZIZ();
            Rect rect = new Rect();
            Paint paint = this.p;
            Intrinsics.checkNotNull(paint);
            Intrinsics.checkNotNull(str);
            paint.getTextBounds(str, 0, str.length(), rect);
            float fWidth = rect.width() + (4 * fApplyDimension * 3);
            WeakReference<Drawable> weakReference = this.q;
            if (weakReference == null || (drawableLIZ = weakReference.get()) == null) {
                drawableLIZ = LIZ();
                this.q = new WeakReference<>(drawableLIZ);
            }
            intrinsicWidth = drawableLIZ.getIntrinsicWidth() + fWidth;
        }
        this.i = intrinsicWidth;
        this.h = view;
        if (str3 != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = applicationContext.getResources().getDrawable(i);
            this.q = new WeakReference<>(objectRef.element);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str3);
            lightenImageRequestBuilderLoad.with(applicationContext);
            lightenImageRequestBuilderLoad.resize((int) UIUtils.dip2Px(applicationContext, 9.0f), (int) UIUtils.dip2Px(applicationContext, 9.0f));
            lightenImageRequestBuilderLoad.callerId("comment_link_icon");
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.04GI
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                /* JADX WARN: Type inference failed for: r0v4, types: [T, android.graphics.drawable.Drawable] */
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    Ref.ObjectRef<Drawable> objectRef2 = objectRef;
                    C04GH c04gh = this;
                    Intrinsics.checkNotNull(bitmap);
                    c04gh.getClass();
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    int iDip2Px = (int) UIUtils.dip2Px(c04gh.a, 9.0f);
                    if (iDip2Px != bitmap.getHeight()) {
                        bitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iDip2Px, iDip2Px, false);
                        Intrinsics.checkNotNullExpressionValue(bitmap, "createScaledBitmap(...)");
                    }
                    objectRef2.element = C2293861Ejl.LIZ(bitmap);
                    if (objectRef.element != null) {
                        this.q = new WeakReference<>(objectRef.element);
                        View view2 = this.h;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        this.n = true;
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) throws Resources.NotFoundException {
        Drawable drawableLIZ;
        BitmapDrawable bitmapDrawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = "java/lang/Exception";
        if (!TextUtils.isEmpty(this.f) && this.o == null) {
            Paint paint2 = new Paint();
            this.o = paint2;
            try {
                Intrinsics.checkNotNull(paint2);
                paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.f));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.w.url1", "inbgpai", "java/lang/Exception", ProfileManager.VERSION);
                Paint paint3 = this.o;
                Intrinsics.checkNotNull(paint3);
                paint3.setColor(-1);
            }
            Paint paint4 = this.o;
            Intrinsics.checkNotNull(paint4);
            paint4.setStyle(Paint.Style.FILL);
            Paint paint5 = this.o;
            Intrinsics.checkNotNull(paint5);
            paint5.setAntiAlias(true);
        }
        LIZIZ();
        Paint paint6 = this.p;
        if (paint6 != null && this.o != null) {
            Intrinsics.checkNotNull(paint6);
            Paint.FontMetrics fontMetrics = paint6.getFontMetrics();
            float f2 = i4;
            float f3 = fontMetrics.ascent + f2;
            float f4 = f2 + fontMetrics.descent;
            float fMin = Math.min(Math.min(f3, canvas.getHeight() - f4), (this.j - (f4 - f3)) * 0.5f);
            float f5 = 1 * this.l;
            RectF rectF = new RectF(f, (f3 - fMin) - f5, this.i + f, (f4 + fMin) - f5);
            float f6 = this.k;
            Paint paint7 = this.o;
            Intrinsics.checkNotNull(paint7);
            canvas.drawRoundRect(rectF, f6, f6, paint7);
        }
        float f7 = i4;
        if (this.p != null) {
            String str = this.b;
            if (str == null) {
                str = "";
            }
            float intrinsicWidth = (6 * this.l) + f + LIZ().getIntrinsicWidth();
            float f8 = f7 - (1 * this.l);
            Paint paint8 = this.p;
            Intrinsics.checkNotNull(paint8);
            canvas.drawText(str, intrinsicWidth, f8, paint8);
        }
        Drawable drawableLIZ2 = LIZ();
        if ((drawableLIZ2 instanceof BitmapDrawable) && drawableLIZ2 != null) {
            WeakReference<Drawable> weakReference = this.q;
            if (weakReference == null || (drawableLIZ = weakReference.get()) == null) {
                drawableLIZ = LIZ();
                this.q = new WeakReference<>(drawableLIZ);
            }
            if ((drawableLIZ instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawableLIZ) != null) {
                Bitmap bitmap = bitmapDrawable.getBitmap();
                Paint paint9 = new Paint();
                try {
                    if (TextUtils.isEmpty(this.e)) {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = this.g;
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.e);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.en.w.url1", "draadic", iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = this.g;
                }
                paint9.setColorFilter(new PorterDuffColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, PorterDuff.Mode.SRC_ATOP));
                paint9.setAntiAlias(true);
                if (this.n) {
                    canvas.drawBitmap(bitmap, f + UIUtils.dip2Px(this.a, this.r), (i4 - drawableLIZ2.getMinimumHeight()) + UIUtils.dip2Px(this.a, 3.5f) + 0.0f, paint9);
                } else {
                    canvas.drawBitmap(bitmap, f + UIUtils.dip2Px(this.a, this.r), (i4 - drawableLIZ2.getMinimumHeight()) + UIUtils.dip2Px(this.a, 1.0f) + 0.0f, paint9);
                }
            }
        }
    }
}
