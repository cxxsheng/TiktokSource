package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;

/* renamed from: X.1Dh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2266711Dh4 {
    public static void LIZ(Context context, boolean z, C2266651Dgy c2266651Dgy, View view) {
        if (view == null) {
            return;
        }
        if (z && !c2266651Dgy.LJIILJJIL && !c2266651Dgy.LJIILL) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.transparent));
        } else {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.ConstBGInverse));
        }
    }

    public static void LIZIZ(Context context, boolean z, C2266651Dgy c2266651Dgy, Window window) {
        boolean z2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        if (C912940Zkv.LIZJ() != null && C912940Zkv.LIZJ().getStatusBarAdapterHelper().LIZJ()) {
            C912940Zkv.LIZJ().getStatusBarAdapterHelper().LIZ();
            if (C2268051DjE.LIZ() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                if (z2) {
                    C071L c071l = C071K.LIZJ;
                    c071l.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
                    c071l.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                    window.setStatusBarColor(0);
                } else {
                    int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                    C071L c071l2 = C071K.LIZJ;
                    c071l2.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-1025));
                    c071l2.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                    window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
                }
                LIZ(context, z, c2266651Dgy, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                return;
            }
            return;
        }
        if (!C1546660qF3.LIZJ(context)) {
            LiveHostOuterService.LJ().LIZJ((Activity) context);
        } else {
            LIZ(context, z, c2266651Dgy, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        }
    }
}
