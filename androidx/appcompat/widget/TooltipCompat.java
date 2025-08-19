package androidx.appcompat.widget;

import X.ViewOnLongClickListenerC836630Wl8;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;

/* loaded from: classes14.dex */
public class TooltipCompat {
    public static void setTooltipText(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
            return;
        }
        ViewOnLongClickListenerC836630Wl8 viewOnLongClickListenerC836630Wl8 = ViewOnLongClickListenerC836630Wl8.j;
        if (viewOnLongClickListenerC836630Wl8 != null && viewOnLongClickListenerC836630Wl8.a == view) {
            ViewOnLongClickListenerC836630Wl8.LIZJ(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            ViewOnLongClickListenerC836630Wl8 viewOnLongClickListenerC836630Wl82 = ViewOnLongClickListenerC836630Wl8.k;
            if (viewOnLongClickListenerC836630Wl82 != null && viewOnLongClickListenerC836630Wl82.a == view) {
                viewOnLongClickListenerC836630Wl82.LIZIZ();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new ViewOnLongClickListenerC836630Wl8(view, charSequence);
    }
}
