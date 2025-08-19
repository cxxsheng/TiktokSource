package X;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.MarqueeDrawWasteOptV1;
import com.ss.android.ugc.aweme.feed.widget.ChapterMarQueeViewMemLeakFix;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Why, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834670Why extends View {
    public final TextPaint a;
    public final Paint.FontMetrics b;
    public String c;
    public int d;
    public float e;
    public float f;
    public int g;
    public long h;
    public boolean i;
    public String j;
    public String k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public final ValueAnimator f2378m;
    public final Path n;
    public final C834680Whz o;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        if (MarqueeDrawWasteOptV1.LIZ()) {
            this.f2378m.removeAllUpdateListeners();
            if (((Boolean) ChapterMarQueeViewMemLeakFix.LIZ.getValue()).booleanValue()) {
                Context context = getContext();
                if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                    lifecycle.removeObserver(this.o);
                }
            }
        }
        if (this.g == 0) {
            LIZ();
        }
    }

    public final void LIZ() {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        if (this.g == 2) {
            return;
        }
        this.g = 2;
        this.e = 0.0f;
        this.h = 0L;
        invalidate();
        if (MarqueeDrawWasteOptV1.LIZ()) {
            this.f2378m.removeAllUpdateListeners();
            this.f2378m.end();
            if (((Boolean) ChapterMarQueeViewMemLeakFix.LIZ.getValue()).booleanValue()) {
                Context context = getContext();
                if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                    lifecycle.removeObserver(this.o);
                }
            }
        }
    }

    public final void setSpeed(int i) {
        this.d = i;
    }

    public final void setTextColor(int i) {
        this.a.setColor(i);
    }

    public final void setTextShadow(int i) {
        this.a.setShadowLayer(1.0f, 1.0f, 1.0f, i);
    }

    public final void setTextSize(int i) {
        this.a.setTextSize(i);
        this.a.getFontMetrics(this.b);
    }

    public final void setText(int i) throws Resources.NotFoundException {
        String string = getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setText(string);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ChapterMarqueeView", "com_ss_android_ugc_aweme_feed_widget_ChapterMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(text);
        sb.append("    ");
        String strRelease = StringBuilderCache.release(sb);
        this.c = strRelease;
        this.k = text;
        this.f = this.a.measureText(strRelease);
        this.l = this.a.measureText(this.k);
        this.e = 0.0f;
        this.h = 0L;
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Whz] */
    public C834670Why(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TextPaint textPaint = new TextPaint();
        this.a = textPaint;
        this.b = new Paint.FontMetrics();
        this.c = "";
        this.d = 7;
        this.j = "";
        this.k = "";
        this.f2378m = ObjectAnimator.ofFloat(0.0f, 360.0f);
        this.n = new Path();
        this.o = new ByteXGenericLifecycleObserver() { // from class: X.0Whz
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.f2378m.removeAllUpdateListeners();
            }
        };
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int resToColor = ViewExtentionKt.getResToColor(R.color.__res_0x7f060095);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f040c78, R.attr.__res_0x7f040ec3, R.attr.__res_0x7f040ec4, R.attr.__res_0x7f040ec5});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 7);
        int color = typedArrayObtainStyledAttributes.getColor(1, resToColor);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, iRoundToInt);
        int color2 = typedArrayObtainStyledAttributes.getColor(2, 0);
        typedArrayObtainStyledAttributes.recycle();
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(dimensionPixelSize);
        textPaint.setColor(color);
        textPaint.setShadowLayer(1.0f, 1.0f, 1.0f, color2);
        synchronized (C840910Ws2.LIZJ()) {
        }
        this.g = 2;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.h > 0) {
            float f = (((jUptimeMillis - r3) - 0) * this.d) / 1000.0f;
            float f2 = this.e;
            if (this.i) {
                i3 = 1;
            } else {
                i3 = -1;
            }
            this.e = (f2 + (f * i3)) % this.f;
        }
        if (this.g == 0) {
            this.h = jUptimeMillis;
        }
        this.a.getFontMetrics(this.b);
        float f3 = 0.0f;
        if (this.g == 0) {
            canvas.save();
            canvas.clipPath(this.n);
            while (true) {
                float measuredWidth = getMeasuredWidth();
                float f4 = this.e;
                boolean z = this.i;
                if (z) {
                    i = 1;
                } else {
                    i = -1;
                }
                if (f3 >= measuredWidth + (i * f4)) {
                    break;
                }
                String str = this.c;
                if (z) {
                    i2 = -1;
                } else {
                    i2 = 1;
                }
                canvas.drawText(str, f4 + (i2 * f3), -this.b.top, this.a);
                f3 += this.f;
            }
            canvas.restore();
        } else {
            int measuredWidth2 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            if (measuredWidth2 > 0) {
                float f5 = measuredWidth2;
                if (this.l > f5) {
                    CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.k, this.a, f5, TextUtils.TruncateAt.END);
                    Intrinsics.checkNotNull(charSequenceEllipsize, "null cannot be cast to non-null type kotlin.String");
                    String str2 = (String) charSequenceEllipsize;
                    this.j = str2;
                    if (str2 != null && str2.length() != 0) {
                        canvas.drawText(this.j, (getMeasuredWidth() - this.a.measureText(this.j)) / 2.0f, -this.b.top, this.a);
                    } else {
                        canvas.drawText("...", (getMeasuredWidth() - this.a.measureText("...")) / 2.0f, -this.b.top, this.a);
                    }
                } else {
                    canvas.drawText(this.k, (getMeasuredWidth() - this.l) / 2.0f, -this.b.top, this.a);
                }
            } else if (this.l > 0.0f) {
                canvas.drawText("...", 0.0f, -this.b.top, this.a);
            }
        }
        if (this.g == 0) {
            if (MarqueeDrawWasteOptV1.LIZ()) {
                postInvalidateDelayed(16L);
            } else {
                postInvalidateDelayed(MarqueeDrawWasteOptV1.LIZJ());
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = true;
        if (ViewCompat.getLayoutDirection(this) != 1) {
            z = false;
        }
        this.i = z;
        this.a.getFontMetrics(this.b);
        Paint.FontMetrics fontMetrics = this.b;
        setMeasuredDimension(View.MeasureSpec.getSize(i), (int) (fontMetrics.bottom - fontMetrics.top));
        this.n.reset();
        this.n.addRect(getPaddingLeft(), 0.0f, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight(), Path.Direction.CW);
    }
}
