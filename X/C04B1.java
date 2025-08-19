package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04B1, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04B1 extends Drawable {
    public final int LIZ = R.drawable.im_download_arrows;
    public final long LIZIZ;
    public final Paint LIZJ;
    public Bitmap LIZLLL;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LIZJ.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LIZJ.setColorFilter(colorFilter);
    }

    public C04B1(long j) {
        this.LIZIZ = j;
        Paint paint = new Paint();
        this.LIZJ = paint;
        paint.setDither(true);
        paint.setFilterBitmap(true);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.LIZLLL == null) {
            this.LIZLLL = BitmapFactory.decodeResource(C1740710vI2.LIZJ().getResources(), this.LIZ);
        }
        Bitmap bitmap = this.LIZLLL;
        if (bitmap != null) {
            canvas.drawColor(0);
            Intrinsics.checkNotNullExpressionValue(getBounds(), "getBounds(...)");
            canvas.drawBitmap(bitmap, (r4.width() / 2) - (bitmap.getWidth() / 2), (r4.height() / 2) - (bitmap.getHeight() / 2), this.LIZJ);
            this.LIZJ.setTextSize(DuxUnitExtensionKt.LIZ(12.0f));
            this.LIZJ.setTextAlign(Paint.Align.RIGHT);
            this.LIZJ.setStyle(Paint.Style.FILL);
            this.LIZJ.setColor(-1);
            this.LIZJ.setAntiAlias(true);
            this.LIZJ.setStrokeCap(Paint.Cap.ROUND);
            this.LIZJ.setStrokeWidth(1.0f);
            StringBuilder sb = StringBuilderCache.get();
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this.LIZIZ / 1048576)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append("MB");
            canvas.drawText(StringBuilderCache.release(sb), r4.width() - DuxUnitExtensionKt.LIZ(4.0f), r4.height() - this.LIZJ.getTextSize(), this.LIZJ);
        }
    }
}
