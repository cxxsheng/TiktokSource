package com.bytedance.android.livesdk.gift.effect.normal.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes14.dex */
public final class BitmapTranslateUtils {

    public enum CenterType {
        VERTICAL,
        HORIZONTAL
    }

    public static Bitmap LIZIZ(Bitmap bitmap) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap);
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.ef.nor.ut.bit4", "cbitsaf1", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            return null;
        }
    }

    public static Bitmap LIZLLL(View view) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        if (view.isDirty()) {
            view.postInvalidate();
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static Bitmap LJ(View view) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        view.draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static Bitmap LIZ(View view) {
        Bitmap bitmapLJ;
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        view.setDrawingCacheEnabled(true);
        try {
            bitmapLJ = view.getDrawingCache();
            if (bitmapLJ == null) {
                bitmapLJ = LJ(view);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.ef.nor.ut.bit4", "con1vtbit", "java/lang/Exception", ProfileManager.VERSION);
            bitmapLJ = LJ(view);
        }
        Bitmap bitmapCopy = bitmapLJ.copy(Bitmap.Config.ARGB_8888, true);
        view.destroyDrawingCache();
        view.setDrawingCacheEnabled(false);
        return bitmapCopy;
    }

    public static Bitmap LIZJ(Bitmap bitmap) {
        CenterType centerType;
        Rect rect;
        try {
            int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight()) / 2;
            Point point = new Point(bitmap.getWidth() / 2, bitmap.getHeight() / 2);
            if (bitmap.getWidth() > bitmap.getHeight()) {
                centerType = CenterType.HORIZONTAL;
            } else {
                centerType = CenterType.VERTICAL;
            }
            int i = iMin * 2;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Paint paint = new Paint();
            Rect rect2 = new Rect(0, 0, i, i);
            RectF rectF = new RectF(new Rect(0, 0, i, i));
            float fMin = Math.min(bitmap.getWidth(), bitmap.getHeight()) / 2;
            paint.setAntiAlias(true);
            canvas.drawARGB(0, 0, 0, 0);
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            if (centerType == CenterType.HORIZONTAL) {
                int i2 = point.x;
                rect = new Rect(i2 - iMin, 0, i2 + iMin, i);
            } else {
                int i3 = point.y;
                rect = new Rect(0, i3 - iMin, i, i3 + iMin);
            }
            canvas.drawBitmap(bitmap, rect, rect2, paint);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.ef.nor.ut.bit4", "gcerou2bit", "java/lang/Exception", ProfileManager.VERSION);
            return bitmap;
        } catch (OutOfMemoryError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.ef.nor.ut.bit4", "gcerou2bit", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            return null;
        }
    }
}
