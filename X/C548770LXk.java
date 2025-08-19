package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0LXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548770LXk {
    @JvmStatic
    public static final void LIZ(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null) {
            return;
        }
        view.setVisibility(0);
        int statusBarHeight = StatusBarUtil.getStatusBarHeight();
        if (view.getLayoutParams() != null) {
            layoutParams = view.getLayoutParams();
            layoutParams.height = statusBarHeight;
        } else {
            layoutParams = new ViewGroup.LayoutParams(-1, statusBarHeight);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }
}
