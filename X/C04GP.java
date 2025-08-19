package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.04GP, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04GP {
    public static final /* synthetic */ int LIZ = 0;

    public static Bitmap LIZ(Bitmap bitmap, int i, Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(config, "config");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        int i2 = (int) (i * (width / 1080));
        int i3 = 0;
        IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, height), i2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
            while (true) {
                IntProgression intProgressionStep2 = RangesKt___RangesKt.step(RangesKt___RangesKt.until(i3, width), i2);
                int first2 = intProgressionStep2.getFirst();
                int last2 = intProgressionStep2.getLast();
                int step2 = intProgressionStep2.getStep();
                if (step2 <= 0 ? !(step2 >= 0 || last2 > first2) : first2 <= last2) {
                    while (true) {
                        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, first2, first));
                        canvas.drawRect(first2, first, first2 + i2, first + i2, paint);
                        if (first2 == last2) {
                            break;
                        }
                        first2 += step2;
                    }
                }
                if (first == last) {
                    break;
                }
                first += step;
                i3 = 0;
            }
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
