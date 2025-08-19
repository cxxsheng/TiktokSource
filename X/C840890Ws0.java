package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.ReplacementSpan;
import androidx.core.content.ContextCompat;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;

/* renamed from: X.0Ws0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C840890Ws0 extends AbstractC840880Wrz {
    public final Drawable c;
    public final int d;

    public C840890Ws0(int i, final int i2) {
        new ReplacementSpan(i2) { // from class: X.0Wrz
            public final int a;
            public WeakReference<Drawable> b;

            public final Drawable LIZ() {
                Drawable drawable;
                WeakReference<Drawable> weakReference = this.b;
                Drawable drawable2 = null;
                if (weakReference != null) {
                    drawable = weakReference.get();
                } else {
                    drawable = null;
                }
                if (drawable == null) {
                    C840890Ws0 c840890Ws0 = (C840890Ws0) this;
                    drawable = c840890Ws0.c;
                    if (drawable == null) {
                        try {
                            drawable2 = ContextCompat.getDrawable(ApplicationUtil.INSTANCE.getApplication(), c840890Ws0.d);
                            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.com2.ba.richtext.spa1", "gdra1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        drawable = drawable2;
                    }
                    this.b = new WeakReference<>(drawable);
                }
                return drawable;
            }

            {
                this.a = i2;
            }

            @Override // android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                int i5;
                Rect bounds = LIZ().getBounds();
                if (fontMetricsInt != null && (i5 = fontMetricsInt.bottom - fontMetricsInt.top) < bounds.height()) {
                    int i6 = this.a;
                    if (i6 == 3) {
                        fontMetricsInt.top = fontMetricsInt.top;
                        fontMetricsInt.bottom = bounds.height() + fontMetricsInt.top;
                    } else if (i6 == 2) {
                        int i7 = i5 / 4;
                        fontMetricsInt.top = ((-bounds.height()) / 2) - i7;
                        fontMetricsInt.bottom = (bounds.height() / 2) - i7;
                    } else {
                        int i8 = -bounds.height();
                        int i9 = fontMetricsInt.bottom;
                        fontMetricsInt.top = i8 + i9;
                        fontMetricsInt.bottom = i9;
                    }
                    fontMetricsInt.ascent = fontMetricsInt.top;
                    fontMetricsInt.descent = fontMetricsInt.bottom;
                }
                return bounds.right;
            }

            @Override // android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                int iHeight;
                float fHeight;
                Drawable drawableLIZ = LIZ();
                Rect bounds = drawableLIZ.getBounds();
                canvas.save();
                if (bounds.height() < i7 - i5) {
                    int i8 = this.a;
                    if (i8 == 3) {
                        fHeight = i5;
                    } else {
                        if (i8 == 2) {
                            iHeight = ((i7 + i5) - bounds.height()) / 2;
                        } else if (i8 == 1) {
                            fHeight = i6 - bounds.height();
                        } else {
                            iHeight = i7 - bounds.height();
                        }
                        fHeight = iHeight;
                    }
                    canvas.translate(f, fHeight);
                } else {
                    canvas.translate(f, i5);
                }
                drawableLIZ.draw(canvas);
                canvas.restore();
            }
        };
        this.d = i;
    }

    public C840890Ws0(Drawable drawable, final int i) {
        new ReplacementSpan(i) { // from class: X.0Wrz
            public final int a;
            public WeakReference<Drawable> b;

            public final Drawable LIZ() {
                Drawable drawable2;
                WeakReference<Drawable> weakReference = this.b;
                Drawable drawable22 = null;
                if (weakReference != null) {
                    drawable2 = weakReference.get();
                } else {
                    drawable2 = null;
                }
                if (drawable2 == null) {
                    C840890Ws0 c840890Ws0 = (C840890Ws0) this;
                    drawable2 = c840890Ws0.c;
                    if (drawable2 == null) {
                        try {
                            drawable22 = ContextCompat.getDrawable(ApplicationUtil.INSTANCE.getApplication(), c840890Ws0.d);
                            drawable22.setBounds(0, 0, drawable22.getIntrinsicWidth(), drawable22.getIntrinsicHeight());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.com2.ba.richtext.spa1", "gdra1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        drawable2 = drawable22;
                    }
                    this.b = new WeakReference<>(drawable2);
                }
                return drawable2;
            }

            {
                this.a = i;
            }

            @Override // android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                int i5;
                Rect bounds = LIZ().getBounds();
                if (fontMetricsInt != null && (i5 = fontMetricsInt.bottom - fontMetricsInt.top) < bounds.height()) {
                    int i6 = this.a;
                    if (i6 == 3) {
                        fontMetricsInt.top = fontMetricsInt.top;
                        fontMetricsInt.bottom = bounds.height() + fontMetricsInt.top;
                    } else if (i6 == 2) {
                        int i7 = i5 / 4;
                        fontMetricsInt.top = ((-bounds.height()) / 2) - i7;
                        fontMetricsInt.bottom = (bounds.height() / 2) - i7;
                    } else {
                        int i8 = -bounds.height();
                        int i9 = fontMetricsInt.bottom;
                        fontMetricsInt.top = i8 + i9;
                        fontMetricsInt.bottom = i9;
                    }
                    fontMetricsInt.ascent = fontMetricsInt.top;
                    fontMetricsInt.descent = fontMetricsInt.bottom;
                }
                return bounds.right;
            }

            @Override // android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                int iHeight;
                float fHeight;
                Drawable drawableLIZ = LIZ();
                Rect bounds = drawableLIZ.getBounds();
                canvas.save();
                if (bounds.height() < i7 - i5) {
                    int i8 = this.a;
                    if (i8 == 3) {
                        fHeight = i5;
                    } else {
                        if (i8 == 2) {
                            iHeight = ((i7 + i5) - bounds.height()) / 2;
                        } else if (i8 == 1) {
                            fHeight = i6 - bounds.height();
                        } else {
                            iHeight = i7 - bounds.height();
                        }
                        fHeight = iHeight;
                    }
                    canvas.translate(f, fHeight);
                } else {
                    canvas.translate(f, i5);
                }
                drawableLIZ.draw(canvas);
                canvas.restore();
            }
        };
        this.c = drawable;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    public C840890Ws0(Bitmap bitmap, final int i) {
        new ReplacementSpan(i) { // from class: X.0Wrz
            public final int a;
            public WeakReference<Drawable> b;

            public final Drawable LIZ() {
                Drawable drawable2;
                WeakReference<Drawable> weakReference = this.b;
                Drawable drawable22 = null;
                if (weakReference != null) {
                    drawable2 = weakReference.get();
                } else {
                    drawable2 = null;
                }
                if (drawable2 == null) {
                    C840890Ws0 c840890Ws0 = (C840890Ws0) this;
                    drawable2 = c840890Ws0.c;
                    if (drawable2 == null) {
                        try {
                            drawable22 = ContextCompat.getDrawable(ApplicationUtil.INSTANCE.getApplication(), c840890Ws0.d);
                            drawable22.setBounds(0, 0, drawable22.getIntrinsicWidth(), drawable22.getIntrinsicHeight());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.com2.ba.richtext.spa1", "gdra1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        drawable2 = drawable22;
                    }
                    this.b = new WeakReference<>(drawable2);
                }
                return drawable2;
            }

            {
                this.a = i;
            }

            @Override // android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                int i5;
                Rect bounds = LIZ().getBounds();
                if (fontMetricsInt != null && (i5 = fontMetricsInt.bottom - fontMetricsInt.top) < bounds.height()) {
                    int i6 = this.a;
                    if (i6 == 3) {
                        fontMetricsInt.top = fontMetricsInt.top;
                        fontMetricsInt.bottom = bounds.height() + fontMetricsInt.top;
                    } else if (i6 == 2) {
                        int i7 = i5 / 4;
                        fontMetricsInt.top = ((-bounds.height()) / 2) - i7;
                        fontMetricsInt.bottom = (bounds.height() / 2) - i7;
                    } else {
                        int i8 = -bounds.height();
                        int i9 = fontMetricsInt.bottom;
                        fontMetricsInt.top = i8 + i9;
                        fontMetricsInt.bottom = i9;
                    }
                    fontMetricsInt.ascent = fontMetricsInt.top;
                    fontMetricsInt.descent = fontMetricsInt.bottom;
                }
                return bounds.right;
            }

            @Override // android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                int iHeight;
                float fHeight;
                Drawable drawableLIZ = LIZ();
                Rect bounds = drawableLIZ.getBounds();
                canvas.save();
                if (bounds.height() < i7 - i5) {
                    int i8 = this.a;
                    if (i8 == 3) {
                        fHeight = i5;
                    } else {
                        if (i8 == 2) {
                            iHeight = ((i7 + i5) - bounds.height()) / 2;
                        } else if (i8 == 1) {
                            fHeight = i6 - bounds.height();
                        } else {
                            iHeight = i7 - bounds.height();
                        }
                        fHeight = iHeight;
                    }
                    canvas.translate(f, fHeight);
                } else {
                    canvas.translate(f, i5);
                }
                drawableLIZ.draw(canvas);
                canvas.restore();
            }
        };
        BitmapDrawable bitmapDrawable = new BitmapDrawable(ApplicationUtil.INSTANCE.getApplication().getResources(), bitmap);
        this.c = bitmapDrawable;
        bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight());
    }
}
