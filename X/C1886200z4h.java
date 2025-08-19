package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.style.DynamicDrawableSpan;
import android.widget.TextView;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z4h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886200z4h extends DynamicDrawableSpan {
    public static final RenamedLruCache<String, Bitmap> i = new RenamedLruCache<>(8);
    public final TextView a;
    public final Integer b;
    public final Integer c;
    public final int d;
    public final int e;
    public Drawable f;
    public Spannable g;
    public String h;

    @Override // android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        return this.f;
    }

    public final void LIZIZ(String str) {
        this.h = str;
        if (str != null) {
            Bitmap bitmap = i.get(str);
            if (bitmap != null) {
                LIZ(bitmap);
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.callerId("PoiImageSpan");
            final WeakReference weakReference = new WeakReference(this);
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener(weakReference) { // from class: X.0z4j
                public final WeakReference<C1886200z4h> a;

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    C1886200z4h.i.evictAll();
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "refSpan");
                    this.a = weakReference;
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap2) {
                    String str2;
                    C1886200z4h c1886200z4h = this.a.get();
                    if (c1886200z4h == null) {
                        return;
                    }
                    if (bitmap2 != null && (str2 = c1886200z4h.h) != null) {
                        C1886200z4h.i.put(str2, bitmap2);
                    }
                    c1886200z4h.LIZ(bitmap2);
                }
            });
        }
    }

    public final void LIZ(Bitmap bitmap) {
        Context context;
        final Resources resources;
        Integer num;
        Spannable spannable;
        if (bitmap != null && (context = this.a.getContext()) != null && (resources = context.getResources()) != null && (num = this.b) != null) {
            final int iIntValue = num.intValue();
            Integer num2 = this.c;
            if (num2 != null) {
                final int iIntValue2 = num2.intValue();
                final Bitmap bitmapResizeBitmap = BitmapUtils.resizeBitmap(bitmap, iIntValue, iIntValue2);
                if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmapResizeBitmap);
                    bitmapDrawable.setBounds(0, 0, iIntValue, iIntValue2);
                    this.f = bitmapDrawable;
                    Spannable spannable2 = this.g;
                    if (spannable2 != null) {
                        C1CNN.LIZ(spannable2, this, this);
                    }
                    CharSequence text = this.a.getText();
                    if ((text instanceof Spannable) && (spannable = (Spannable) text) != null) {
                        C1CNN.LIZ(spannable, this, this);
                        return;
                    }
                    return;
                }
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0z4i
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Spannable spannable3;
                        C1886200z4h c1886200z4h = this.a;
                        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(resources, bitmapResizeBitmap);
                        bitmapDrawable2.setBounds(0, 0, iIntValue, iIntValue2);
                        c1886200z4h.f = bitmapDrawable2;
                        C1886200z4h c1886200z4h2 = this.a;
                        Spannable spannable4 = c1886200z4h2.g;
                        if (spannable4 != null) {
                            C1CNN.LIZ(spannable4, c1886200z4h2, c1886200z4h2);
                        }
                        CharSequence text2 = this.a.a.getText();
                        if ((text2 instanceof Spannable) && (spannable3 = (Spannable) text2) != null) {
                            C1886200z4h c1886200z4h3 = this.a;
                            C1CNN.LIZ(spannable3, c1886200z4h3, c1886200z4h3);
                        }
                    }
                });
            }
        }
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        return this.f.getBounds().width() + this.d + this.e;
    }

    public C1886200z4h(TextView textView, Integer num, Integer num2, int i2, int i3) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.a = textView;
        this.b = num;
        this.c = num2;
        this.d = i2;
        this.e = i3;
        ColorDrawable colorDrawable = new ColorDrawable(0);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        colorDrawable.setBounds(0, 0, iIntValue, iIntValue2);
        this.f = colorDrawable;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        canvas.save();
        canvas.translate(f + this.d, ((((fontMetricsInt.descent + i5) + i5) + fontMetricsInt.ascent) / 2.0f) - (this.f.getBounds().bottom / 2.0f));
        this.f.draw(canvas);
        canvas.restore();
        this.f.getBounds().width();
    }
}
