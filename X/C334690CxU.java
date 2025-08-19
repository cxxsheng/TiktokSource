package X;

import android.app.Activity;
import android.app.Dialog;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.UIUtils;

/* renamed from: X.0CxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334690CxU {
    public static void LIZ(int i, Object obj) {
        Window window;
        Window window2;
        if (C334710CxW.LJ) {
            if (obj instanceof DialogFragment) {
                Dialog dialog = ((DialogFragment) obj).getDialog();
                if (dialog != null && (window2 = dialog.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, i);
                    UIUtils.LIZ(window2, i);
                    return;
                }
                return;
            }
            if (!(obj instanceof Activity) || (window = ((Activity) obj).getWindow()) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
            UIUtils.LIZ(window, i);
        }
    }
}
