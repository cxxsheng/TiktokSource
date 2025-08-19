package com.bytedance.android.live.revenue.common;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RevBitmapTranslateUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CenterType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CenterType[] $VALUES;
        public static final CenterType HORIZONTAL;
        public static final CenterType VERTICAL;

        public static EnumEntries<CenterType> getEntries() {
            return $ENTRIES;
        }

        public static CenterType[] values() {
            return (CenterType[]) $VALUES.clone();
        }

        static {
            CenterType centerType = new CenterType("VERTICAL", 0);
            VERTICAL = centerType;
            CenterType centerType2 = new CenterType("HORIZONTAL", 1);
            HORIZONTAL = centerType2;
            CenterType[] centerTypeArr = {centerType, centerType2};
            $VALUES = centerTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(centerTypeArr);
        }

        public static CenterType valueOf(String str) {
            return (CenterType) Enum.valueOf(CenterType.class, str);
        }

        public CenterType(String str, int i) {
        }
    }

    public static Bitmap LIZ(Bitmap bitmap) {
        try {
            Intrinsics.checkNotNull(bitmap);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap);
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.com.rev5", "cbitsaf1", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            return null;
        }
    }

    public static Bitmap LIZIZ(Bitmap bitmap) {
        CenterType centerType;
        Rect rect;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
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
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.com.rev5", "gcerou2bit", "java/lang/Exception", ProfileManager.VERSION);
            return bitmap;
        } catch (OutOfMemoryError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rev1.com.rev5", "gcerou2bit", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            return null;
        }
    }
}
