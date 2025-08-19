package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;

/* renamed from: X.0IED, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IED {
    public static String LIZ = "";
    public static int LIZIZ = -1;

    public static final int LIZIZ(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (context == null || (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android")) <= 0) {
            return 0;
        }
        return context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
    }

    public static float LIZ(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static void LIZJ(DmtTextView dmtTextView, CharSequence charSequence) {
        if (dmtTextView != null && !TextUtils.isEmpty(charSequence)) {
            dmtTextView.setText(charSequence);
        }
    }

    public static void LIZLLL(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            if (layoutParams.width == i && layoutParams.height == i2) {
                return;
            }
            if (i != -3) {
                layoutParams.width = i;
            }
            if (i2 != -3) {
                layoutParams.height = i2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
