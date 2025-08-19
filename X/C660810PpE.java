package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PpE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660810PpE {
    public final String LIZ = "MidiResourceScoreTextLayer";
    public final float LIZIZ = C668970Q5s.LJJI();
    public int LIZJ = -1;
    public float LIZLLL = -1.0f;
    public final Paint LJ;
    public final TextPaint LJFF;
    public final RectF LJI;
    public final RectF LJII;
    public final Matrix LJIIIIZZ;
    public Disposable LJIIIZ;
    public final Bitmap LJIIJ;
    public final Bitmap LJIIJJI;
    public Bitmap LJIIL;
    public float LJIILIIL;
    public String LJIILJJIL;
    public final float LJIILL;
    public final Interpolator LJIILLIIL;

    public C660810PpE() {
        Paint paint = new Paint();
        this.LJ = paint;
        TextPaint textPaint = new TextPaint();
        this.LJFF = textPaint;
        RectF rectF = new RectF();
        this.LJI = rectF;
        this.LJII = new RectF();
        this.LJIIIIZZ = new Matrix();
        this.LJIILIIL = 1.0f;
        this.LJIILJJIL = "评分";
        float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(60);
        float fLJIIIZ2 = UtilityKotlinExtentionsKt.LJIIIZ(12);
        this.LJIILL = fLJIIIZ2;
        int i = C660820PpF.LIZIZ;
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.LJIILLIIL = interpolatorCreate;
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000"));
        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        textPaint.setTextSize(fLJIIIZ2);
        textPaint.setAntiAlias(true);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 2));
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086dee);
        this.LJIIJ = bitmapDecodeResource;
        this.LJIIJJI = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086ded);
        this.LJIIL = bitmapDecodeResource;
        rectF.top = 0.0f;
        rectF.left = 0.0f;
        rectF.right = fLJIIIZ;
        rectF.bottom = i;
    }
}
