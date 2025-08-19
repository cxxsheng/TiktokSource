package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Wad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C830120Wad extends AppCompatSeekBar {
    public Drawable a;
    public final C552910Lfa b;
    public int c;
    public boolean d;
    public boolean e;

    public int getDefaultProgress() {
        return this.c;
    }

    private final float getOffset() {
        return getResources().getDimension(R.dimen.__res_0x7f070514) / 2;
    }

    private final Drawable getBgDrawable() {
        if (this.d) {
            return ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0817f1);
        }
        if (this.e) {
            return ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0817f2);
        }
        return ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0817f0);
    }

    public void setDefaultProgress(int i) {
        this.c = i;
        invalidate();
    }

    @Override // android.widget.ProgressBar, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable dr) {
        Intrinsics.checkNotNullParameter(dr, "dr");
        super.invalidateDrawable(dr);
    }

    public final void setIsAlwaysLight(boolean z) {
        this.d = z;
        this.a = getBgDrawable();
        invalidate();
    }

    public final void setIsAlwaysNight(boolean z) {
        this.e = z;
        this.a = getBgDrawable();
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LIZIZ(canvas);
        LIZJ(canvas);
        LIZLLL(canvas);
        Drawable thumb = getThumb();
        if (thumb != null) {
            int iSave = canvas.save();
            canvas.translate(0.0f, getPaddingTop());
            thumb.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.sli29.TickMarkSeekBar", "com_bytedance_dux_slider_TickMarkSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(Canvas canvas) {
        if (this.a != null) {
            int iSave = canvas.save();
            canvas.translate(getOffset(), getPaddingTop());
            int measuredHeight = getMeasuredHeight() / 2;
            Drawable drawable = this.a;
            Intrinsics.checkNotNull(drawable);
            int intrinsicHeight = measuredHeight - (drawable.getIntrinsicHeight() / 2);
            int measuredWidth = getMeasuredWidth() - ((int) (getOffset() * 2));
            int measuredHeight2 = getMeasuredHeight() / 2;
            Drawable drawable2 = this.a;
            Intrinsics.checkNotNull(drawable2);
            Rect rect = new Rect(0, intrinsicHeight, measuredWidth, measuredHeight2 + (drawable2.getIntrinsicHeight() / 2));
            Drawable drawable3 = this.a;
            if (drawable3 != null) {
                drawable3.setBounds(rect);
            }
            Drawable drawable4 = this.a;
            if (drawable4 != null) {
                drawable4.draw(canvas);
            }
            canvas.restoreToCount(iSave);
        }
    }

    public final void LIZJ(Canvas canvas) {
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            int iSave = canvas.save();
            canvas.translate(getOffset(), getPaddingTop());
            progressDrawable.setBounds(new Rect(0, (getMeasuredHeight() / 2) - (progressDrawable.getIntrinsicHeight() / 2), getMeasuredWidth() - ((int) (getOffset() * 2)), (getMeasuredHeight() / 2) + (progressDrawable.getIntrinsicHeight() / 2)));
            progressDrawable.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    public final void LIZLLL(Canvas canvas) {
        int i;
        C552910Lfa c552910Lfa = this.b;
        if (c552910Lfa != null) {
            float max = this.c / getMax();
            if (Build.VERSION.SDK_INT >= 26) {
                max = this.c / (getMax() - getMin());
            }
            double d = max;
            int i2 = 1;
            if (0.0d <= d && d <= 1.0d) {
                int intrinsicWidth = c552910Lfa.getIntrinsicWidth();
                int intrinsicHeight = c552910Lfa.getIntrinsicHeight();
                if (intrinsicWidth >= 0) {
                    i = intrinsicWidth / 2;
                } else {
                    i = 1;
                }
                if (intrinsicHeight >= 0) {
                    i2 = intrinsicHeight / 2;
                }
                c552910Lfa.setBounds(-i, -i2, i, i2);
                int iSave = canvas.save();
                canvas.translate(((getWidth() - (getOffset() * 2)) * max) + getOffset(), getHeight() / 2);
                c552910Lfa.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C830120Wad(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C830120Wad(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        this.a = getBgDrawable();
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f081840);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        this.b = new C552910Lfa(resources, bitmapDecodeResource);
        final Resources resources2 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        final Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f081865);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource2, "decodeResource(...)");
        setThumb(new BitmapDrawable(resources2, bitmapDecodeResource2) { // from class: X.05Ib
            @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
            public final int getIntrinsicHeight() {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }

            @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
            public final int getIntrinsicWidth() {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(resources2, bitmapDecodeResource2);
                Intrinsics.checkNotNullParameter(resources2, "res");
                Intrinsics.checkNotNullParameter(bitmapDecodeResource2, "bitmap");
            }
        });
        setThumbOffset(0);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int intrinsicHeight;
        super.onSizeChanged(i, i2, i3, i4);
        int paddingTop = (i2 - getPaddingTop()) - getPaddingBottom();
        if (getThumb() != null) {
            intrinsicHeight = getThumb().getIntrinsicHeight();
        } else {
            intrinsicHeight = 0;
        }
        if (intrinsicHeight > paddingTop && getThumb() != null) {
            int i5 = (paddingTop - intrinsicHeight) / 2;
            Rect bounds = getThumb().getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            getThumb().setBounds(new Rect(bounds.left, i5, bounds.right, intrinsicHeight + i5));
        }
    }
}
