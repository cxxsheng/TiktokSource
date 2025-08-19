package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.qrcode.monitor.QRCodeLog;
import com.ss.android.ugc.aweme.qrcode.view.ScanTabLayout;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WdI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831770WdI {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(Context context) throws Resources.NotFoundException {
        int dimensionPixelSize;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Resources resources = context.getApplicationContext().getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            dimensionPixelSize = resources.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android"));
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ut.qrc3", "gscrtru3he", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            QRCodeLog.e("resource not found");
            dimensionPixelSize = 0;
        }
        return UIUtils.getScreenHeight(context) + UIUtils.getStatusBarHeight(context) + dimensionPixelSize;
    }

    public static Bitmap LIZ(Context context) throws Resources.NotFoundException {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        float height;
        if (context == null) {
            return null;
        }
        Drawable drawable = context.getResources().getDrawable(R.drawable.__res_0x7f0851ed);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        int height2 = 0;
        Bitmap bitmapLIZJ = LIZJ(context, (GradientDrawable) drawable, 0);
        if (bitmapLIZJ != null) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZJ, 0, 0, UIUtils.getScreenWidth(context), (int) FunctoolsKt.LIZJ(130), null, false);
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        }
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.__res_0x7f0851ec);
        Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) drawable2;
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        Bitmap bitmapLIZJ2 = LIZJ(context, gradientDrawable, 2);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
            int height3 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
            if (bitmapLIZJ2 != null) {
                height2 = bitmapLIZJ2.getHeight();
            }
            height2 += height3;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(UIUtils.getScreenWidth(context), height2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
            canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0.0f, 0.0f, (Paint) null);
        }
        if (bitmapLIZJ2 != null) {
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
            } else {
                height = 0.0f;
            }
            canvas.drawBitmap(bitmapLIZJ2, 0.0f, height, (Paint) null);
        }
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
        }
        if (bitmapLIZJ2 != null) {
            bitmapLIZJ2.recycle();
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
    }

    public static void LJI(Context context, ScanTabLayout scanTabLayout) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (context == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = null;
        if (scanTabLayout != null) {
            layoutParams = scanTabLayout.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.width = -2;
        }
        if (scanTabLayout != null) {
            scanTabLayout.requestLayout();
        }
    }

    public static void LJFF(Context context, ScanTabLayout scanTabLayout) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (context == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = null;
        if (scanTabLayout != null) {
            layoutParams = scanTabLayout.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.width = (int) FunctoolsKt.LIZJ(1);
        }
        if (scanTabLayout != null) {
            scanTabLayout.requestLayout();
        }
    }

    public static void LJ(Context context, int i, ScanTabLayout scanTabLayout) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (context == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = null;
        if (scanTabLayout != null) {
            layoutParams = scanTabLayout.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = i;
        }
        if (scanTabLayout != null) {
            scanTabLayout.requestLayout();
        }
    }

    public static Bitmap LIZJ(Context context, GradientDrawable drawable, int i) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (context == null) {
            return null;
        }
        if (i == 0) {
            i = LivePhotoEditExperiments.DEFAULT;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(UIUtils.getScreenWidth(context), (int) UIUtils.dip2Px(context, i), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static void LIZLLL(Context context, View view, float f) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (context == null) {
            return;
        }
        float fLIZIZ = ((LIZIZ(context) - UIUtils.dip2Px(context, 565.0f)) * 0.45f) + f;
        if (fLIZIZ > 0.0f) {
            ViewGroup.LayoutParams layoutParams = null;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = (int) fLIZIZ;
            }
            if (view != null) {
                view.requestLayout();
            }
        }
    }
}
