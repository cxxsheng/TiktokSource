package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0uwG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727210uwG {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(Context context) {
        Activity activity;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            LIZJ(context, activity.getWindow());
        }
    }

    @JvmStatic
    public static final void LIZ(Context context, Window window) {
        if (context != null && window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, 0);
            if (Build.VERSION.SDK_INT >= 26) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)));
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(Context context, Window window) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        if (context != null && window != null) {
            String str = C1720520ulT.LIZ;
            if (C1720520ulT.LIZJ) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = C1720520ulT.LIZLLL;
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.BGPrimary);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            if (Build.VERSION.SDK_INT >= 26 && !PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | 16);
            }
        }
    }
}
