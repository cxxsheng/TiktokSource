package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0hCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199230hCg {
    public View LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";

    public final void LIZ(float f) {
        View view;
        FragmentActivity fragmentActivity;
        float height;
        if (C1198550hBa.LIZ(this.LIZIZ, this.LIZJ) && !Float.isNaN(f) && (view = this.LIZ) != null && view.getWidth() > 0 && view.getHeight() > 0) {
            View view2 = this.LIZ;
            Context context = null;
            if (view2 != null) {
                context = view2.getContext();
            }
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                float f2 = C1181560gkB.LIZ(fragmentActivity).b;
                C1197920hAZ c1197920hAZLIZ = C1197910hAY.LIZ(fragmentActivity);
                c1197920hAZLIZ.getClass();
                C1199280hCl c1199280hCl = new C1199280hCl();
                c1197920hAZLIZ.b.setValue(c1199280hCl);
                boolean z = c1199280hCl.LIZ;
                int[] iArr = {0, 0};
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                int i = iArr[1];
                float f3 = (-view.getHeight()) / 2.0f;
                if (z) {
                    height = 0.0f;
                } else {
                    height = ((f2 / 2.0f) - (view.getHeight() / 2.0f)) + UIUtils.getStatusBarHeight(fragmentActivity);
                }
                view.setTranslationY(view.getTranslationY() + ((f3 + (RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(Math.abs(f), 0.0f), 1.0f) * (height - f3))) - i));
            }
        }
    }
}
