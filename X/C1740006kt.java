package X;

import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.pannel.view.RadiusLayout;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.06kt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1740006kt extends C1737206kR {
    public final void LJIIZILJ(Dialog dialog) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroup;
        View childAt;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        CoordinatorLayout.LayoutParams layoutParams;
        RadiusLayout radiusLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewFindViewById = dialog.findViewById(R.id._0_p_res_0x7f0ab13d);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = null;
        if (viewFindViewById != null) {
            int iLJII = -1;
            if (LJ()) {
                ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                if (!LJII()) {
                    iLJII = C847640X6x.LJII();
                }
                layoutParams2.height = iLJII;
                viewFindViewById.getLayoutParams().width = -2;
            } else {
                viewFindViewById.getLayoutParams().height = -1;
                viewFindViewById.getLayoutParams().width = -1;
            }
            ViewGroup.LayoutParams layoutParams3 = viewFindViewById.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.setMargins(0, 0, 0, 0);
            }
            if ((viewFindViewById instanceof RadiusLayout) && (radiusLayout = (RadiusLayout) viewFindViewById) != null) {
                radiusLayout.setMaxHeight(0);
            }
            ViewGroup.LayoutParams layoutParams4 = viewFindViewById.getLayoutParams();
            if ((layoutParams4 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.gravity = 8388693;
            }
        }
        Window window = dialog.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, C1621630sBy.LJ(R.color.transparent));
        }
        if (LJ()) {
            View viewFindViewById2 = dialog.findViewById(R.id._09o_res_0x7f0ab114);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setFitsSystemWindows(false);
                viewFindViewById2.setPadding(0, 0, 0, 0);
            }
            View viewFindViewById3 = dialog.findViewById(R.id._0_p_res_0x7f0ab13d);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setFitsSystemWindows(false);
                viewFindViewById3.setPadding(0, 0, 0, 0);
            }
            Window window2 = dialog.getWindow();
            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.setFitsSystemWindows(false);
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.setPadding(0, 0, 0, 0);
            }
            Window window3 = dialog.getWindow();
            if (window3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3);
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3) != null && (childAt = viewGroup.getChildAt(0)) != null) {
                childAt.setFitsSystemWindows(false);
                childAt.setPadding(0, 0, 0, 0);
            }
            C1283204tP.LIZ(dialog);
        }
        Window window4 = dialog.getWindow();
        if (window4 != null) {
            window4.setGravity(8388693);
        }
        Window window5 = dialog.getWindow();
        if (window5 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window5)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.invalidate();
        }
    }
}
