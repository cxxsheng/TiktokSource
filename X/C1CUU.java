package X;

import android.util.TypedValue;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1CUU, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CUU {
    public final DuxBadgeView LIZ;
    public final C159Q LIZIZ;

    public final void LIZ(DuxTextView anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchor, iArr);
        DuxBadgeView duxBadgeView = this.LIZ;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        int width = iArr[0] + anchor.getWidth();
        float f = 7;
        layoutParams.setMarginStart(width - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.topMargin = anchor.getTop() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView, layoutParams);
    }

    public C1CUU(DuxBadgeView badgeView, C159Q tabData) {
        Intrinsics.checkNotNullParameter(badgeView, "badgeView");
        Intrinsics.checkNotNullParameter(tabData, "tabData");
        this.LIZ = badgeView;
        this.LIZIZ = tabData;
    }
}
