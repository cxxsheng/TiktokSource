package X;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ext.SeekBarDrawerPriority;
import com.ss.android.ugc.aweme.video.opt.SeekBarBufferBlockTypeExperiment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1399560mPn extends AbstractC1681620tkj {
    public static final int LJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final CustomizedUISeekBar LIZ;
    public final Bitmap LIZIZ;
    public final Bitmap LIZJ;
    public final Rect LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public float LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public double LJIILJJIL;
    public final RectF LJIILL;
    public final Path LJIILLIIL;
    public final long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public ValueAnimator LJIJJ;
    public boolean LJIJJLI;

    @Override // X.AbstractC1681620tkj
    public final void LIZ(Aweme aweme) {
    }

    @Override // X.AbstractC1681620tkj
    public final int LIZLLL() {
        return SeekBarDrawerPriority.BUFFER_BLOCK.ordinal();
    }

    @Override // X.AbstractC1681620tkj
    public final boolean LIZIZ() {
        if (this.LJIJJLI && this.LIZ.getState() != SeekBarState.State.DRAGGING && this.LIZIZ != null && this.LIZJ != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1399560mPn(CustomizedUISeekBar seekBar) {
        Bitmap bitmapLJ;
        super(seekBar);
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.LIZ = seekBar;
        Drawable drawable = AppCompatResources.getDrawable(seekBar.getContext(), R.drawable.__res_0x7f0812b8);
        Drawable drawable2 = AppCompatResources.getDrawable(seekBar.getContext(), R.drawable.__res_0x7f0812b9);
        if (drawable != null) {
            bitmapLJ = C1077180e1p.LJ(drawable, UIUtils.getScreenWidth(seekBar.getContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 4);
        } else {
            bitmapLJ = null;
        }
        this.LIZIZ = bitmapLJ;
        this.LIZJ = drawable2 != null ? C1077180e1p.LJ(drawable2, UIUtils.getScreenWidth(seekBar.getContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 4) : null;
        this.LIZLLL = new Rect();
        this.LJIIJ = 1.0f;
        this.LJIILL = new RectF();
        this.LJIILLIIL = new Path();
        this.LJIIZILJ = 1500L;
        this.LJIJ = 700L;
    }

    @Override // X.AbstractC1681620tkj
    public final void LIZJ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.LJIIIIZZ = this.LIZ.getWidth();
        this.LJIIIZ = this.LIZ.getHeight();
        this.LJ = this.LIZ.getPaddingLeft();
        this.LJFF = this.LIZ.getPaddingTop();
        this.LJI = this.LIZ.getPaddingRight();
        this.LJII = this.LIZ.getPaddingBottom();
        this.LJIIJJI = (this.LJIIIIZZ - this.LJ) - this.LJI;
        float progress = (this.LIZ.getProgress() * 1.0f) / this.LIZ.getMax();
        this.LJIIJ = progress;
        this.LJIIL = (int) (this.LJIIJJI * progress);
        boolean z = false;
        if (((Number) SeekBarBufferBlockTypeExperiment.LIZ.getValue()).intValue() == 1 || this.LJIIL <= LJIL) {
            z = true;
        }
        if (z) {
            Bitmap bitmap = this.LIZJ;
            if (bitmap != null) {
                if (this.LJIJI == 0) {
                    this.LJIJI = System.currentTimeMillis();
                    return;
                }
                double dCurrentTimeMillis = (System.currentTimeMillis() - this.LJIJI) / this.LJIIZILJ;
                this.LJIILJJIL = dCurrentTimeMillis;
                int i = this.LJIIJJI;
                this.LJIILIIL = (int) (2 * dCurrentTimeMillis * i);
                if (dCurrentTimeMillis >= 1.0d) {
                    this.LJIILIIL = i * 2;
                    this.LJIJI = System.currentTimeMillis();
                }
                int i2 = this.LJIILIIL + this.LJ;
                this.LIZLLL.set(i2 - this.LJIIJJI, this.LJFF, i2, this.LJIIIZ - this.LJII);
                this.LJIILL.set(this.LJ, this.LJFF, this.LJIIIIZZ - this.LJI, this.LJIIIZ - this.LJII);
                this.LJIILLIIL.reset();
                float f = ((this.LJIIIZ - this.LJFF) - this.LJII) / 2.0f;
                this.LJIILLIIL.addRoundRect(this.LJIILL, f, f, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.LJIILLIIL);
                canvas.drawBitmap(bitmap, (Rect) null, this.LIZLLL, (Paint) null);
                canvas.restore();
                return;
            }
            return;
        }
        Bitmap bitmap2 = this.LIZIZ;
        if (bitmap2 == null) {
            return;
        }
        if (this.LJIJI == 0) {
            this.LJIJI = System.currentTimeMillis();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LJIIJ > 0.5d) {
            this.LJIJ = 900L;
        } else {
            this.LJIJ = 700L;
        }
        double d = (jCurrentTimeMillis - this.LJIJI) / this.LJIJ;
        this.LJIILJJIL = d;
        double dCos = (1 - Math.cos(d * 3.141592653589793d)) / 2;
        int i3 = this.LJIIL;
        this.LJIILIIL = (int) (dCos * i3);
        if (this.LJIILJJIL >= 1.0d) {
            this.LJIILIIL = i3;
            this.LJIJI = System.currentTimeMillis();
        }
        int i4 = this.LJIILIIL;
        int i5 = this.LJ;
        this.LIZLLL.set(i5, this.LJFF, i4 + i5, this.LJIIIZ - this.LJII);
        this.LJIILL.set(this.LJ, this.LJFF, this.LJIIIIZZ - this.LJI, this.LJIIIZ - this.LJII);
        this.LJIILLIIL.reset();
        float f2 = ((this.LJIIIZ - this.LJFF) - this.LJII) / 2.0f;
        this.LJIILLIIL.addRoundRect(this.LJIILL, f2, f2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.LJIILLIIL);
        canvas.drawBitmap(bitmap2, (Rect) null, this.LIZLLL, (Paint) null);
        canvas.restore();
    }
}
