package X;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.FlymeOSStatusBarFontUtils;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.NavigationBarColorCaller;
import com.ss.android.ugc.aweme.utils.NavigationBarUtil;
import com.ss.android.ugc.aweme.utils.StatusBarColorCaller;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853480XTj {
    public static volatile NavigationBarColorCaller LIZ;
    public static volatile StatusBarColorCaller LIZIZ;

    public static void LIZJ(Activity activity, final boolean z, final StatusBarColorCaller callerId) {
        boolean z2;
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        if (activity == null) {
            return;
        }
        LIZIZ = callerId;
        final String simpleName = activity.getClass().getSimpleName();
        Task.callInBackground(new Callable() { // from class: X.0XTh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setStatusBar from ");
                sb.append(callerId);
                sb.append(", activity:");
                sb.append(simpleName);
                sb.append(", useDarkMode:");
                sb.append(z);
                ALog.i("SysColorUtils", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        });
        Window window = activity.getWindow();
        if (window != null) {
            try {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 8192) != 8192) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2 != z) {
                    ALog.i("SysColorUtils", "trySetStatusBar text useDarkMode = " + z + '.');
                }
                if (z) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                if (OSUtils.isMIUI6Later()) {
                    DeviceUtils.setMiuiStatusBarDarkMode(z, window);
                }
                if (OSUtils.isFlymeOS4Later()) {
                    FlymeOSStatusBarFontUtils.setStatusBarDarkIcon(activity, z);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.SysColorUtils", "trySetStatusBarInner", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZ(Activity activity, final int i, final NavigationBarColorCaller callerId, final boolean z, final Boolean bool) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        if (activity == null) {
            return;
        }
        LIZ = callerId;
        final String simpleName = activity.getClass().getSimpleName();
        Task.callInBackground(new Callable() { // from class: X.0XTi
            @Override // java.util.concurrent.Callable
            public final Object call() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setNavigationBarColor from ");
                sb.append(callerId);
                sb.append(", activity:");
                sb.append(simpleName);
                sb.append(", navigationBarColor:");
                sb.append(i);
                sb.append(", needResetLightFlag:");
                sb.append(z);
                sb.append(", isLight:");
                sb.append(bool);
                ALog.i("SysColorUtils", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        });
        if (!z) {
            Window window = activity.getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
                return;
            }
            return;
        }
        NavigationBarUtil.setNavigationBarColor(activity, i, bool);
    }
}
