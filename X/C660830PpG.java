package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660830PpG {
    public final Paint LIZ;
    public final Paint LIZIZ;
    public final int LIZJ;

    public C660830PpG() {
        Paint paint = new Paint();
        this.LIZ = paint;
        Paint paint2 = new Paint();
        this.LIZIZ = paint2;
        this.LIZJ = 4;
        paint2.setAntiAlias(true);
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0fffffff"));
        paint2.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(0.2f));
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"));
    }

    public final void LIZ(Canvas canvas, int i) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect rect = new Rect();
        rect.left = 0;
        int i2 = C660820PpF.LIZIZ;
        rect.top = i2;
        rect.right = i;
        rect.bottom = i2 + C660820PpF.LIZJ;
        canvas.drawRect(rect, this.LIZ);
        int i3 = C660970PpU.LIZ;
        int i4 = this.LIZJ;
        int i5 = i3 / (i4 + 1);
        int i6 = 1;
        if (1 > i4) {
            return;
        }
        while (true) {
            float f = rect.top + (i6 * i5);
            canvas.drawLine(0.0f, f, i, f, this.LIZIZ);
            if (i6 != i4) {
                i6++;
            } else {
                return;
            }
        }
    }
}
