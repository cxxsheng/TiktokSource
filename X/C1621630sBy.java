package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0sBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621630sBy {
    public static boolean LIZ = false;
    public static int LIZIZ = -1;
    public static int LIZJ = -1;

    public static float LJIJJ() {
        return LJIIJ().density;
    }

    public static int LJIJJLI() {
        return LJIIJ().densityDpi;
    }

    public static int LJIL() {
        return LJIIJ().heightPixels;
    }

    public static int LJJI() {
        return LJIIJ().widthPixels;
    }

    public static Resources LJIJI() {
        Context contextLJI = LJI();
        if (contextLJI == null) {
            return null;
        }
        return contextLJI.getResources();
    }

    public static int LJJ() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
    }

    public static int LJJIFFI() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels;
    }

    public static String[] LJJIIJZLJL() {
        return LJI().getResources().getStringArray(R.array.__res_0x7f030067);
    }

    public static Context LJI() {
        InterfaceC289920BHv interfaceC289920BHvLJ = C936980aNh.LJ();
        if (interfaceC289920BHvLJ != null) {
            return interfaceC289920BHvLJ.getContext();
        }
        if (LIZ) {
            return C442650HHg.LIZ();
        }
        return null;
    }

    public static DisplayMetrics LJIIJ() {
        if (LJI() == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        return LJI().getApplicationContext().getResources().getDisplayMetrics();
    }

    public static boolean LJJIIZI() {
        if (LJIJI() == null || LJIJI().getConfiguration().orientation == 1) {
            return true;
        }
        return false;
    }

    public static int LJIIL() throws Resources.NotFoundException {
        int i = LIZIZ;
        if (i != -1) {
            return i;
        }
        Resources resourcesLJIJI = LJIJI();
        if (resourcesLJIJI != null) {
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesLJIJI, "navigation_bar_height", "dimen", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                int dimensionPixelSize = resourcesLJIJI.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                LIZIZ = dimensionPixelSize;
                return dimensionPixelSize;
            }
            LIZIZ = 0;
            return 0;
        }
        LIZIZ = 0;
        return 0;
    }

    public static int LJIILLIIL() {
        if (LJJIIZI()) {
            return Math.max(LJIIJ().heightPixels, LJIIJ().widthPixels);
        }
        return Math.min(LJIIJ().heightPixels, LJIIJ().widthPixels);
    }

    public static int LJIJ() {
        if (LJJIIZI()) {
            return Math.min(LJIIJ().heightPixels, LJIIJ().widthPixels);
        }
        return Math.max(LJIIJ().heightPixels, LJIIJ().widthPixels);
    }

    public static final int LJJII() throws Resources.NotFoundException {
        int dimensionPixelSize;
        int i = LIZJ;
        if (i != -1) {
            return i;
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(LJI().getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = LJI().getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        LIZJ = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static float LJJIIZ() {
        Configuration configuration = LJI().getResources().getConfiguration();
        DisplayMetrics displayMetrics = LJI().getResources().getDisplayMetrics();
        float f = configuration.fontScale;
        float f2 = displayMetrics.density;
        if (f <= 1.0f) {
            return f2;
        }
        if (f < 1.3f) {
            return f2 * 1.15f;
        }
        return f2 * 1.3f;
    }

    public static int LJIIZILJ(Activity activity) {
        return LJIILL(activity).heightPixels;
    }

    public static float LIZIZ(float f) {
        return TypedValue.applyDimension(1, f, LJIIJ());
    }

    public static int LIZJ(float f) {
        return (int) ((f * LJIIJ().density) + 0.5f);
    }

    public static String LJJIII(int i) {
        Context contextLJI = LJI();
        if (contextLJI == null) {
            return null;
        }
        return contextLJI.getString(i);
    }

    public static float LJJIJ(int i) {
        return i / LJIIJ().density;
    }

    public static float LJJIJIIJIL(float f) {
        return TypedValue.applyDimension(2, f, LJIIJ());
    }

    public static int LJ(int i) {
        Context contextLJI = LJI();
        if (contextLJI != null && contextLJI.getResources() != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(contextLJI.getResources(), i);
        }
        return 0;
    }

    public static int LJIIIIZZ(int i) {
        Context contextLJI = LJI();
        if (contextLJI != null && contextLJI.getResources() != null) {
            return (int) contextLJI.getResources().getDimension(i);
        }
        return 0;
    }

    public static int LJIIIZ(int i) {
        Context contextLJI = LJI();
        if (contextLJI != null && contextLJI.getResources() != null) {
            return contextLJI.getResources().getDimensionPixelSize(i);
        }
        return 0;
    }

    public static Drawable LJIIJJI(int i) {
        Context contextLJI = LJI();
        if (contextLJI != null && contextLJI.getResources() != null) {
            return contextLJI.getResources().getDrawable(i);
        }
        return null;
    }

    public static Bitmap LIZLLL(int i) {
        Drawable drawableLJIIJJI = LJIIJJI(i);
        if (drawableLJIIJJI instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawableLJIIJJI).getBitmap();
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawableLJIIJJI.getIntrinsicWidth(), drawableLJIIJJI.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        drawableLJIIJJI.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableLJIIJJI.draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static DisplayMetrics LJIILL(Context context) {
        WindowManager windowManager;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (context instanceof Activity) {
            windowManager = ((Activity) context).getWindowManager();
        } else {
            windowManager = (WindowManager) context.getSystemService("window");
        }
        if (windowManager == null) {
            return displayMetrics;
        }
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics;
    }

    public static boolean LIZ(Context context) throws Resources.NotFoundException {
        boolean z;
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "config_showNavigationBar", "bool", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            z = resources.getBoolean(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            z = false;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            String str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"qemu.hw.mainkeys"});
            if (ProfileManager.VERSION.equals(str)) {
                return false;
            }
            if (!"0".equals(str)) {
                return z;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.res9", "chdevhanavbar", "java/lang/Exception", ProfileManager.VERSION);
            return z;
        }
    }

    public static Bitmap LJII(Bitmap bitmap) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth() / 2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static void LJJIJIIJI(View view, Drawable drawable) {
        if (view == null) {
            return;
        }
        view.setBackground(drawable);
    }

    public static String LJJIIJ(int i, Object... objArr) {
        Context contextLJI = LJI();
        if (contextLJI == null) {
            return null;
        }
        return contextLJI.getString(i, objArr);
    }

    public static String LJIILIIL(int i, int i2) {
        Context contextLJI = LJI();
        if (contextLJI == null) {
            return null;
        }
        return contextLJI.getResources().getQuantityString(i, i2);
    }

    public static int LJFF(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            if (!str.startsWith("#")) {
                str = "#".concat(str);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.res9", "gcol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return i;
        }
    }

    public static String LJIILJJIL(int i, int i2, Object... objArr) {
        Context contextLJI = LJI();
        if (contextLJI == null) {
            return null;
        }
        return contextLJI.getResources().getQuantityString(i, i2, objArr);
    }
}
