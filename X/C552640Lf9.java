package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMFriendsWidgetProviderCompanion;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Lf9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552640Lf9 {
    public static final int LIZ = UnitUtils.dp2px(6.0d);

    public static Bitmap LIZ(int i) {
        Integer numValueOf = Integer.valueOf(i);
        int iIntValue = ((Number) IMFriendsWidgetProviderCompanion.LIZ.getValue()).intValue();
        float fFloatValue = ((Number) IMFriendsWidgetProviderCompanion.LIZIZ.getValue()).floatValue();
        if (numValueOf != null && iIntValue > 0) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iIntValue, iIntValue, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Paint paint = new Paint();
            paint.setColor(numValueOf.intValue());
            float f = iIntValue;
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, f, f), fFloatValue, fFloatValue, paint);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBgBitmap failed, ");
        sb.append(iIntValue);
        IMLog.e("WidgetUtils", StringBuilderCache.release(sb));
        return null;
    }

    public static Bitmap LIZIZ(Bitmap bitmap) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        int i;
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (!bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width == height) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, width, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                i3 = width;
                i2 = height;
                i = 0;
                i4 = 0;
            } else if (width > height) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(height, height, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                i4 = (width - height) >> 1;
                i3 = width - i4;
                i2 = height;
                i = 0;
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, width, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                i = (height - width) >> 1;
                i2 = height - i;
                i3 = width;
                i4 = 0;
            }
            int iMin = Math.min(width, height);
            float f = iMin / 2.0f;
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Paint paint = new Paint(3);
            canvas.drawColor(0);
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            Rect rect = new Rect(i4, i, i3, i2);
            float f2 = iMin;
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, f2, f2), f, f, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap, rect, new Rect(0, 0, iMin, iMin), paint);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return null;
    }

    public static Bitmap LJ(Bitmap bitmap) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        float fIntValue = ((Number) IMFriendsWidgetProviderCompanion.LIZ.getValue()).intValue();
        float fFloatValue = ((Number) IMFriendsWidgetProviderCompanion.LIZIZ.getValue()).floatValue();
        if (!bitmap.isRecycled()) {
            float f3 = 0.0f;
            if (fIntValue > 0.0f) {
                int i = (int) fIntValue;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Matrix matrix = new Matrix();
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                Paint paint = new Paint(3);
                float width = bitmap.getWidth();
                float height = bitmap.getHeight();
                if (width > height) {
                    f = fIntValue / height;
                    f3 = (fIntValue - (width * f)) * 0.5f;
                    f2 = 0.0f;
                } else {
                    f = fIntValue / width;
                    f2 = (fIntValue - (height * f)) * 0.5f;
                }
                matrix.setScale(f, f);
                matrix.postTranslate(MathKt__MathJVMKt.roundToInt(f3), MathKt__MathJVMKt.roundToInt(f2));
                RectF rectF = new RectF(new Rect(0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()));
                canvas.drawColor(0);
                paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                canvas.drawRoundRect(rectF, fFloatValue, fFloatValue, paint);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                canvas.drawBitmap(bitmap, matrix, paint);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
            return null;
        }
        return null;
    }

    public static Integer LJFF(Bitmap bitmap) {
        Rect rect;
        if (bitmap == null) {
            IMLog.e("WidgetUtils", "parseBgColor bitmap = null");
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (height > 0) {
            rect = new Rect(0, 0, width, height);
        } else {
            rect = null;
        }
        Integer numLJIIIZ = PlatformAbility.LIZIZ.getFamiliar().LJIIIZ(bitmap, rect, true);
        if (numLJIIIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parseBitmapColor failed ");
            sb.append(width);
            sb.append(", ");
            sb.append(height);
            IMLog.e("WidgetUtils", StringBuilderCache.release(sb));
            return null;
        }
        float[] fArr = new float[3];
        Color.colorToHSV(numLJIIIZ.intValue(), fArr);
        if (fArr[2] > 0.8d || fArr[1] <= 0.0f) {
            float f = fArr[1];
            if (f == 0.0f) {
                fArr[2] = 0.5f;
            } else if (f > 0.0f) {
                fArr[1] = f + 0.3f;
                fArr[2] = 0.8f;
            }
        }
        fArr[1] = Math.min(fArr[1], 0.6f);
        fArr[2] = Math.min(fArr[2], 0.4f);
        return Integer.valueOf(Color.HSVToColor(fArr));
    }

    public static Bitmap LIZJ(int i, String str) {
        boolean z;
        Integer numLJ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null && (numLJ = C0FXG.LJ(strRelease)) != null) {
                return LIZLLL(Integer.valueOf(numLJ.intValue()), i, ((Number) IMFriendsWidgetProviderCompanion.LJ.getValue()).intValue(), ((Number) IMFriendsWidgetProviderCompanion.LJFF.getValue()).floatValue());
            }
        }
        return null;
    }

    @JvmStatic
    public static final Bitmap LIZLLL(Integer num, int i, int i2, float f) {
        if (num != null && i > 0 && i2 > 0) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Paint paint = new Paint();
            paint.setColor(num.intValue());
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, i, i2), f, f, paint);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBgBitmap failed, ");
        sb.append(i);
        IMLog.e("WidgetUtils", StringBuilderCache.release(sb));
        return null;
    }
}
