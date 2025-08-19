package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.096i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23597096i {
    public static final void LIZ(DuxPopover duxPopover, Context context, View anchorView, int i, int i2) {
        Intrinsics.checkNotNullParameter(duxPopover, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        int i3 = context.getResources().getDisplayMetrics().widthPixels;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchorView, iArr);
        int iDp2px = 0;
        int i4 = iArr[0];
        int bubbledWidth = duxPopover.getBubbledWidth();
        int measuredWidth = anchorView.getMeasuredWidth() / 2;
        int i5 = bubbledWidth / 2;
        if (measuredWidth + i4 <= i5) {
            iDp2px = ((i5 - measuredWidth) - i4) + DuxUnitExtensionKt.dp2px(8);
        } else {
            int i6 = (i3 - measuredWidth) - i4;
            if (i6 <= i5) {
                iDp2px = (i6 - i5) - DuxUnitExtensionKt.dp2px(8);
            }
        }
        duxPopover.show(anchorView, i, true, -iDp2px, iDp2px, i2);
    }
}
