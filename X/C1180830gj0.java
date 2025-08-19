package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180830gj0 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String str) {
        if (str != null && str.equals("c_slide_filter")) {
            return true;
        }
        return false;
    }

    public static Bitmap LIZJ(Context context, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            int screenWidth = UIUtils.getScreenWidth(context);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float f = screenWidth / width;
            Matrix matrix = new Matrix();
            matrix.postScale(f, f);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("screenWidth ");
            sb.append(screenWidth);
            sb.append(" originbitmap ");
            sb.append(width);
            sb.append(' ');
            sb.append(height);
            sb.append(" processedBitmap ");
            sb.append(Integer.valueOf(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth()));
            sb.append(' ');
            sb.append(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
            Log.d("tabFilter_Skeleton", StringBuilderCache.release(sb));
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.goo3.goo16", "processBitmapSize", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static int LIZ(int i, Context context, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (num != null) {
                return C1184560gp1.LIZIZ(context, i, num.intValue(), false);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.goo3.goo16", "gcol", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }
}
