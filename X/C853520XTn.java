package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.FlymeOSStatusBarFontUtils;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853520XTn {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ() {
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        return resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "status_bar_height", "dimen", "android"));
    }

    @JvmStatic
    public static final int LIZLLL(Activity activity) {
        if (activity != null) {
            return ImmersionBar.getStatusBarHeight(activity);
        }
        return 0;
    }

    public static void LJFF(Window window) {
        if (window != null && Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
    }

    public static void LJIILJJIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        LJIILL(window);
    }

    public static void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTag("TAG_OFFSET");
        Object tag = view.getTag(-123);
        if (tag != null && ((Boolean) tag).booleanValue()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + LIZJ(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        view.setTag(-123, Boolean.TRUE);
    }

    public static boolean LJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) & 8192) != 0) {
            return true;
        }
        return false;
    }

    public static void LJIILIIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag(-123);
        if (tag != null && ((Boolean) tag).booleanValue()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin - LIZJ(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            view.setTag(-123, Boolean.FALSE);
        }
    }

    public static void LJIILL(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | OpenOptimizeTakePhotoMaxH.OPTION_H);
        window.setStatusBarColor(0);
    }

    public static void LJIIIIZZ(Window window, int i) {
        Intrinsics.checkNotNullParameter(window, "window");
        LJIILL(window);
        LIZIZ(window, i);
    }

    public static void LJII(int i, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIILJJIL(activity);
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        LIZIZ(window, i);
    }

    public static void LJIIIZ(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        LJIIJ(window, z);
    }

    public static void LJIIJ(Window window, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(window, "window");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        if (z) {
            i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192;
        } else {
            i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i);
    }

    public static void LJIIJJI(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        LJIIL(window, z);
    }

    public static View LIZIZ(Window window, int i) {
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.content);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        View viewFindViewWithTag = viewGroup.findViewWithTag("TAG_STATUS_BAR");
        if (viewFindViewWithTag != null) {
            if (viewFindViewWithTag.getVisibility() == 8) {
                viewFindViewWithTag.setVisibility(0);
            }
            viewFindViewWithTag.setBackgroundColor(i);
            return viewFindViewWithTag;
        }
        Context context = window.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View view = new View(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, LIZJ()));
        view.setBackgroundColor(i);
        view.setTag("TAG_STATUS_BAR");
        viewGroup.addView(view);
        return view;
    }

    public static void LJI(boolean z, Window window) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        int i;
        try {
            Class<?> cls = window.getClass();
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.MiuiWindowManager$LayoutParams");
            int i2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("setExtraFlags", cls2, cls2);
            Object[] objArr = new Object[2];
            if (z) {
                i = i2;
            } else {
                i = 0;
            }
            objArr[0] = Integer.valueOf(i);
            objArr[1] = Integer.valueOf(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, window, objArr);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.ui.sta71", "semiustabardarmod1", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.ah.uti.ui.sta71", "semiustabardarmod1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
        } catch (IllegalArgumentException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.ah.uti.ui.sta71", "semiustabardarmod1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        } catch (NoSuchFieldException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.u.ah.uti.ui.sta71", "semiustabardarmod1", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
        } catch (NoSuchMethodError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ie.u.ah.uti.ui.sta71", "semiustabardarmod1", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
        } catch (SecurityException e6) {
            CatcherTrace.reportThrowable(e6, "c.b.ie.u.ah.uti.ui.sta71", "semiustabardarmod1", "java/lang/SecurityException", ProfileManager.VERSION);
        } catch (InvocationTargetException e7) {
            CatcherTrace.reportThrowable(e7, "c.b.ie.u.ah.uti.ui.sta71", "semiustabardarmod1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
        }
    }

    public static void LJIIL(Window window, boolean z) {
        Intrinsics.checkNotNullParameter(window, "window");
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewFindViewWithTag = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findViewWithTag("TAG_STATUS_BAR");
            if (viewFindViewWithTag != null) {
                viewFindViewWithTag.setVisibility(0);
            }
            View viewFindViewWithTag2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).findViewWithTag("TAG_OFFSET");
            if (viewFindViewWithTag2 != null) {
                LIZ(viewFindViewWithTag2);
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewFindViewWithTag3 = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.findViewWithTag("TAG_STATUS_BAR");
        if (viewFindViewWithTag3 != null) {
            viewFindViewWithTag3.setVisibility(8);
        }
        View viewFindViewWithTag4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).findViewWithTag("TAG_OFFSET");
        if (viewFindViewWithTag4 == null) {
            return;
        }
        LJIILIIL(viewFindViewWithTag4);
    }

    public static void LJIILLIIL(Activity activity, Window window, boolean z) {
        if (activity != null && window != null) {
            try {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                if (!z) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                if (RomUtils.isMIUI6Later()) {
                    LJI(z, window);
                }
                if (RomUtils.isFlymeOS4Later()) {
                    FlymeOSStatusBarFontUtils.setStatusBarDarkIcon(activity, z);
                }
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.ui.sta71", "trsestabar", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
        }
    }
}
