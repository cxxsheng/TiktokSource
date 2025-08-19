package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.05l3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1486205l3 {
    @JvmStatic
    public static final void LIZ(Context context) {
        Activity activity;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            Window window = activity.getWindow();
            if (context != null && window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.BGPrimary));
                if (Build.VERSION.SDK_INT >= 26 && !TiktokSkinHelper.isNightMode()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | 16);
                }
            }
        }
    }
}
