package X;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0gav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175820gav {
    @JvmStatic
    public static final void LIZ(DmtTabLayout tabLayout) {
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        if (tabLayout.getTabMode() == 0 && tabLayout.getTabCount() > 5) {
            int iMin = Math.min(tabLayout.getTabCount(), 5);
            int measuredWidth = 0;
            for (int i = 0; i < iMin; i++) {
                DmtTabLayout.Tab tabAt = tabLayout.getTabAt(i);
                Intrinsics.checkNotNull(tabAt);
                C2235411CUm c2235411CUm = tabAt.LJII;
                Intrinsics.checkNotNullExpressionValue(c2235411CUm, "getView(...)");
                if (c2235411CUm.getVisibility() == 0) {
                    measuredWidth += c2235411CUm.getMeasuredWidth();
                }
            }
            Intrinsics.checkNotNull(tabLayout.getTabAt(5));
            if (measuredWidth + MathKt__MathJVMKt.roundToInt(r0.LJII.getMeasuredWidth() * 0.5d) <= 0) {
                return;
            }
            float measuredWidth2 = (tabLayout.getMeasuredWidth() - tabLayout.getTabStripLeftPadding()) / (5 + 0.5f);
            int tabCount = tabLayout.getTabCount();
            for (int i2 = 0; i2 < tabCount; i2++) {
                DmtTabLayout.Tab tabAt2 = tabLayout.getTabAt(i2);
                Intrinsics.checkNotNull(tabAt2);
                C2235411CUm c2235411CUm2 = tabAt2.LJII;
                Intrinsics.checkNotNullExpressionValue(c2235411CUm2, "getView(...)");
                if (c2235411CUm2.getVisibility() == 0) {
                    ViewGroup.LayoutParams layoutParams = c2235411CUm2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.width = (int) measuredWidth2;
                    layoutParams2.weight = 0.0f;
                    if (tabLayout.w) {
                        layoutParams2.leftMargin = 0;
                        layoutParams2.rightMargin = 0;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2235411CUm2, layoutParams2);
                    ViewCompat.setPaddingRelative(c2235411CUm2, 0, c2235411CUm2.getPaddingTop(), 0, c2235411CUm2.getPaddingBottom());
                }
            }
        }
    }
}
