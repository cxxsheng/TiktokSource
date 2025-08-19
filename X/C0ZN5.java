package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;

/* renamed from: X.0ZN5, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZN5 {
    public static final void LIZ(View view, Integer num, Integer num2) {
        if (view != null) {
            if (num == null && num2 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (num != null) {
                num.intValue();
                if (layoutParams != null) {
                    layoutParams.width = num.intValue();
                }
            }
            if (num2 != null) {
                num2.intValue();
                if (layoutParams != null) {
                    layoutParams.height = num2.intValue();
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
