package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0D1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336620D1l {
    public static int LJFF;
    public final Context LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public Bitmap LIZLLL;
    public final Lazy LJ;

    public C336620D1l(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = 12.5f;
        this.LIZJ = 8.0f;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 426));
    }

    public final Bitmap LIZ(Bitmap bitmapToBlur, int i, int i2, float f, Integer num, C334350Cww c334350Cww) {
        Intrinsics.checkNotNullParameter(bitmapToBlur, "bitmapToBlur");
        try {
            Bitmap bitmapLIZJ = LIZJ(bitmapToBlur, i, i2, f, num, c334350Cww);
            ((InterfaceC336630D1m) this.LJ.getValue()).LIZIZ(bitmapLIZJ, bitmapLIZJ);
            ((InterfaceC336630D1m) this.LJ.getValue()).release();
            this.LIZLLL = bitmapLIZJ;
            return bitmapLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.blu2.blu6", "blu", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            Bitmap bitmap = this.LIZLLL;
            if (bitmap != null) {
                bitmap.recycle();
                this.LIZLLL = null;
            }
            ((InterfaceC336630D1m) this.LJ.getValue()).release();
            return null;
        }
    }

    public final Bitmap LIZJ(Bitmap bitmap, int i, int i2, float f, Integer num, C334350Cww c334350Cww) {
        boolean z;
        float fFloatValue;
        Float fValueOf = Float.valueOf(this.LIZJ);
        if (fValueOf.floatValue() > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 4.0f;
        }
        float f2 = this.LIZIZ;
        if (f2 > 25.0f) {
            f2 = 25.0f;
        }
        if (fFloatValue != 0.0f) {
            i = RangesKt___RangesKt.coerceAtLeast(1, (int) (i / fFloatValue));
        }
        if (fFloatValue != 0.0f) {
            i2 = RangesKt___RangesKt.coerceAtLeast(1, (int) (i2 / fFloatValue));
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        if (f < 1.0f && f > 0.0f) {
            float f3 = 1 - f;
            float f4 = 2;
            rect.inset((int) ((bitmap.getWidth() * f3) / f4), (int) ((bitmap.getHeight() * f3) / f4));
        } else if (c334350Cww != null) {
            rect.left += c334350Cww.LIZ;
            rect.top += c334350Cww.LIZIZ;
            rect.right -= c334350Cww.LIZJ;
            rect.bottom -= c334350Cww.LIZLLL;
        }
        canvas.drawBitmap(bitmap, rect, new Rect(0, 0, i, i2), (Paint) null);
        if (num != null) {
            canvas.drawColor(num.intValue());
        }
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "apply(...)");
        ((InterfaceC336630D1m) this.LJ.getValue()).LIZ(this.LIZ, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, f2);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
