package X;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.TypedValue;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarTrackingPlayProgressAb;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ext.SeekBarDrawerPriority;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1399520mPj extends AbstractC1681620tkj {
    public final CustomizedUISeekBar LIZ;
    public final Path LIZIZ;
    public final Paint LIZJ;
    public final Paint LIZLLL;
    public float LJ;
    public Integer LJFF;
    public long LJI;
    public int LJII;
    public final float LJIIIIZZ;
    public float LJIIIZ;
    public ValueAnimator LJIIJ;

    @Override // X.AbstractC1681620tkj
    public final boolean LIZIZ() {
        C1399550mPm c1399550mPm = SeekBarTrackingPlayProgressAb.LIZ;
        return SeekBarTrackingPlayProgressAb.LIZJ;
    }

    @Override // X.AbstractC1681620tkj
    public final int LIZLLL() {
        return SeekBarDrawerPriority.TRACKING_PLAY_PROGRESS.ordinal();
    }

    @Override // X.AbstractC1681620tkj
    public final void LIZ(Aweme aweme) {
        Integer num;
        if (aweme != null) {
            num = aweme.duration;
        } else {
            num = null;
        }
        this.LJFF = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1399520mPj(CustomizedUISeekBar seekBar) {
        super(seekBar);
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.LIZ = seekBar;
        this.LIZIZ = new Path();
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(seekBar.getContext().getResources(), R.color.__res_0x7f060097));
        this.LIZJ = paint;
        Paint paint2 = new Paint();
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(seekBar.getContext().getResources(), R.color.__res_0x7f060098));
        this.LIZLLL = paint2;
        this.LJIIIIZZ = TypedValue.applyDimension(1, (float) 0.7d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    @Override // X.AbstractC1681620tkj
    public final void LIZJ(Canvas canvas) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.LIZ.getState() != SeekBarState.State.DRAGGING) {
            return;
        }
        Integer num = this.LJFF;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C1399550mPm c1399550mPm = SeekBarTrackingPlayProgressAb.LIZ;
        if (iIntValue <= SeekBarTrackingPlayProgressAb.LJ || this.LIZ.getThumbPreviewMode()) {
            return;
        }
        float paddingLeft = this.LIZ.getPaddingLeft();
        float paddingTop = this.LIZ.getPaddingTop();
        CustomizedUISeekBar customizedUISeekBar = this.LIZ;
        int measuredWidth = (customizedUISeekBar.getMeasuredWidth() - customizedUISeekBar.getPaddingLeft()) - customizedUISeekBar.getPaddingRight();
        CustomizedUISeekBar customizedUISeekBar2 = this.LIZ;
        int measuredHeight = (customizedUISeekBar2.getMeasuredHeight() - customizedUISeekBar2.getPaddingTop()) - customizedUISeekBar2.getPaddingBottom();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f = measuredWidth;
        float paddingLeft2 = (this.LIZ.getPaddingLeft() + (this.LJ * f)) - (iRoundToInt / 2);
        float f2 = measuredHeight;
        float f3 = f2 / 2.0f;
        this.LIZIZ.reset();
        float f4 = paddingTop + f2;
        this.LIZIZ.addRoundRect(paddingLeft, paddingTop, paddingLeft + f, f4, f3, f3, Path.Direction.CW);
        canvas.clipPath(this.LIZIZ);
        canvas.drawRect(paddingLeft, paddingTop, paddingLeft2, f4, this.LIZLLL);
        canvas.drawRect(paddingLeft2, paddingTop, paddingLeft2 + iRoundToInt, f4, this.LIZJ);
    }

    public final void LJ(float f, boolean z) {
        float f2;
        int iIntValue;
        final float f3;
        int i;
        if (!z) {
            this.LJ = f;
            this.LIZ.invalidate();
            return;
        }
        if (f > 1.0f) {
            f2 = 1.0f;
        } else {
            f2 = f;
        }
        Integer num = this.LJFF;
        boolean z2 = false;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJI;
        if (jCurrentTimeMillis > 500) {
            jCurrentTimeMillis = 300;
        }
        if (iIntValue < 30000 && 1 <= (i = (int) (((100.0f - f) / 100) * iIntValue)) && i < 300) {
            jCurrentTimeMillis = i + 300;
            f2 = 100.0f;
        }
        Pair pair = new Pair(Float.valueOf(f2), Long.valueOf(jCurrentTimeMillis));
        final float fFloatValue = ((Number) pair.getFirst()).floatValue();
        float f4 = this.LJ;
        if (fFloatValue >= f4) {
            f3 = fFloatValue - f4;
        } else {
            f3 = (1.0f - f4) + fFloatValue;
        }
        if (this.LJIIIZ <= 0.0f) {
            if (this.LJII <= 0) {
                this.LJII = DuxUnitExtensionKt.LIZJ(AppContextManager.INSTANCE.getApplicationContext());
            }
            this.LJIIIZ = this.LJIIIIZZ / this.LJII;
        }
        this.LJI = System.currentTimeMillis();
        if (((Number) pair.getSecond()).longValue() >= 50) {
            z2 = true;
        }
        ValueAnimator valueAnimator = this.LJIIJ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.LJIIJ = null;
        if (z2) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(((Number) pair.getSecond()).longValue());
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0mPk
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue2 = fFloatValue - (((Float) animatedValue).floatValue() * f3);
                    C1399520mPj c1399520mPj = this;
                    c1399520mPj.LJ = fFloatValue2;
                    c1399520mPj.LIZ.invalidate();
                }
            });
            this.LJIIJ = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
            return;
        }
        this.LJ = fFloatValue;
        this.LIZ.invalidate();
    }
}
