package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;

/* renamed from: X.0hLI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204570hLI {
    public static final void LIZ(View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }
}
