package X;

import Y.AOSubscribeS0S0600003_13;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0M4O, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M4O {
    public static int LIZ = -1;

    public static Bitmap LIZ(float f, float f2, float f3, Context context, Bitmap bitmap) {
        boolean z;
        boolean z2;
        int i;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        float f4;
        float f5;
        if (!bitmap.isRecycled()) {
            float f6 = 0.0f;
            if (f == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (f2 == 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    float f7 = 4 * f * f2;
                    try {
                        i = LIZ;
                        if (i == -1) {
                            Point point = new Point();
                            Object systemService = context.getSystemService("window");
                            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                            ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
                            i = point.y * point.x * 6;
                            LIZ = i;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.uti.pub23", "gmaxbitsi", "java/lang/Exception", ProfileManager.VERSION);
                        i = UserPublishActiveness.INVALID_VALUE;
                    }
                    try {
                        if (f7 > i) {
                            int iSqrt = ((int) Math.sqrt(i / 4.0d)) - 1;
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iSqrt, iSqrt, Bitmap.Config.ARGB_8888);
                        } else {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) f, (int) f2, Bitmap.Config.ARGB_8888);
                        }
                        Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        Matrix matrix = new Matrix();
                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        Paint paint = new Paint(3);
                        float width = bitmap.getWidth();
                        float height = bitmap.getHeight();
                        if (width * f2 > f * height) {
                            f4 = f2 / height;
                            f5 = (f - (width * f4)) * 0.5f;
                        } else {
                            float f8 = f / width;
                            f6 = (f2 - (height * f8)) * 0.5f;
                            f4 = f8;
                            f5 = 0.0f;
                        }
                        matrix.setScale(f4, f4);
                        matrix.postTranslate(MathKt__MathJVMKt.roundToInt(f5), MathKt__MathJVMKt.roundToInt(f6));
                        RectF rectF = new RectF(new Rect(0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()));
                        canvas.drawColor(0);
                        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                        canvas.drawRoundRect(rectF, f3, f3, paint);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        canvas.drawBitmap(bitmap, matrix, paint);
                        bitmap.recycle();
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.w.uti.pub23", "cli1rou2bittfitwid", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("clipRoundBitmapToFitWidget() err, ");
                        sb.append(th.getMessage());
                        ALog.i("PublishGuideWidgetUtils", StringBuilderCache.release(sb));
                    }
                }
            }
        }
        return bitmap;
    }

    public static Observable LIZIZ(float f, float f2, float f3, Context context, Bitmap.Config bitmapConfig, Bitmap bitmap, BlurOptions blurOptions, C2226908hE c2226908hE, Boolean bool) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "default");
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        Observable observableCreate = Observable.create(new AOSubscribeS0S0600003_13(f, f2, f3, context, bitmapConfig, bitmap, blurOptions, c2226908hE, bool, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }
}
