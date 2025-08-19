package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.12dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19843412dh {
    public static boolean LJFF = true;
    public final Activity LIZ;
    public int LIZIZ;
    public View LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final void LIZJ() {
        if (LJFF) {
            int i = this.LIZIZ;
            this.LIZIZ = i;
            this.LIZ.getWindow().setStatusBarColor(i);
            LIZIZ(this.LIZ.getWindow(), this.LIZLLL);
            if (this.LJ) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getWindow()), 1024);
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(this.LIZ.getWindow(), Integer.MIN_VALUE);
    }

    public C19843412dh(Activity activity, C19843512di c19843512di) {
        this.LIZ = activity;
        this.LIZIZ = c19843512di.LIZ;
        this.LJ = c19843512di.LIZIZ;
        this.LIZLLL = c19843512di.LIZJ;
        if (c19843512di.LIZLLL) {
            LJFF = true;
        }
    }

    public static int LIZ(Context context, boolean z) {
        int dimension;
        int iLIZ;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            if (z) {
                dimension = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                iLIZ = (int) C1156720g67.LIZ(context, 25.0f);
            } else {
                dimension = (int) (context.getResources().getDimension(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier) / context.getResources().getDisplayMetrics().density);
                iLIZ = 25;
            }
        } else {
            dimension = 0;
            if (z) {
                iLIZ = (int) C1156720g67.LIZ(context, 25.0f);
            } else {
                iLIZ = 25;
            }
        }
        if (dimension == 0) {
            return iLIZ;
        }
        return dimension;
    }

    public static void LIZIZ(Window window, boolean z) {
        int i;
        int i2;
        if (LJFF) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (z) {
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192;
            } else {
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i);
            if (C0HTS.LIZ()) {
                try {
                    Class<?> cls = window.getClass();
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.MiuiWindowManager$LayoutParams");
                    int i3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                    Class<?> cls2 = Integer.TYPE;
                    Method method = cls.getMethod("setExtraFlags", cls2, cls2);
                    Object[] objArr = new Object[2];
                    if (z) {
                        i2 = i3;
                    } else {
                        i2 = 0;
                    }
                    objArr[0] = Integer.valueOf(i2);
                    objArr[1] = Integer.valueOf(i3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, window, objArr);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ut.dev30", "semiustabardarmod1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }
}
