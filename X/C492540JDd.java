package X;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;

/* renamed from: X.0JDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492540JDd {
    public final Activity LIZ;
    public final int LIZIZ;
    public View LIZJ;
    public int LIZLLL;
    public View LJ;

    public final void LIZ(boolean z) {
        int i;
        Window window = this.LIZ.getWindow();
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        if (z) {
            i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192;
        } else {
            i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i);
        if (DevicesUtil.isMiui()) {
            DevicesUtil.setMiuiStatusBarDarkMode(z, window);
        }
    }

    public final void LIZIZ(boolean z) {
        Window window = this.LIZ.getWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        Activity activity = this.LIZ;
        int i = this.LIZIZ;
        int statusBarHeight = DevicesUtil.getStatusBarHeight(activity);
        View view = new View(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, statusBarHeight));
        view.setBackgroundColor(i);
        this.LIZJ = view;
        if (!z) {
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getWindow())).addView(this.LIZJ);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) this.LIZ.findViewById(R.id.content), 0);
            this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getPaddingTop();
            View view2 = this.LJ;
            if (view2 != null) {
                view2.setPadding(view2.getPaddingLeft(), this.LIZLLL + DevicesUtil.getStatusBarHeight(this.LIZ), this.LJ.getPaddingRight(), this.LJ.getPaddingBottom());
                this.LIZJ.setVisibility(0);
            }
        }
    }

    public C492540JDd(Activity activity, C492520JDb c492520JDb) {
        this.LIZ = activity;
        this.LIZIZ = c492520JDb.LIZ;
    }
}
