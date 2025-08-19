package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;

/* renamed from: X.0WPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826900WPd {
    public static int LJII() {
        return LJ().heightPixels;
    }

    public static int LJIIIIZZ() {
        return LJ().widthPixels;
    }

    public static Context LIZLLL() {
        return HostProxy.getHostService().getHostContext().getAppContext();
    }

    public static Resources LJI() {
        Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL == null) {
            return null;
        }
        return contextLIZLLL.getResources();
    }

    public static DisplayMetrics LJ() {
        if (LIZLLL() == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        return LIZLLL().getApplicationContext().getResources().getDisplayMetrics();
    }

    public static final int LJIIIZ() {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(LIZLLL().getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return LIZLLL().getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public static float LIZ(float f) {
        return TypedValue.applyDimension(1, f, LJ());
    }

    public static int LIZIZ(float f) {
        return (int) ((f * LJ().density) + 0.5f);
    }

    public static String LJIIJ(int i) {
        Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL == null) {
            return null;
        }
        return contextLIZLLL.getString(i);
    }

    public static float LJIIL(int i) {
        return i / LJ().density;
    }

    public static int LIZJ(int i) {
        Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL != null && contextLIZLLL.getResources() != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(contextLIZLLL.getResources(), i);
        }
        return 0;
    }

    public static Drawable LJFF(int i) {
        Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL != null && contextLIZLLL.getResources() != null) {
            return contextLIZLLL.getResources().getDrawable(i);
        }
        return null;
    }

    public static String LJIIJJI(int i, Object... objArr) {
        Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL == null) {
            return null;
        }
        return contextLIZLLL.getString(i, objArr);
    }
}
