package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WW8, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WW8 {
    public static final void LIZ(ConstraintLayout constraintLayout, boolean z, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (constraintLayout != null) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (z) {
                marginLayoutParams.topMargin = C826900WPd.LIZIZ(8.0f);
                if (C0WTU.LIZ(context) && C835770Wjk.LIZ()) {
                    marginLayoutParams.bottomMargin = C826900WPd.LIZIZ(34.0f);
                } else {
                    marginLayoutParams.bottomMargin = C826900WPd.LIZIZ(8.0f);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, marginLayoutParams);
                return;
            }
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, marginLayoutParams);
        }
    }
}
