package X;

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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0IJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468740IJp {
    public static int LIZ = -1;

    public static Bitmap LIZ(Context context, Bitmap input, int i) {
        float fLIZJ;
        float fLIZJ2;
        float fLIZJ3;
        boolean z;
        boolean z2;
        int i2;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            fLIZJ = FunctoolsKt.LIZJ(150);
                        } else {
                            fLIZJ = FunctoolsKt.LIZJ(150);
                        }
                    } else {
                        fLIZJ = FunctoolsKt.LIZJ(92);
                    }
                } else {
                    fLIZJ = FunctoolsKt.LIZJ(139);
                }
            } else {
                fLIZJ = FunctoolsKt.LIZJ(126);
            }
        } else {
            fLIZJ = FunctoolsKt.LIZJ(150);
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    if (i != 5) {
                        fLIZJ2 = FunctoolsKt.LIZJ(150);
                    } else {
                        fLIZJ2 = FunctoolsKt.LIZJ(67);
                    }
                } else {
                    fLIZJ2 = FunctoolsKt.LIZJ(106);
                }
            } else {
                fLIZJ2 = FunctoolsKt.LIZJ(126);
            }
        } else {
            fLIZJ2 = FunctoolsKt.LIZJ(150);
        }
        if (i != 1 && i != 5) {
            fLIZJ3 = FunctoolsKt.LIZJ(12);
        } else {
            fLIZJ3 = FunctoolsKt.LIZJ(24);
        }
        if (!input.isRecycled()) {
            float f3 = 0.0f;
            if (fLIZJ == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (fLIZJ2 == 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    float f4 = fLIZJ * fLIZJ2 * 4;
                    try {
                        i2 = LIZ;
                        if (i2 == -1) {
                            Point point = new Point();
                            Object systemService = context.getSystemService("window");
                            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                            ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
                            i2 = point.x * 6 * point.y;
                            LIZ = i2;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.w.liv381", "gmaxbitsi", "java/lang/Exception", ProfileManager.VERSION);
                        i2 = UserPublishActiveness.INVALID_VALUE;
                    }
                    if (f4 > i2) {
                        int iSqrt = ((int) Math.sqrt(i2 / 4.0d)) - 1;
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iSqrt, iSqrt, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    } else {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) fLIZJ, (int) fLIZJ2, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    }
                    Matrix matrix = new Matrix();
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    Paint paint = new Paint(3);
                    float width = input.getWidth();
                    float height = input.getHeight();
                    if (width * fLIZJ2 > fLIZJ * height) {
                        f2 = fLIZJ2 / height;
                        f = 0.0f;
                        f3 = (fLIZJ - (width * f2)) * 0.5f;
                    } else {
                        float f5 = fLIZJ / width;
                        f = (fLIZJ2 - (height * f5)) * 0.5f;
                        f2 = f5;
                    }
                    matrix.setScale(f2, f2);
                    matrix.postTranslate(MathKt__MathJVMKt.roundToInt(f3), MathKt__MathJVMKt.roundToInt(f));
                    RectF rectF = new RectF(new Rect(0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()));
                    canvas.drawColor(0);
                    paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                    canvas.drawRoundRect(rectF, fLIZJ3, fLIZJ3, paint);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                    canvas.drawBitmap(input, matrix, paint);
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                }
            }
        }
        return input;
    }
}
