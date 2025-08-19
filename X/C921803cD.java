package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;

/* renamed from: X.03cD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C921803cD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.leftMargin == -3 && marginLayoutParams.topMargin == i && marginLayoutParams.rightMargin == -3 && marginLayoutParams.bottomMargin == -3) {
                return;
            }
            if (i != -3) {
                marginLayoutParams.topMargin = i;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }
}
