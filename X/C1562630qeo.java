package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.os.LocaleList;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qeo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562630qeo {
    public static int LIZ;
    public static int LIZIZ;
    public static int LIZJ;

    public static String LIZ() {
        Locale locale;
        if (Build.VERSION.SDK_INT >= 24) {
            locale = LocaleList.getDefault().get(0);
            Intrinsics.checkExpressionValueIsNotNull(locale, "LocaleList.getDefault()[0]");
        } else {
            locale = Locale.getDefault();
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(locale.getLanguage());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(locale.getCountry());
        return StringBuilderCache.release(sb);
    }

    public static int LJ(Context context) {
        int dimensionPixelSize;
        int i = LIZJ;
        if (i > 0) {
            return i;
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier <= 0 || (dimensionPixelSize = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier)) == 0) {
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            dimensionPixelSize = (int) ((resources.getDisplayMetrics().density * 25.0f) + 0.5f);
        }
        LIZJ = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static int[] LIZJ(Context context) {
        if (context == null) {
            return new int[]{-1, -1};
        }
        try {
            Object systemService = context.getSystemService("window");
            if (systemService != null) {
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                Point point = new Point();
                if (defaultDisplay == null) {
                    return new int[]{-1, -1};
                }
                defaultDisplay.getRealSize(point);
                return new int[]{point.x, point.y};
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.hy.ut.dev9", "gscrsi", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            C595820NIj.LIZ(LogLevel.E, message, "DevicesUtil");
            return new int[]{-1, -1};
        }
    }

    public static int LJFF(Context context, double d) {
        Intrinsics.checkExpressionValueIsNotNull(context.getResources(), "context.resources");
        return (int) ((d / r1.getDisplayMetrics().density) + 0.5f);
    }

    public static int LIZIZ(Context context, boolean z) {
        int i;
        if (!z || LIZ == 0) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.hy.ut.dev9", "gscrhe", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (LIZJ(context)[1] > 0) {
                i = LIZJ(context)[1];
            } else {
                i = 0;
            }
            LIZ = i;
        }
        return LIZ;
    }

    public static int LIZLLL(Context context, boolean z) {
        if (!z || LIZIZ == 0) {
            int i = 0;
            try {
                if (LIZJ(context)[0] > 0) {
                    i = LIZJ(context)[0];
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.hy.ut.dev9", "gscrwid1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            LIZIZ = i;
        }
        return LIZIZ;
    }
}
